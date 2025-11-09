package com.thomdev.inventario_super;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DataBaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME="supermercado.db";
    private static final int DATABASE_VERSION=1;

    public DataBaseHelper(android.content.Context context){super(context,DATABASE_NAME,null,DATABASE_VERSION);}
    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE productos(id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, categoria TEXT, precio REAL, stock INTEGER, descripcion TEXT)");
        db.execSQL("CREATE TABLE carrito(id INTEGER PRIMARY KEY AUTOINCREMENT, producto_id INTEGER, cantidad INTEGER)");
        db.execSQL("CREATE TABLE bitacora(id INTEGER PRIMARY KEY AUTOINCREMENT, accion TEXT, producto TEXT, fecha TEXT)");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion){
        db.execSQL("DROP TABLE IF EXISTS productos");
        db.execSQL("DROP TABLE IF EXISTS carrito");
        db.execSQL("DROP TABLE IF EXISTS bitacora");
        onCreate(db);
    }

    public void addProduct(Product product){
        SQLiteDatabase db=getWritableDatabase();
        ContentValues values=new ContentValues();
        values.put("nombre",product.getNombre());
        values.put("categoria",product.getCategoria());
        values.put("precio",product.getPrecio());
        values.put("stock",product.getStock());
        values.put("descripcion",product.getDescripcion());
        db.insert("productos",null,values);
        addLog("AGREGAR",product.getNombre());
    }

    public Cursor getAllProducts(){return getReadableDatabase().rawQuery("SELECT * FROM productos",null);}
    public void addToCart(int productoId,int cantidad){
        ContentValues v=new ContentValues(); v.put("producto_id",productoId); v.put("cantidad",cantidad);
        getWritableDatabase().insert("carrito",null,v);
    }
    public Cursor getCartItems(){
        return getReadableDatabase().rawQuery("SELECT c.id, p.nombre, p.precio, c.cantidad FROM carrito c INNER JOIN productos p ON c.producto_id = p.id",null);
    }
    public void clearCart(){getWritableDatabase().delete("carrito",null,null);}
    public void addLog(String accion,String producto){
        ContentValues v=new ContentValues();
        v.put("accion",accion); v.put("producto",producto);
        v.put("fecha",new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        getWritableDatabase().insert("bitacora",null,v);
    }
    public Cursor getLogs(){return getReadableDatabase().rawQuery("SELECT * FROM bitacora ORDER BY fecha DESC",null);}
}
