package com.example.miprimerapp;


import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText txtNombre, txtApellido, txtCedula;
    EditText txtTelefono, txtCorreo, txtDireccion;

    Button btnGuardar, btnActualizar, btnBuscar;
    Button btnEliminar, btnListar;

    FeedReaderDbHelper baseDatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNombre = findViewById(R.id.txtNombre);
        txtApellido = findViewById(R.id.txtApellido);
        txtCedula = findViewById(R.id.txtCedula);
        txtTelefono = findViewById(R.id.txtTelefono);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtDireccion = findViewById(R.id.txtDireccion);

        btnGuardar = findViewById(R.id.btnGuardar);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnBuscar = findViewById(R.id.btnBuscar);
        btnEliminar = findViewById(R.id.btnEliminar);
        btnListar = findViewById(R.id.btnListar);

        baseDatos = new FeedReaderDbHelper(this);


        btnGuardar.setOnClickListener(v -> {
            Persona persona = obtenerPersona();

            if (persona == null) return;

            long resultado = baseDatos.guardarPersona(persona);

            if (resultado != -1) {
                mensaje("Persona guardada correctamente");
                limpiarCampos();
            } else {
                mensaje("No se pudo guardar. Verifica la cédula.");
            }
        });


        btnBuscar.setOnClickListener(v -> {
            String cedula = txtCedula.getText().toString().trim();

            if (cedula.isEmpty()) {
                txtCedula.setError("Ingrese la cédula");
                return;
            }

            Persona persona = baseDatos.buscarPersona(cedula);

            if (persona != null) {
                txtNombre.setText(persona.getNombre());
                txtApellido.setText(persona.getApellido());
                txtTelefono.setText(persona.getTelefono());
                txtCorreo.setText(persona.getCorreo());
                txtDireccion.setText(persona.getDireccion());

                mensaje("Persona encontrada");
            } else {
                mensaje("Persona no encontrada");
            }
        });


        btnActualizar.setOnClickListener(v -> {
            Persona persona = obtenerPersona();

            if (persona == null) return;

            int filas = baseDatos.actualizarPersona(persona);

            if (filas > 0) {
                mensaje("Persona actualizada correctamente");
                limpiarCampos();
            } else {
                mensaje("No existe una persona con esa cédula");
            }
        });


        btnEliminar.setOnClickListener(v -> {
            String cedula = txtCedula.getText().toString().trim();

            if (cedula.isEmpty()) {
                txtCedula.setError("Ingrese la cédula");
                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle("Eliminar persona")
                    .setMessage("¿Desea eliminar este registro?")
                    .setPositiveButton("Eliminar", (dialog, which) -> {
                        int filas = baseDatos.eliminarPersona(cedula);

                        if (filas > 0) {
                            mensaje("Persona eliminada");
                            limpiarCampos();
                        } else {
                            mensaje("Persona no encontrada");
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });


        btnListar.setOnClickListener(v -> {
            ArrayList<Persona> lista = baseDatos.listarPersonas();

            if (lista.isEmpty()) {
                mensaje("No hay personas registradas");
                return;
            }

            StringBuilder texto = new StringBuilder();

            for (Persona p : lista) {
                texto.append("Nombre: ")
                        .append(p.getNombre()).append(" ")
                        .append(p.getApellido())
                        .append("\nCédula: ")
                        .append(p.getCedula())
                        .append("\nTeléfono: ")
                        .append(p.getTelefono())
                        .append("\nCorreo: ")
                        .append(p.getCorreo())
                        .append("\nDirección: ")
                        .append(p.getDireccion())
                        .append("\n\n--------------------\n\n");
            }

            new AlertDialog.Builder(this)
                    .setTitle("Personas registradas")
                    .setMessage(texto.toString())
                    .setPositiveButton("Cerrar", null)
                    .show();
        });
    }

    private Persona obtenerPersona() {
        String nombre = txtNombre.getText().toString().trim();
        String apellido = txtApellido.getText().toString().trim();
        String cedula = txtCedula.getText().toString().trim();
        String telefono = txtTelefono.getText().toString().trim();
        String correo = txtCorreo.getText().toString().trim();
        String direccion = txtDireccion.getText().toString().trim();

        if (nombre.isEmpty() || apellido.isEmpty() ||
                cedula.isEmpty() || telefono.isEmpty() ||
                correo.isEmpty() || direccion.isEmpty()) {
            mensaje("Complete todos los campos");
            return null;
        }

        if (!cedula.matches("\\d{10}")) {
            txtCedula.setError("La cédula debe tener 10 dígitos");
            return null;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            txtCorreo.setError("Correo no válido");
            return null;
        }

        return new Persona(
                nombre, apellido, cedula,
                telefono, correo, direccion
        );
    }


    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
    }

    private void mensaje(String texto) {
        Toast.makeText(this, texto, Toast.LENGTH_SHORT).show();
    }
}
