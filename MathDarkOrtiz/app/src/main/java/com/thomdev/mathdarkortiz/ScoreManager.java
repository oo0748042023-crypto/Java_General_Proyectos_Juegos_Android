package com.thomdev.mathdarkortiz;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class ScoreManager {

    private static final String PREFS_NAME = "GameScores";
    private SharedPreferences prefs;

    public ScoreManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    private String getKey(String game, String level, String metric) {
        return game + "_" + level + "_" + metric;
    }

    // 1. Guarda el nuevo tiempo solo si es un nuevo récord.
    public boolean recordNewScore(String game, String level, long newTimeInSeconds) {
        String key = getKey(game, level, "MEJOR_TIEMPO");
        long currentBest = getBestTime(game, level);

        if (currentBest == 0 || newTimeInSeconds < currentBest) {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putLong(key, newTimeInSeconds);
            editor.apply();
            return true;
        }
        return false;
    }

    // 2. Obtiene el mejor tiempo.
    public long getBestTime(String game, String level) {
        return prefs.getLong(getKey(game, level, "MEJOR_TIEMPO"), 0);
    }

    // 3. Aumenta el contador de partidas jugadas en 1.
    public void incrementGamesPlayed(String game, String level) {
        String key = getKey(game, level, "JUGADAS");
        int current = prefs.getInt(key, 0);

        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt(key, current + 1);
        editor.apply();
    }

    // 4. Obtiene el total de partidas jugadas.
    public int getGamesPlayed(String game, String level) {
        return prefs.getInt(getKey(game, level, "JUGADAS"), 0);
    }
}
