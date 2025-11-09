package com.thomdev.mathdarkortiz;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EstadisticaActivity extends AppCompatActivity {
    private static final String PREFS_NAME = "PreferenciasUsuario";
    private static final String KEY_NOMBRE_USUARIO = "nombre_usuario";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estadistica); // Crea este layout

        TextView tvEstadisticasTitulo = findViewById(R.id.tvEstadisticasTitulo);
        TextView tvUsuarioActual = findViewById(R.id.tvUsuarioActual);
        // ... otros TextViews para mostrar estadísticas

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String nombreUsuario = prefs.getString(KEY_NOMBRE_USUARIO, "Invitado");

        tvEstadisticasTitulo.setText("Historial de " + nombreUsuario);
        tvUsuarioActual.setText("Estadísticas para: " + nombreUsuario);
        // Aquí iría la lógica para cargar y mostrar estadísticas de la BD Room
        // Por ahora, solo muestra un mensaje
        TextView tvMensajeEstadisticas = findViewById(R.id.tvMensajeEstadisticas);
        tvMensajeEstadisticas.setText("Aquí se mostrarán tus estadísticas detalladas de cada juego y nivel.");
    }
}
