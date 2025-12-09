package com.example.jualbarang;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class BarangDAO {
    private DbHelper dbHelper;

    public BarangDAO(Context context) { dbHelper = new DbHelper(context);
    }

    public void tambahBarang(String nama, String merk, int stok) { SQLiteDatabase db = dbHelper.getWritableDatabase(); ContentValues cv = new ContentValues(); cv.put(DbHelper.COL_NAMA, nama); cv.put(DbHelper.COL_MERK, merk); cv.put(DbHelper.COL_STOK, stok); db.insert(DbHelper.TABLE_BARANG, null, cv); db.close();
    }

    public ArrayList<String> getAllBarang() { ArrayList<String> list = new ArrayList<>(); SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DbHelper.TABLE_BARANG, null); if (cursor.moveToFirst()) {
            do {
                list.add(cursor.getInt(0) + " - " + cursor.getString(1) + " (" + cursor.getString(2) + "), Stok: " + cursor.getInt(3));
            } while (cursor.moveToNext());
        }
        cursor.close(); db.close(); return list;
    }
}


