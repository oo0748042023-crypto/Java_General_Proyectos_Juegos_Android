package com.thomdev.inventario_super;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {
    DataBaseHelper db;

    EditText editNombre, editPrecio, editStock, editDescripcion, editCategoria;
    Button btnGuardar;

    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        db = new DataBaseHelper(this);

        editNombre = findViewById(R.id.editNombre);
        editPrecio = findViewById(R.id.editPrecio);
        editStock = findViewById(R.id.editStock);
        editDescripcion = findViewById(R.id.editDescripcion);
        editCategoria = findViewById(R.id.editCategoria);

        btnGuardar.setOnClickListener(v -> {
            try {
                String nombre = editNombre.getText().toString();
                String categoria = editCategoria.getText().toString();
                double precio = Double.parseDouble(editPrecio.getText().toString());
                int stock = Integer.parseInt(editStock.getText().toString());
                String descripcion = editDescripcion.getText().toString();

                if (nombre.isEmpty() || precio <= 0 || stock < 0){
                    Toast.makeText(this, "Por favor, completa los campos queridos", Toast.LENGTH_SHORT).show();
                    return;
                }

                Product p = new Product(0, nombre, categoria, precio, stock, descripcion);
                db.addProduct(p);

                Toast.makeText(this, "Producto Agregado con exito!", Toast.LENGTH_SHORT).show();
                finish();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Error en formato numerico (Precio/Stock)", Toast.LENGTH_SHORT).show();
            }

        });
    }
}
