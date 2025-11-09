package com.thomdev.saltoangrybird;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {
    private TextView tvWelcome;
    private Button btnPlay, btnState, btnInfo;

    @Override
    protected void onCreate(Bundle savedIntanceState){
        super.onCreate(savedIntanceState);
        setContentView(R.layout.activity_menu);

        tvWelcome = findViewById(R.id.tv_welcome_player);
        btnPlay = findViewById(R.id.btn_player);
        btnState = findViewById(R.id.btn_stats);
        btnInfo = findViewById(R.id.btn_info);

        SharedPreferences prefs = getSharedPreferences("PlayerPrefs", MODE_PRIVATE);
        String playerName = prefs.getString("playerName","Jugador");
        tvWelcome.setText("Hola"+playerName+"!");

        //btnPlay.setOnClickListener(v -> {
        //    Intent intent = new Intent(MenuActivity.this, NivelSeleccionActivity.class);
        //    startActivities(intent);
        //});
        btnPlay.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, NivelSeleccionActivity.class);
            startActivity(intent);
        });

        btnState.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, StatsActivity.class);
            startActivity(intent);
        });

        btnInfo.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, GameInfoActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public void onBackPressed(){

    }
}
