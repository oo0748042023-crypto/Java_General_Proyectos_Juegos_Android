package com.thomdev.saltoangrybird;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SplahsActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etAge;
    private Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        etName = findViewById(R.id.et_player_name);
        etAge = findViewById(R.id.et_player_age);
        btnStart = findViewById(R.id.btn_start);

        btnStart.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String ageStr = etAge.getText().toString().trim();

            if (name.isEmpty() || ageStr.isEmpty()) {
                Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                int age = Integer.parseInt(ageStr);
                // Guarda la información en SharedPreferences
                SharedPreferences prefs = getSharedPreferences("PlayerPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("playerName", name);
                editor.putInt("playerAge", age);
                editor.apply();

                // Navega al menú principal
                Intent intent = new Intent(SplahsActivity.this, MenuActivity.class);
                startActivity(intent);
                finish(); // Cierra esta actividad para que no se pueda volver atrás
            }
        });
    }

}
