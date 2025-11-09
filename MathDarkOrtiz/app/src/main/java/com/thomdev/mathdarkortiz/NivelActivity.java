package com.thomdev.mathdarkortiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NivelActivity extends AppCompatActivity {
    public static final String EXTRA_NIVEL = "nivel_dificultad";
    private String gameType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nivel);

        TextView tvTituloNivel = findViewById(R.id.tvTituloNivel);

        // Obtener el tipo de juego de la Activity anterior
        gameType = getIntent().getStringExtra(MenuActivity.EXTRA_GAME_TYPE);
        if (gameType == null) {
            Toast.makeText(this, "Error: No se especificó el tipo de juego.", Toast.LENGTH_SHORT).show();
            finish(); // Cierra la activity si no hay tipo de juego
            return;
        }

        // Opcional: ajustar el título según el juego
        String tituloBase = "Selecciona la dificultad";
        switch (gameType) {
            case "NUMEROS_CRUZADOS":
                tvTituloNivel.setText("Números Cruzados:\n" + tituloBase);
                break;
            case "SUDOKU":
                tvTituloNivel.setText("Sudoku:\n" + tituloBase);
                break;
            // ... y así para los demás juegos
        }


        setupLevelButton(R.id.btnFacil, "FACIL");
        setupLevelButton(R.id.btnMedio, "MEDIO");
        setupLevelButton(R.id.btnDificil, "DIFICIL");

        // Asume que tienes un botón con ID: 'btnVolverPrincipal' en activity_nivel.xml
        Button btnVolver = findViewById(R.id.btnVolverPrincipal);
        if (btnVolver != null) {
            btnVolver.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        }
    }

    private void setupLevelButton(int buttonId, final String nivel) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent;
                // Aquí decides a qué Activity de juego ir
                switch (gameType) {
                    case "NUMEROS_CRUZADOS":
                        intent = new Intent(NivelActivity.this, NumerosCruzadosActivity.class);
                        break;
                    case "SUMA_NUMEROS":
                        intent = new Intent(NivelActivity.this, SumaNumerosActivity.class);
                        break;
                    case "CALCULO_INTERATIVO":
                        intent = new Intent(NivelActivity.this, CalculoInterativoActivity.class);
                        break;
                    case "SUDOKU":
                        intent = new Intent(NivelActivity.this, SudokuActivity.class);
                        break;
                    default:
                        Toast.makeText(NivelActivity.this, "Juego no implementado aún.", Toast.LENGTH_SHORT).show();
                        return; // No iniciar intent si no hay juego válido
                }
                intent.putExtra(MenuActivity.EXTRA_GAME_TYPE, gameType); // Pasa el tipo de juego
                intent.putExtra(EXTRA_NIVEL, nivel); // Pasa el nivel
                startActivity(intent);
            }
        });
    }
}
