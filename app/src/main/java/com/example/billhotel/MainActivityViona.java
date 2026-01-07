package com.example.billhotel;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivityViona extends AppCompatActivity {

    Button btSimulasi, btPetunjuk, btTentang, btExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_viona);

        btSimulasi = findViewById(R.id.btSimulasi);
        btPetunjuk = findViewById(R.id.btPetunjuk);
        btTentang = findViewById(R.id.btTentang);
        btExit = findViewById(R.id.btExit);

        // MENU SIMULASI
        btSimulasi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        MainActivityViona.this,
                        SimulasiActivityViona.class
                );
                startActivity(intent);
            }
        });

        // MENU PETUNJUK
        btPetunjuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        MainActivityViona.this,
                        PetunjukActivityViona.class
                );
                startActivity(intent);
            }
        });

        // MENU TENTANG
        btTentang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        MainActivityViona.this,
                        TentangActivityViona.class
                );
                startActivity(intent);
            }
        });

        // EXIT APLIKASI
        btExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
