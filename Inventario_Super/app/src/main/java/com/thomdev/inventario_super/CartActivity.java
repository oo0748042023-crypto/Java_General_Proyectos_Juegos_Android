package com.thomdev.inventario_super;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends AppCompatActivity {

    DataBaseHelper db;
    LinearLayout cartContainer;
    TextView txtTotal;
    Button btnVaciar, btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        db = new DataBaseHelper(this);

        cartContainer = findViewById(R.id.cartContainer);
        txtTotal = findViewById(R.id.txtTotal);
        btnVaciar = findViewById(R.id.btnVaciar);
        btnVolver = findViewById(R.id.btnVolver);

        cargarCarrito();

        btnVaciar.setOnClickListener(v -> {
            db.clearCart();
            cargarCarrito();
        });

        btnVolver.setOnClickListener(v -> finish());
    }

    private void cargarCarrito() {
        cartContainer.removeAllViews();
        double total = 0;
        Cursor cursor = db.getCartItems();

        while (cursor.moveToNext()) {
            View item = getLayoutInflater().inflate(R.layout.item_cart, null);
            TextView nombre = item.findViewById(R.id.txtCartNombre);
            TextView cantidad = item.findViewById(R.id.txtCartCantidad);
            TextView subtotal = item.findViewById(R.id.txtCartSubtotal);

            String n = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
            double precio = cursor.getDouble(cursor.getColumnIndexOrThrow("precio"));
            int cant = cursor.getInt(cursor.getColumnIndexOrThrow("cantidad"));

            nombre.setText(n);
            cantidad.setText("Cantidad: " + cant);
            subtotal.setText("Subtotal: $" + (precio * cant));
            total += precio * cant;

            cartContainer.addView(item);
        }
        txtTotal.setText("Total: $" + total);
        cursor.close();
    }
}
