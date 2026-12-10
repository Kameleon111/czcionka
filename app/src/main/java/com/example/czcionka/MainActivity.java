
package com.example.czcionka;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.SeekBar;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvRozmiar, tvCytat;
    SeekBar seekBar;
    Button btnZmien;

    String[] cytaty = {
            "Dzień dobry",
            "Good morning",
            "Buenos dias"
    };

    int indeks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Pobranie kontrolek
        tvRozmiar = findViewById(R.id.tvRozmiar);
        tvCytat = findViewById(R.id.tvCytat);
        seekBar = findViewById(R.id.seekBar);
        btnZmien = findViewById(R.id.btnZmien);

        // Obsługa suwaka
        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar, int progress, boolean fromUser) {

                        tvRozmiar.setText("Rozmiar: " + progress);

                        tvCytat.setTextSize(progress);
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                });
                    // Obsługa przycisku
        btnZmien.setOnClickListener(v -> {

            indeks++;

            if (indeks == cytaty.length) {
                indeks = 0;
            }

            tvCytat.setText(cytaty[indeks]);

        });
    }
}
