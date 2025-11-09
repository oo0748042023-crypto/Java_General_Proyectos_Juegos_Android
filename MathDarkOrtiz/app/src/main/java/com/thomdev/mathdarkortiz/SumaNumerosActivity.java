package com.thomdev.mathdarkortiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SumaNumerosActivity extends AppCompatActivity {
    private static final String GAME_TYPE = "SUMA_NUMEROS";
    private String currentLevel;
    private long startTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suma_numeros);

        // Obtención de la información (Tu código base, ampliado)
        String gameType = getIntent().getStringExtra(MenuActivity.EXTRA_GAME_TYPE);
        currentLevel = getIntent().getStringExtra(NivelActivity.EXTRA_NIVEL);

        // --- INICIALIZACIÓN DEL JUEGO ---
        setupSumaGrid(); // Genera los números y el objetivo
        iniciarCronometro();

        Button btnVerificarSuma = findViewById(R.id.btnVerificarSuma);
        btnVerificarSuma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobarSuma();
            }
        });
    }

    // --- Lógica del Cronómetro y Setup ---
    private void iniciarCronometro() { startTime = System.currentTimeMillis(); /* Actualizar TextView */ }
    private long detenerCronometro() { return (System.currentTimeMillis() - startTime) / 1000; }
    private void setupSumaGrid() {
        // Lógica para generar números aleatorios y establecer el objetivo
    }
    private boolean verificarSumaSeleccionada() {
        // **IMPLEMENTACIÓN REQUERIDA:** Lógica de verificación de la suma de números seleccionados
        return Math.random() < 0.7;
    }

    // --- Lógica de Score ---
    private void comprobarSuma() {
        if (verificarSumaSeleccionada()) {
            long tiempoFinal = detenerCronometro();
            registrarVictoria(tiempoFinal);
        } else {
            Toast.makeText(this, "La suma no coincide con el objetivo.", Toast.LENGTH_SHORT).show();
        }
    }

    private void registrarVictoria(long tiempoFinalSegundos) {
        ScoreManager manager = new ScoreManager(this);
        boolean esNuevoRecord = manager.recordNewScore(GAME_TYPE, currentLevel, tiempoFinalSegundos);
        manager.incrementGamesPlayed(GAME_TYPE, currentLevel);

        String mensaje = "¡Suma correcta en " + tiempoFinalSegundos + "s!";
        if (esNuevoRecord) {
            mensaje += "\n¡NUEVO RÉCORD!";
        }
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        finish();
    }
    @Override
    protected void onPause() {
        super.onPause();
        // Aquí puedes detener tu cronómetro si está corriendo en un hilo o Handler
        // Guardar el estado actual del puzzle y el tiempo transcurrido
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Aquí puedes reanudar tu cronómetro
        // Cargar el estado del puzzle guardado
    }
}
