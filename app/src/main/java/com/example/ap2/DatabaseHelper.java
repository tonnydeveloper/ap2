package com.example.ap2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.Collections;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE = "viagem";
    private static final int version = 1;

    public DatabaseHelper(Context context){
        super(context, DATABASE, null, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE table if not exists viagem (_id int primary key autoincrement, destino TEXT, cheaga TEXT)");


    }

    public void insertV(SQLiteDatabase db, ContentValues values){
        db.insert("viagem", null, values);
    }
    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int id) {

    }
    
    public void onDelete(SQLiteDatabase db, String table, String id){
        db.execSQL("DELETE FROM" + table + "WHERE _id = " + id);
    }
    
    public List<String> getViagens(SQLiteDatabase db, String id){
        List<String> list = Collections.emptyList();
        Cursor cursor = db.rawQuery("SELECT * FROM viagem", null);
        
        do{
            list.add(cursor.getString(1));
            list.add(cursor.getString(2));
        }while (cursor.moveToNext());
        cursor.moveToNext();
        cursor.close();
        return list;
    }
}
