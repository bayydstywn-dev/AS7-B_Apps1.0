package com.example.project8_pretestapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {

    EditText editText, editLink, editMaps;
    Button btnLink, btnMaps, btnText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);

        editText = findViewById(R.id.textText);
        editLink = findViewById(R.id.linkText);
        editMaps = findViewById(R.id.linkMaps);

        btnText = findViewById(R.id.btn_Text);
        btnMaps = findViewById(R.id.btn_Maps);
        btnLink = findViewById(R.id.btn_Link);

        btnLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = editLink.getText().toString().trim();

                if (url.isEmpty()) {
                    Toast.makeText(MainActivity5.this, "Masukkan URL/Link terlebih dahulu", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "https://" + url;

                }
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            }
        });

        btnMaps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String location = editMaps.getText().toString().trim();

                if (location.isEmpty()) {
                    Toast.makeText(MainActivity5.this, "Masukkan Nama Lokasi!", Toast.LENGTH_SHORT).show();
                    return;
                }

                Uri gmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
                Intent mapsIntent = new Intent(Intent.ACTION_VIEW, gmIntentUri);
                mapsIntent.setPackage("com.google.android.apps.maps");

                if (mapsIntent.resolveActivity(getPackageManager()) !=null) {
                    startActivity(mapsIntent);
                } else {
                    String mapsUrl = "https://www.google.com/maps/search/?api=1&query=" + Uri.encode(location);
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(mapsUrl));
                    startActivity(browserIntent);
                }
            }
        });


        btnText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = editText.getText().toString().trim();

                if (text.isEmpty()) {
                    Toast.makeText(MainActivity5.this, "Masukkan Text!", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, text);
                startActivity(Intent.createChooser(shareIntent, "Text dibagikan melalui :"));
            }
        });

        Button btnBackMenu = findViewById(R.id.btn_backHL);

        btnBackMenu.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity2.class);
            startActivity(intent);

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}