package com.example.project8_pretestapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity_Result extends AppCompatActivity {

    private TextView textHitung, textHasil;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_result);

        textHitung = findViewById(R.id.soalMAT);
        textHasil = findViewById(R.id.hasilText);
        btnBack = findViewById(R.id.btn_backHK);

        Intent intent = getIntent();


        String hitung = intent.getStringExtra(MainActivity_Calc.EXTRA_HITUNG);
        double hasil = intent.getDoubleExtra(MainActivity_Calc.EXTRA_HASIL, 0);


        textHitung.setText(hitung + " =");


        if (hitung.contains("/")) {
            textHasil.setText(String.valueOf(hasil));
        }
        else {
            textHasil.setText(String.valueOf((int) hasil));
        }

        btnBack.setOnClickListener(v -> finish());
    }


    }
