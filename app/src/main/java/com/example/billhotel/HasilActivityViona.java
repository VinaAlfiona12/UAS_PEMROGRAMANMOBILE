package com.example.billhotel;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class HasilActivityViona extends AppCompatActivity {

    TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil_viona);

        tvHasil = findViewById(R.id.tvHasil);

        String nama = getIntent().getStringExtra("nama");
        int lama = getIntent().getIntExtra("lama", 0);
        String kamar = getIntent().getStringExtra("kamar");
        int biayaLain = getIntent().getIntExtra("biayaLain", 0);
        int kotor = getIntent().getIntExtra("kotor", 0);
        int diskon = getIntent().getIntExtra("diskon", 0);
        int bersih = getIntent().getIntExtra("bersih", 0);

        tvHasil.setText(
                "===== BILL HOTEL =====\n\n" +
                        "Nama Tamu : " + nama + "\n" +
                        "Lama Inap : " + lama + " malam\n" +
                        "Tipe Kamar : " + kamar + "\n" +
                        "Biaya Lain : Rp " + biayaLain + "\n\n" +
                        "Biaya Kotor : Rp " + kotor + "\n" +
                        "Diskon : Rp " + diskon + "\n\n" +
                        "TOTAL BAYAR : Rp " + bersih
        );
    }
}
