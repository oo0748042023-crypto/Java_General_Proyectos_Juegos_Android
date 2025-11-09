package com.thomdev.inventario_super;

public class LogEntry {
    private int id;
    private String accion, producto, fecha;
    public LogEntry() {}
    public LogEntry(int id,String accion,String producto,String fecha){this.id=id;this.accion=accion;this.producto=producto;this.fecha=fecha;}
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getAccion(){return accion;} public void setAccion(String accion){this.accion=accion;}
    public String getProducto(){return producto;} public void setProducto(String producto){this.producto=producto;}
    public String getFecha(){return fecha;} public void setFecha(String fecha){this.fecha=fecha;}
}
