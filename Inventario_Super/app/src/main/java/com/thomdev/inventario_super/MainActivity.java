package com.thomdev.inventario_super;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    DataBaseHelper db;
    LinearLayout productContainer;
    Button btnVerCarrito, btnVerBitacora, btnAgregarProducto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        db = new DataBaseHelper(this);

        productContainer = findViewById(R.id.productContainer);
        btnVerCarrito = findViewById(R.id.btnVerCarrito);
        btnVerBitacora = findViewById(R.id.btnVerBitacora);
        btnAgregarProducto = findViewById(R.id.btnAgregarProducto);

        cargarProductos();

        btnVerCarrito.setOnClickListener(v ->
                startActivity(new android.content.Intent(this, CartActivity.class)));

        btnVerBitacora.setOnClickListener(v ->
                startActivity(new android.content.Intent(this, LogActivity.class)));

        btnAgregarProducto.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(this, ProductDetailActivity.class);
            startActivity(intent);
        });
    }
    protected void onResumen(){
        super.onResume();
        cargarProductos();
    }
    private void cargarProductos() {
        productContainer.removeAllViews();
        Cursor cursor = db.getAllProducts();
        while (cursor.moveToNext()) {
            View item = getLayoutInflater().inflate(R.layout.item_product, null);
            TextView nombre = item.findViewById(R.id.txtNombre);
            TextView precio = item.findViewById(R.id.txtPrecio);
            ImageView img = item.findViewById(R.id.imgProducto);
            Button btnAgregar = item.findViewById(R.id.btnAgregarCarrito);

            nombre.setText(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
            precio.setText("$" + cursor.getDouble(cursor.getColumnIndexOrThrow("precio")));
            img.setImageResource(R.drawable.mercado);

            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            btnAgregar.setOnClickListener(v -> db.addToCart(id, 1));

            productContainer.addView(item);
        }
        cursor.close();
    }
}