package com.thomdev.saltoangrybird;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StatsActivity extends AppCompatActivity {
    private TextView tvPlayed, tvWon, tvScore, tvTime;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        tvPlayed = findViewById(R.id.tv_stats_played);
        tvWon = findViewById(R.id.tv_stats_won);
        tvScore = findViewById(R.id.tv_stats_score);
        tvTime = findViewById(R.id.tv_stats_time);
        btnBack = findViewById(R.id.btn_back_menu_stats);

        loadStats();

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadStats() {
        SharedPreferences prefs = getSharedPreferences("GameStats", MODE_PRIVATE);
        int gamesPlayed = prefs.getInt("gamesPlayed", 0);
        int gamesWon = prefs.getInt("gamesWon", 0);
        int totalScore = prefs.getInt("totalScore", 0);
        int totalTime = prefs.getInt("totalTime", 0);

        tvPlayed.setText("Partidas Jugadas: " + gamesPlayed);
        tvWon.setText("Partidas Ganadas: " + gamesWon);
        tvScore.setText("Puntos Totales: " + totalScore);
        tvTime.setText("Tiempo Total: " + formatTime(totalTime));
    }

    private String formatTime(int seconds) {
        int m = seconds / 60;
        int s = seconds % 60;
        return String.format("%02d:%02d", m, s);

    }
}
