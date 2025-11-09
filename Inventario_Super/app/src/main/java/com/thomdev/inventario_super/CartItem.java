package com.thomdev.inventario_super;

import androidx.appcompat.app.AppCompatActivity;

public class CartItem {
    private int id;
    private Product producto;
    private int cantidad;
    public CartItem() {}
    public CartItem(int id, Product producto, int cantidad)
    {
        this.id=id;this.producto=producto;
        this.cantidad=cantidad;}
    public int getId()
    {return id;}
    public void setId(int id){this.id=id;}
    public Product getProducto(){return producto;}
    public void setProducto(Product producto){this.producto=producto;}
    public int getCantidad(){return cantidad;}
    public void setCantidad(int cantidad){this.cantidad=cantidad;}
}
