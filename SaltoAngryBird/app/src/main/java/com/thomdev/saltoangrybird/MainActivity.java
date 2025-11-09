package com.thomdev.saltoangrybird;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView[] birds;
    ImageView[] bases;
    private int numBirdsPerSide;
    private int totalSpace;
    private String birdTheme;
    private int score = 0;
    private TextView tvScore;
    private TextView tvTime;
    private Button btnPausa;
    private final Handler timerHandler = new Handler(Looper.getMainLooper());
    private int secondsElapsed = 0;
    private boolean timerRunning = false;
    private final Runnable timerRunnable = new Runnable() {
        @Override
        public void run() {
            secondsElapsed++;
            tvTime.setText(formatTime(secondsElapsed));
            timerHandler.postDelayed(this, 1000);
        }
    };
    private boolean gameWon = false;
    private SharedPreferences statsPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        statsPrefs = getSharedPreferences("GameStats", MODE_PRIVATE);
        numBirdsPerSide = getIntent().getIntExtra("NUM_FROGS_PER_SIDE", 3);
        totalSpace = (numBirdsPerSide * 2) + 1;

        if (numBirdsPerSide == 2){
            birdTheme = "Gemini_Red";
        } else {
            birdTheme = "black";
        }
        tvScore = findViewById(R.id.tv_score);
        tvTime = findViewById(R.id.tv_time);
        btnPausa = findViewById(R.id.btn_pausa);

        birds = new ImageView[totalSpace];
        bases = new ImageView[totalSpace];
        int[] birdIds = {R.id.img1, R.id.img2, R.id.img3, R.id.img4, R.id.img5, R.id.img6, R.id.img7};
        int[] baseIds = {R.id.pierda1, R.id.pierda2, R.id.pierda3, R.id.pierda4, R.id.pierda5, R.id.pierda6, R.id.pierda7};


        for (int i = 0; i < birdIds.length; i++){
            if (i < totalSpace){
                birds[i] = findViewById(birdIds[i]);
                bases[i] = findViewById(baseIds[i]);
                birds[i] = findViewById(View.VISIBLE);
                bases[i] = findViewById(View.VISIBLE);
            } else {
                findViewById(birdIds[i]).setVisibility(View.GONE);
                findViewById(baseIds[i]).setVisibility(View.GONE);
            }
        }

        inicializarTablero();
        actualizarImagenes();

        for (int i = 0; i < totalSpace; i++){
            final int posicion = i;
            birds[i].setOnClickListener(v -> {
                if (!gameWon){
                    moverPajaro(posicion);
                }
            });
        }
        btnPausa.setOnClickListener(v -> showPauseDialog());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvScore.setText("Puntuacion: "+score);
        tvTime.setText(formatTime(secondsElapsed));

        SharedPreferences.Editor editor = statsPrefs.edit();
        int gamesPlayed = statsPrefs.getInt("gamesPlayed", 0) + 1;
        editor.putInt("gamesPlayed", gamesPlayed);
        editor.apply();

        /*
        for (int i = 0; i < ranasIds.length; i++){
            if (i < totalFrogs){
                ranas[i] = findViewById(ranasIds[i]);
                piedras[i] = findViewById(piedrasIds[i]);
            }else {
                findViewById(ranasIds[i]).setVisibility(View.GONE);
                findViewById(piedrasIds[i]).setVisibility(View.GONE);
            }
        }
        inicializar();
        asignarImagenes();

        for (int i = 0; i < ranas.length; i++){
            final int posicion = i;
            ranas[i].setOnClickListener(v -> {
                if (!gameWon){
                    moverRana(posicion);
                }
            } )
        }

        btnPausa.setOnClickListener(v -> showPauseDialog());

        tvScore.setText("Puntuacion: "+ score);
        tvTime.setText(formatTime(secondsElapsed));

        SharedPreferences.Editor editor = statsPrefs.edit();
        int gamesPlayed = statsPrefs.getInt("gamesPlayed", 0)+1;
        editor.putInt("gamesPlayed", gamesPlayed);
        editor.apply();*/
    }
    @Override
    protected void onStart(){
        super.onStart();
        if (!gameWon){
            starTimer();
        }
    }

    @Override
    protected void onStop(){
        super.onStop();
        stopTimer();
    }

    @Override
    protected void onDestroy(){
        super.onDestroy();
        timerHandler.removeCallbacks(timerRunnable);
    }

    private void starTimer(){
        if (!timerRunning){
            timerRunning = true;
            timerHandler.postDelayed(timerRunnable, 1000);
        }
    }

    private void stopTimer(){
        if (timerRunning){
            timerHandler.removeCallbacks(timerRunnable);
            timerRunning = false;
        }
    }

    private void restartGame(){
        score = 0;
        tvScore.setText("Puntuacion: "+score);
        secondsElapsed = 0;
        tvTime.setText(formatTime(secondsElapsed));
        inicializarTablero();
        actualizarImagenes();
        starTimer();
    }

    private String formatTime(int seconds){
        int m = seconds / 60;
        int s = seconds % 60;
        return String.format("%02d:%02d", m, s);
    }

    private void inicializarTablero(){
        int emptyPos = numBirdsPerSide;
        gameWon = false;
        for (int i = 0; i < totalSpace; i++){
            if (i < emptyPos){
                birds[i].setTag(1);
            }else if (i == emptyPos){
                birds[i].setTag(0);
            }else{
                birds[i].setTag(2);
            }
        }
        gameWon = false;
    }

    private void asignarImagenen(ImageView imageView, int tag){
        if (tag == 0){
            imageView.setImageDrawable(null);
            return;
        }
        switch (birdTheme){
            case "red_yellow":
                if (tag == 1){
                    imageView.setImageResource(R.drawable.Gemini_Red);
                }else {
                    imageView.setImageResource(R.drawable.Gemini_Chuck);
                }
                break;
            case "blue":
                imageView.setImageResource(R.drawable.Gemini_Blue);
                break;
            case "black":
                imageView.setImageResource(R.drawable.Gemini_Bomb);
                break;
        }
    }

    private void actualizarImagenes(){
        for (int i = 0; i < totalSpace; i++){
            asignarImagenen(birds[i], (int) birds[i].getTag());
        }
    }

    private int posicionVacia(){
        for (int i = 0; i < totalSpace; i++){
            if ((int) birds[i].getTag() == 0){
                return i;
            }
        }
        return -1;
    }

    private void moverPajaro(int desde){
        int vacio = posicionVacia();
        if (vacio == -1 || gameWon) return;

        int tagDesde = (int) birds[desde].getTag();
        if (tagDesde == 0) return;

        boolean moved = false;

        if (Math.abs(vacio - desde) == 1){
            if ((tagDesde == 1 && vacio > desde) || (tagDesde == 2 && vacio < desde)){
                moved = intercambiarTags(desde, vacio);
            }
        }
        else if (Math.abs(vacio - desde) == 2){
            int medio = (desde + vacio) / 2;
            int tagMedio = (int) birds[medio].getTag();
            if (tagDesde == 1 && tagMedio == 2 && vacio > desde) {
                moved = intercambiarTags(desde, vacio);
            }
            else if (tagDesde == 2 && tagMedio == 1 && vacio < desde){
                moved = intercambiarTags(desde, vacio);
            }
        }
        if (moved){
            score++;
            tvScore.setText("Puntuacion: "+score);
            actualizarImagenes();
            verificarGanador();
        }else{
            Toast.makeText(this, "Movimiento invalido", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean intercambiarTags(int pos1, int pos2){
        Object temp = birds[pos1].getTag();
        birds[pos1].setTag(birds[pos2].getTag());
        birds[pos2].setTag(temp);
        return true;
    }

    private void verificarGanador(){
        boolean win = true;
        int emtyPos = numBirdsPerSide;

        for (int i = 0; i < totalSpace; i++) {
            if (i < emtyPos) {
                if ((int) birds[i].getTag() != 2) {
                    win = false;
                    break;
                }
            }else if (i == emtyPos){
                if ((int) birds[i].getTag() != 0){
                    win = false;
                    break;
                }
            }else {
                if ((int) birds[i].getTag() != 1){
                    win = false;
                    break;
                }
            }
        }
        if (win){
            gameWon = true;
            stopTimer();
            saveGameStats();
            showWinDialog();
        }
    }

    private void saveGameStats(){
        SharedPreferences.Editor editor = statsPrefs.edit();
        int gamesWon = statsPrefs.getInt("gamesWon",0)+1;
        int totalScore = statsPrefs.getInt("totalScore",0)+score;
        int totalTime = statsPrefs.getInt("totalTime",0)+secondsElapsed;
        editor.putInt("gamesWon",gamesWon);
        editor.putInt("totalScore",totalScore);
        editor.putInt("totalTime", totalTime);
        editor.apply();
    }

    private void showPauseDialog(){
        stopTimer();
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Pausa");
        builder.setMessage("Puntuacion :"+score+"\nTiempo: "+formatTime(secondsElapsed));
        builder.setPositiveButton("Continuar",(dialog, which) -> starTimer());
        builder.setNeutralButton("Reiniciar", ((dialog, which) -> restartGame()));
        builder.setNegativeButton("Menu Principal", ((dialog, which) -> finish()));
        builder.setCancelable(false);
        builder.show();

    }

    private void showWinDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("¡Ganaste! 🏆");
        builder.setMessage("Puntuacion"+score+"\nTiempo: "+formatTime(secondsElapsed));
        builder.setPositiveButton("Jugar de Nuevo", (dialog, which) -> restartGame());
        builder.setNegativeButton("Volver al Menu", ((dialog, which) -> finish()));
        builder.show();
    }

    @Override
    public void onBackPressed(){
        showPauseDialog();
    }
}