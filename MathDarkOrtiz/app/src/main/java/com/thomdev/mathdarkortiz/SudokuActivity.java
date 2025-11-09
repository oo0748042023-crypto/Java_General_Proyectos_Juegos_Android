package com.thomdev.mathdarkortiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SudokuActivity extends AppCompatActivity {
    private static final String GAME_TYPE = "SUDOKU";
    private String currentLevel;
    private long startTime;
    private Button btnComprobarSudoku;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sudoku);

        // Obtención de la información (Tu código base, ampliado)
        String gameType = getIntent().getStringExtra(MenuActivity.EXTRA_GAME_TYPE);
        currentLevel = getIntent().getStringExtra(NivelActivity.EXTRA_NIVEL);
        // --- INICIALIZACIÓN DEL JUEGO ---
        setupSudokuBoard(); // Genera el tablero 9x9 con las pistas
        setupNumberPad(); // Configura el teclado
        iniciarCronometro();

        btnComprobarSudoku = findViewById(R.id.btnComprobarSudoku);
        btnComprobarSudoku.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobarTableroSudoku();
            }
        });
    }


    // --- Lógica del Cronómetro y Setup ---
    private void iniciarCronometro() { startTime = System.currentTimeMillis(); /* Actualizar TextView */ }
    private long detenerCronometro() { return (System.currentTimeMillis() - startTime) / 1000; }
    private void setupSudokuBoard() {
        // Lógica para generar el puzzle de Sudoku
    }
    private void setupNumberPad() {
        // Lógica para crear el teclado numérico interactivo
    }

    private boolean verificarReglasSudoku() {
        // **IMPLEMENTACIÓN REQUERIDA:** Lógica de verificación de las reglas de Sudoku
        return Math.random() < 0.5;
    }

    // --- Lógica de Score ---
    private void comprobarTableroSudoku() {
        if (verificarReglasSudoku()) {
            long tiempoFinal = detenerCronometro();
            registrarVictoria(tiempoFinal);
        } else {
            Toast.makeText(this, "El tablero no cumple con las reglas del Sudoku.", Toast.LENGTH_LONG).show();
        }
    }

    private void registrarVictoria(long tiempoFinalSegundos) {
        ScoreManager manager = new ScoreManager(this);
        boolean esNuevoRecord = manager.recordNewScore(GAME_TYPE, currentLevel, tiempoFinalSegundos);
        manager.incrementGamesPlayed(GAME_TYPE, currentLevel);

        String mensaje = "¡Sudoku resuelto en " + tiempoFinalSegundos + "s!";
        if (esNuevoRecord) {
            mensaje += "\n¡NUEVO RÉCORD!";
        }
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        finish();
    }
}
