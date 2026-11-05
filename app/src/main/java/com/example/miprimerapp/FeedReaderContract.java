package com.example.miprimerapp;

import android.provider.BaseColumns;

public final class FeedReaderContract {

    private FeedReaderContract() {}

    public static class FeedEntry implements BaseColumns {

        public static final String name_table = "personas";
        public static final String column1 = "nombre";
        public static final String column2 = "apellido";
        public static final String column3 = "cedula";
        public static final String column4 = "telefono";
        public static final String column5 = "correo";
        public static final String column6 = "direccion";
    }

    public static final String SQL_CREATE_ENTRIES =
            "CREATE TABLE " + FeedEntry.name_table + " (" +
                    FeedEntry._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    FeedEntry.column1 + " TEXT NOT NULL, " +
                    FeedEntry.column2 + " TEXT NOT NULL, " +
                    FeedEntry.column3 + " TEXT NOT NULL UNIQUE, " +
                    FeedEntry.column4 + " TEXT, " +
                    FeedEntry.column5 + " TEXT, " +
                    FeedEntry.column6 + " TEXT)";

    public static final String SQL_DELETE_ENTRIES =
            "DROP TABLE IF EXISTS "+ FeedEntry.name_table;
}
