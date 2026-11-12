package com.example.miprimerapp;


import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.provider.BaseColumns;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class mainActivity extends AppCompatActivity {

    private EditText txtid;
    private EditText txtNombre, txtApellido, txtCedula;
    private EditText txtTelefono, txtCorreo, txtDireccion;
    FeedReaderDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
         super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtid = findViewById(R.id.txtid);
        txtNombre = findViewById(R.id.txtNombre);
        txtApellido = findViewById(R.id.txtApellido);
        txtCedula = findViewById(R.id.txtCedula);
        txtTelefono = findViewById(R.id.txtTelefono);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtDireccion = findViewById(R.id.txtDireccion);

        dbHelper = new FeedReaderDbHelper(this);


    }

    public void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }

    public void Listar(View vista){
        startActivity(new Intent(this, listado.class));
    }

    public void Guardar(View vista){
        String nombre = txtNombre.getText().toString().trim();
        String apellido = txtApellido.getText().toString().trim();
        String cedula = txtCedula.getText().toString().trim();
        String telefono = txtTelefono.getText().toString().trim();
        String correo = txtCorreo.getText().toString().trim();
        String direccion = txtDireccion.getText().toString().trim();
        if (nombre.isEmpty() || apellido.isEmpty()){
            mostrarMensaje("Ingrese nombre y apellido");
            return;
        }
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(FeedReaderContract.FeedEntry.column1, nombre);
        values.put(FeedReaderContract.FeedEntry.column2, apellido);
        values.put(FeedReaderContract.FeedEntry.column3, cedula);
        values.put(FeedReaderContract.FeedEntry.column4, telefono);
        values.put(FeedReaderContract.FeedEntry.column5, correo);
        values.put(FeedReaderContract.FeedEntry.column6, direccion);
        long newRowId = db.insert(FeedReaderContract.FeedEntry.name_table,null,values);
        if (newRowId != -1){
            txtid.setText(String.valueOf(newRowId));
            mostrarMensaje("Se guardo el registro con clave" + newRowId);
        }
    }
    public void Buscar(View vista){
        String id = leerId();
        if (id == null) return;
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String[] projection = {
                BaseColumns._ID,
                FeedReaderContract.FeedEntry.column1,
                FeedReaderContract.FeedEntry.column2,
                FeedReaderContract.FeedEntry.column3,
                FeedReaderContract.FeedEntry.column4,
                FeedReaderContract.FeedEntry.column5,
                FeedReaderContract.FeedEntry.column6,
        };

        String selection = FeedReaderContract.FeedEntry._ID + " + ?";
        String[] selectionArgs = {id};
        try(Cursor cursor = db.query(
                FeedReaderContract.FeedEntry.name_table,
                projection,
                selection,
                selectionArgs,
                null,
                null,
                null
        )){
            if (cursor.moveToFirst()){
                txtNombre.setText(cursor.getString(
                        cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column1)
                ));
                txtApellido.setText(cursor.getString(
                        cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column2)
                ));
                txtCedula.setText(cursor.getString(
                        cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column3)
                ));
                txtTelefono.setText(cursor.getString(
                        cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column4)
                ));
                txtCorreo.setText(cursor.getString(
                        cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column5)
                ));
                txtDireccion.setText(cursor.getString(
                        cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column6)
                ));
            } else{
                txtNombre.setText("");
                txtApellido.setText("");
                txtCedula.setText("");
                txtTelefono.setText("");
                txtCorreo.setText("");
                txtDireccion.setText("");
                mostrarMensaje("NO existe un registro con ID" + id);
            }
        }
    }

    public void Actualizar(View vista){
        String id = leerId();
        if (id == null) return;
        String nombre = txtNombre.getText().toString().trim();
        String apellido = txtApellido.getText().toString().trim();
        String cedula = txtCedula.getText().toString().trim();
        String telefono = txtTelefono.getText().toString().trim();
        String correo = txtCorreo.getText().toString().trim();
        String direccion = txtDireccion.getText().toString().trim();
        if (nombre.isEmpty() || apellido.isEmpty()){
            mostrarMensaje("Ingrese nombre y apellido");
            return;
        }
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(FeedReaderContract.FeedEntry.column1, nombre);
        values.put(FeedReaderContract.FeedEntry.column2, apellido);
        values.put(FeedReaderContract.FeedEntry.column3, cedula);
        values.put(FeedReaderContract.FeedEntry.column4, telefono);
        values.put(FeedReaderContract.FeedEntry.column5, correo);
        values.put(FeedReaderContract.FeedEntry.column6, direccion);
        String selection = FeedReaderContract.FeedEntry._ID + " = ?";
        String[] selectionArgs = {id};
        int count = db.update(FeedReaderContract.FeedEntry.name_table, values,selection,selectionArgs);
        mostrarMensaje("Se actualizo" + count+ "registro(s)");

    }

    public void Eliminar(View vista){
        String id = leerId();
        if (id == null) return;

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        String selection = FeedReaderContract.FeedEntry._ID + "= ?";
        String[] selectionArgs = {id};
        int deletedRows = db.delete(FeedReaderContract.FeedEntry.name_table,selection,selectionArgs);
        if (deletedRows > 0) {
            limpiarCampos();
            mostrarMensaje("Se elimino " + deletedRows + "registro(s)");
        } else{mostrarMensaje("No se encontro ");}
    }

    public String leerId(){
        String id = txtid.getText().toString().trim();
        if(id.isEmpty()){
            mostrarMensaje("Ingrese el Id del registro");
            return null;
        }
        return id;
    }

    public void limpiarCampos(){
        txtid.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
    }

    private void mostrarMensaje(String mensaje){
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }

}


