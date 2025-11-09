package com.thomdev.saltoangrybird;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class GameInfoActivity extends AppCompatActivity {
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gameinfo);

        btnBack = findViewById(R.id.btn_back_menu_info);

        btnBack.setOnClickListener(v -> finish());
    }

}
