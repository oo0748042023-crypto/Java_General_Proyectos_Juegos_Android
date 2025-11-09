package com.thomdev.inventario_super;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LogActivity extends AppCompatActivity {

    private DataBaseHelper db;
    LinearLayout logContainer;
    Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log);
        db = new DataBaseHelper(this);

        logContainer = findViewById(R.id.logContainer);
        btnVolver = findViewById(R.id.btnVolverBitacora);

        cargarLogs();

        btnVolver.setOnClickListener(v -> finish());
    }

    private void cargarLogs() {
        logContainer.removeAllViews();
        Cursor cursor = db.getLogs();
        while (cursor.moveToNext()) {
            TextView txt = new TextView(this);
            txt.setText(cursor.getString(cursor.getColumnIndexOrThrow("fecha")) + " → " +
                    cursor.getString(cursor.getColumnIndexOrThrow("accion")) + " → " +
                    cursor.getString(cursor.getColumnIndexOrThrow("producto")));
            logContainer.addView(txt);
        }
        cursor.close();
    }
}
