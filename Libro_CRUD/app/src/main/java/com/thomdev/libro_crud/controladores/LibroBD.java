package com.thomdev.libro_crud.controladores;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.thomdev.libro_crud.modelos.Libro;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class LibroBD extends SQLiteOpenHelper implements iLibroBD {
    Context context;
    private List<Libro> librosList = new ArrayList<>();

    public LibroBD(@Nullable Context context, @Nullable String name,
                   @Nullable SQLiteDatabase.CursorFactory factory, int version){
        super(context, name, factory, version);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE libros ("+
                "_id INTEGER PRIMARY KEY AUTOINCREMENT, "+
                "titulo TEXT, "+
                "subtitulo TEXT, "+
                "isbn TEXT, "+
                "autor TEXT, "+
                "anio INTEGER, "+
                "precio REAL )";
        SQLiteDatabase.execSQL( sql );
        String insert = "INSERT INTO libros VALUES (null, "+
                "'Mas de 100 Ejemplos', "+
                "'1366754', "+
                "'Milton Crazy', 2008, 145000)";
        SQLiteDatabase.execSQL( insert);
        insert = "INSERT INTO libros VALUES (null , "+
                "'El plan libro de Android', "+
                "'Mas de 200 Ejercicios', "+
                "'768779', "+
                "'Milton Crazy', 2014, 67876)";
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {


    }

    @Override
    public Libro elemento(int id) {
        SQLiteDatabase database = getReadableDatabase();
        String sql = "SELECT * FORM libros WHERE _id=" + id;
        Cursor cursor = database.rawQuery(sql, null);
        try {
            if (cursor.moveToNext()) {
            return extraerLibro(cursor);
            } else {
            return null;
            }
        } catch (Exception e) {
            Log.d("TAG","Error elemento(id) LibroBD"+e.getMessage());
            throw e;
        } finally {
            if (cursor != null){
                cursor.close();
            }
        }
    }

    private Libro extraerLibro(Cursor cursor) {
        Libro libro = new Libro();
        libro.setId( cursor.getInt(0));
        libro.setTitulo( cursor.getString(1));
        libro.setSubtitulo( cursor.getString(2));
        libro.setIsbn( cursor.getString(3));
        libro.setAutor( cursor.getString(4));
        libro.setAnioPulication( cursor.getInt(5));
        libro.setPrecio( cursor.getDouble(6));

        return libro;
    }

    @Override
    public Libro elemento(String title) {
        SQLiteDatabase database = getReadableDatabase();
        String sql = "SELECT * FORM libros WHERE titulo='" + title+"'";
        Cursor cursor = database.rawQuery(sql, null);
        try {
            if (cursor.moveToNext()) {
                return extraerLibro(cursor);
            } else {
                return null;
            }
        } catch (Exception e) {
            Log.d("TAG","Error elemento(title) LibroBD"+e.getMessage());
            throw e;
        } finally {
            if (cursor != null){
                cursor.close();
            }
        }
    }

    @Override
    public List<Libro> lista() {
        SQLiteDatabase database = getReadableDatabase();
        String sql = "SELECT * FROM libros ORDER BY titulo ASC";
        Cursor cursor = database.rawQuery(sql, null);
        if (cursor.moveToFirst()){
            do{
                librosList.add(
                        new Libro(cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getInt(6))
                );
            }while ( cursor.moveToNext());
        }
        cursor.close();
        return librosList;
    }

    @Override
    public void agregar(Libro book) {
        SQLiteDatabase database = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("titulo",book.getTitulo());
        values.put("subtitulo",book.getTitulo());
        values.put("autor",book.getTitulo());
        values.put("isbn",book.getTitulo());
        values.put("anio",book.getTitulo());
        values.put("precio",book.getTitulo());
        database.insert("libros", null, values);
    }

    @Override
    public void actualizar(int id, Libro book) {
        SQLiteDatabase database = getWritableDatabase();
        String[] parametros = {String.valueOf(id)};
        ContentValues values = new ContentValues();
        values.put("titulo",book.getTitulo());
        values.put("subtitulo",book.getTitulo());
        values.put("autor",book.getTitulo());
        values.put("isbn",book.getTitulo());
        values.put("anio",book.getTitulo());
        values.put("precio",book.getTitulo());
        database.update("libros", values, "_id=?", parametros);
    }

    @Override
    public void borrar(int id) {


    }
}
