package com.thomdev.proyecto_api

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DataBaseHandler(context: Context) :
        SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION){
            companion object{
                private const val DATABASE_VERSION = 1
                private const val DATABASE_NAME = "EmployeeDataBase"
                private const val TABLE_CONTAC = "EmployeeDataBase"

                private const val KEY_ID = "_id"
                private const val KEY_NAME = "name"
                private const val KEY_EMAIL = "email"
            }

            override fun onCreate(db: SQLiteDatabase?) {
                val CREATE_CONTACS_TABLE = ("CREATE TABLE"+TABLE_CONTAC+"("+
                KEY_NAME + "INTEGER PRIMARY KEY,"+KEY_NAME+"TEXT,"+
                KEY_EMAIL+"TEXT"+")")
                db?.execSQL(CREATE_CONTACS_TABLE)
            }

            override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
                db!!.execSQL("DROP TABLE IF EXISTS "+TABLE_CONTAC)
            }
        }
