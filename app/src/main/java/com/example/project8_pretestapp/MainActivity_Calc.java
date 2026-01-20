package com.example.project8_pretestapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity_Calc extends AppCompatActivity {

    private EditText EditNum1, EditNum2;
    public static final String EXTRA_HITUNG ="HITUNG";
    public static final String EXTRA_HASIL = "HASIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_calc);

        EditNum1 =findViewById(R.id.num1);
        EditNum2 = findViewById(R.id.num2);

        Button btnTambah = findViewById(R.id.btnTambah);
        Button btnKurang = findViewById(R.id.btnKrg);
        Button btnKali = findViewById(R.id.btnKali);
        Button btnBagi = findViewById(R.id.btnBagi);

        Button btnBackMenu = findViewById(R.id.btn_backC);

        btnBackMenu.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity2.class);
            startActivity(intent);

        });

        btnTambah.setOnClickListener(view -> tambah());
        btnKurang.setOnClickListener(view -> kurang());
        btnKali.setOnClickListener(view -> kali());
        btnBagi.setOnClickListener(view -> bagi());

        if (EditNum1.getText().toString().isEmpty() || EditNum2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Harap isi kedua kolom Bilangan!", Toast.LENGTH_SHORT).show();
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void tambah() {
        int bil1 = Integer.parseInt(EditNum1.getText().toString());
        int bil2 = Integer.parseInt(EditNum2.getText().toString());
        int hasil = bil1 + bil2;
        hal_Hasil(bil1 + "+" + bil2, hasil);
    }

    public void kurang() {
        int bil1 = Integer.parseInt(EditNum1.getText().toString());
        int bil2 = Integer.parseInt(EditNum2.getText().toString());
        int hasil = bil1 - bil2;
        hal_Hasil(bil1 + "-" + bil2, hasil);
    }

    public void kali() {
        int bil1 = Integer.parseInt(EditNum1.getText().toString());
        int bil2 = Integer.parseInt(EditNum2.getText().toString());
        int hasil = bil1 * bil2;
        hal_Hasil(bil1 + "*" + bil2, hasil);
    }

    public void bagi() {
        double bil1 = Double.parseDouble(EditNum1.getText().toString());
        double bil2 = Double.parseDouble(EditNum2.getText().toString());
        double hasil = bil1 / bil2;
        hal_Hasil(bil1 + "/" + bil2, hasil);
    }

    private void hal_Hasil(String hitung, double hasil) {
        Intent intent = new Intent(this, MainActivity_Result.class);
        intent.putExtra(EXTRA_HITUNG, hitung);
        intent.putExtra(EXTRA_HASIL, hasil);
        startActivity(intent);
    }
}

