package com.yusril.tugas_enam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ///  Definisikan tombol back dan pergi ke undira
        Button btnBack = findViewById(R.id.btnBack);
        Button btnUndira = findViewById(R.id.btnGoUndira);

        btnBack.setOnClickListener(v -> {
            /// Kembali dengan menggunakan intent
            finish();
        });
        btnUndira.setOnClickListener(v -> {
            /// Pergi ke In App browser undira dengan intent, menuju https://undira.ac.id/
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(android.net.Uri.parse("https://undira.ac.id/"));
            startActivity(intent);
        });
    }
}