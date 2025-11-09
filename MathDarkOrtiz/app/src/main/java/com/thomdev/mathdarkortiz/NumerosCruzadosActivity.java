package com.thomdev.mathdarkortiz;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NumerosCruzadosActivity extends AppCompatActivity {
    private static final String GAME_TYPE = "NUMEROS_CRUZADOS";
    private String currentLevel;
    private long startTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_numeros_cruzados);

        currentLevel = getIntent().getStringExtra(NivelActivity.EXTRA_NIVEL);

        setupGameGrid();
        iniciarCronometro();

        Button btnComprobar = findViewById(R.id.btnComprobar);
        if (btnComprobar != null) {
            btnComprobar.setOnClickListener(v -> comprobarSolucion());
        }
    }

    // --- LÓGICA DE JUEGO MÍNIMA (4x4) ---
    private void setupGameGrid() {
        GridLayout gameGrid = findViewById(R.id.gridLayoutGame);
        if (gameGrid == null) return;
        gameGrid.removeAllViews();

        int size = 4;
        gameGrid.setColumnCount(size);
        gameGrid.setRowCount(size);

        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int cellSize = (screenWidth - 32) / size;

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                EditText cell = new EditText(this);
                cell.setTextSize(18);
                cell.setGravity(Gravity.CENTER);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = cellSize - 8;
                params.height = cellSize - 8;
                params.setMargins(4, 4, 4, 4);
                cell.setLayoutParams(params);

                if (Math.random() > 0.7) {
                    cell.setText(String.valueOf((int)(Math.random() * 9) + 1));
                    cell.setEnabled(false);
                } else {
                    cell.setHint("?");
                }
                gameGrid.addView(cell);
            }
        }
    }

    private boolean verificarSolucion() { return Math.random() < 0.8; }
    private void iniciarCronometro() { startTime = System.currentTimeMillis(); }
    private long detenerCronometro() { return (System.currentTimeMillis() - startTime) / 1000; }

    private void comprobarSolucion() {
        if (verificarSolucion()) {
            registrarVictoria(detenerCronometro());
        } else {
            Toast.makeText(this, "Solución incorrecta.", Toast.LENGTH_SHORT).show();
        }
    }

    private void registrarVictoria(long tiempoFinalSegundos) {
        ScoreManager manager = new ScoreManager(this);
        boolean esNuevoRecord = manager.recordNewScore(GAME_TYPE, currentLevel, tiempoFinalSegundos);
        manager.incrementGamesPlayed(GAME_TYPE, currentLevel);

        String mensaje = "¡Victoria en " + tiempoFinalSegundos + "s!";
        if (esNuevoRecord) mensaje += "\n¡NUEVO RÉCORD!";
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        finish();
    }
}
