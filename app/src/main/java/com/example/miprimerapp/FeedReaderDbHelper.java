package com.example.miprimerapp;


import android.content.Context;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;
import java.util.ArrayList;

public class FeedReaderDbHelper extends SQLiteOpenHelper {


    public static final String DATABASE_NAME = "Ejemplo.db";
    private static final int DATABASE_VERSION = 1;


    public FeedReaderDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(FeedReaderContract.SQL_CREATE_ENTRIES);
    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(FeedReaderContract.SQL_DELETE_ENTRIES);
        onCreate(db);
    }

    public void OnDowngrade(SQLiteDatabase db, int oldVersion, int NewVersion){

        onUpgrade(db, oldVersion, NewVersion);
    }




}
