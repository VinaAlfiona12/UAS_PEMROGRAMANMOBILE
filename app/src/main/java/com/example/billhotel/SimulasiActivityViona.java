package com.example.billhotel;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SimulasiActivityViona extends AppCompatActivity {

    EditText etNama, etLama, etKamar, etBiayaLain;
    Button btHitung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simulasi_viona);

        etNama = findViewById(R.id.etNama);
        etLama = findViewById(R.id.etLama);
        etKamar = findViewById(R.id.etKamar);
        etBiayaLain = findViewById(R.id.etBiayaLain);
        btHitung = findViewById(R.id.btHitung);

        btHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // VALIDASI INPUT
                if (etNama.getText().toString().isEmpty() ||
                        etLama.getText().toString().isEmpty() ||
                        etKamar.getText().toString().isEmpty() ||
                        etBiayaLain.getText().toString().isEmpty()) {

                    Toast.makeText(
                            SimulasiActivityViona.this,
                            "Semua data harus diisi!",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                String nama = etNama.getText().toString();
                int lama = Integer.parseInt(etLama.getText().toString());
                String kamar = etKamar.getText().toString();
                int biayaLain = Integer.parseInt(etBiayaLain.getText().toString());

                int hargaKamar;
                if (kamar.equalsIgnoreCase("Deluxe")) {
                    hargaKamar = 500000;
                } else {
                    hargaKamar = 300000;
                }

                int biayaKotor = (hargaKamar * lama) + biayaLain;
                int diskon = (lama >= 3) ? biayaKotor * 10 / 100 : 0;
                int biayaBersih = biayaKotor - diskon;

                Intent i = new Intent(
                        SimulasiActivityViona.this,
                        HasilActivityViona.class
                );
                i.putExtra("nama", nama);
                i.putExtra("lama", lama);
                i.putExtra("kamar", kamar);
                i.putExtra("biayaLain", biayaLain);
                i.putExtra("kotor", biayaKotor);
                i.putExtra("diskon", diskon);
                i.putExtra("bersih", biayaBersih);
                startActivity(i);
            }
        });
    }
}
