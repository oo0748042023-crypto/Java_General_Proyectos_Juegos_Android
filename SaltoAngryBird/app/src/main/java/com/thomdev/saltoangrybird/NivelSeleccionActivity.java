package com.thomdev.saltoangrybird;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class NivelSeleccionActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);

        Button btnEasy = findViewById(R.id.btn_nivel_facil);
        Button btnMedium = findViewById(R.id.btn_nivel_medio);
        Button btnHard = findViewById(R.id.btn_nivel_dificil);
        Button btnBack = findViewById(R.id.btn_back_menu);

        btnEasy.setOnClickListener(v -> startGame(2));
        btnMedium.setOnClickListener(v -> startGame(3));
        btnHard.setOnClickListener(v -> startGame(4));

        btnBack.setOnClickListener(v -> finish());
    }
    private void startGame(int numBirdsPerSide){
        Intent intent = new Intent(NivelSeleccionActivity.this, MainActivity.class);
        intent.putExtra("NUM_BIRDS_PER_SIDE", numBirdsPerSide);
        startActivity(intent);
    }
}
