package com.thomdev.mathdarkortiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CalculoInterativoActivity extends AppCompatActivity {
    private static final String GAME_TYPE = "CALCULO_INTERATIVO";
    private String currentLevel;
    private long startTime;
    private EditText etValorFaltante;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculo_interactivo);

        // Obtención de la información (Tu código base, ampliado)
        String gameType = getIntent().getStringExtra(MenuActivity.EXTRA_GAME_TYPE);
        currentLevel = getIntent().getStringExtra(NivelActivity.EXTRA_NIVEL);

        // 3. Inicializar componente principal
        etValorFaltante = findViewById(R.id.etValorFaltante);

        // --- INICIALIZACIÓN DEL JUEGO ---
        setupEquation(); // Genera la ecuación y el valor esperado
        iniciarCronometro();

        Button btnResolver = findViewById(R.id.btnResolver);
        btnResolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobarResolucion();
            }
        });
    }

    // --- Lógica del Cronómetro y Setup ---
    private void iniciarCronometro() { startTime = System.currentTimeMillis(); /* Actualizar TextView */ }
    private long detenerCronometro() { return (System.currentTimeMillis() - startTime) / 1000; }
    private void setupEquation() {
        // Lógica para generar la ecuación con una incógnita (X)
    }

    private boolean evaluarEcuacion() {
        String input = etValorFaltante.getText().toString();
        if (input.isEmpty()) return false;

        // **IMPLEMENTACIÓN REQUERIDA:** Lógica de verificación de la respuesta de la ecuación
        return Math.random() < 0.6;
    }

    // --- Lógica de Score ---
    private void comprobarResolucion() {
        if (evaluarEcuacion()) {
            long tiempoFinal = detenerCronometro();
            registrarVictoria(tiempoFinal);
        } else {
            Toast.makeText(this, "El valor ingresado es incorrecto.", Toast.LENGTH_SHORT).show();
        }
    }

    private void registrarVictoria(long tiempoFinalSegundos) {
        ScoreManager manager = new ScoreManager(this);
        boolean esNuevoRecord = manager.recordNewScore(GAME_TYPE, currentLevel, tiempoFinalSegundos);
        manager.incrementGamesPlayed(GAME_TYPE, currentLevel);

        String mensaje = "¡Ecuación resuelta en " + tiempoFinalSegundos + "s!";
        if (esNuevoRecord) {
            mensaje += "\n¡NUEVO RÉCORD!";
        }
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        finish();
    }
}
