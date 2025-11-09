package com.thomdev.mathdarkortiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {
    public static final String EXTRA_GAME_TYPE = "game_type";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        setupGameButton(R.id.btnNumerosCruzados, "NUMEROS_CRUZADOS");
        setupGameButton(R.id.btnSumaNumeros, "SUMA_NUMEROS");
        setupGameButton(R.id.btnCalculoInterativo, "CALCULO_INTERATIVO");
        setupGameButton(R.id.btnSudoku, "SUDOKU");

        Button btnEstadisticas = findViewById(R.id.btnEstadisticas);
        btnEstadisticas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, EstadisticaActivity.class);
                startActivity(intent);
            }
        });
    }

    private void setupGameButton(int buttonId, final String gameType) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, NivelActivity.class);
                intent.putExtra(EXTRA_GAME_TYPE, gameType);
                startActivity(intent);
            }
        });
    }
}
