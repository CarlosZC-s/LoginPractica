package com.example.loginpractica;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class AdminSQLiteOpenHelper extends SQLiteOpenHelper {

    String usuario = "CREATE TABLE usuario (id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, usuario TEXT, pass TEXT)";
    String insertarUsuario = "INSERT INTO usuario (nombre, usuario, pass) VALUES ('Gilberto', 'GLP', '123456')";
    String insertarUsuario2 = "INSERT INTO usuario (nombre, usuario, pass) VALUES ('Carlos', 'charly', '123456')";
    String insertarUsuario3 = "INSERT INTO usuario (nombre, usuario, pass) VALUES ('Bruno', 'bruno', '123456')";
    String articulo = "CREATE TABLE articulo (id INTEGER PRIMARY KEY, nombre TEXT, costo REAL, fecha TEXT)";

    public AdminSQLiteOpenHelper(@Nullable Context context, @Nullable String name,
                                 @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(usuario);
        db.execSQL(insertarUsuario);
        db.execSQL(insertarUsuario2);
        db.execSQL(insertarUsuario3);
        db.execSQL(articulo);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuario");
        db.execSQL("DROP TABLE IF EXISTS articulo");
        onCreate(db);
    }
}