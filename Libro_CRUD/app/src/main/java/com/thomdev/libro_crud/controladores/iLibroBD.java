package com.thomdev.libro_crud.controladores;

import com.thomdev.libro_crud.modelos.Libro;

import java.util.List;

public interface iLibroBD {
    Libro elemento(int id);
    Libro elemento(String title);

    List<Libro> lista();
    void agregar(Libro book);
    void actualizar(int id, Libro book);
    void borrar(int id);
}
