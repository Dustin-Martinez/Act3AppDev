package com.example.act3appdev;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private RelativeLayout layoutManila;
    private RelativeLayout layoutLaguna;
    private RelativeLayout layoutBaliwag;
    private RelativeLayout layoutMoa;
    private RelativeLayout layoutDasma;
    private RelativeLayout layoutClark;
    private RelativeLayout layoutBacolod;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (view, insets) -> {
                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );
                    view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                    return insets;
                }
        );

        layoutManila = findViewById(R.id.layoutManila);
        layoutLaguna = findViewById(R.id.layoutLaguna);
        layoutBaliwag = findViewById(R.id.layoutBaliwag);
        layoutMoa = findViewById(R.id.layoutMoa);
        layoutDasma = findViewById(R.id.layoutDasma);
        layoutClark = findViewById(R.id.layoutClark);
        layoutBacolod = findViewById(R.id.layoutBacolod);

        layoutManila.setOnClickListener(v -> showPopup(
                "NU Manila",
                "Campus image selected: NU Manila (Sampaloc, Manila)."
        ));
        layoutLaguna.setOnClickListener(v -> showPopup(
                "NU Laguna",
                "Campus image selected: NU Laguna (Calamba, Laguna)."
        ));
        layoutBaliwag.setOnClickListener(v -> showPopup(
                "NU Baliwag",
                "Campus image selected: NU Baliwag (Baliwag, Bulacan)."
        ));
        layoutMoa.setOnClickListener(v -> showPopup(
                "NU MOA",
                "Campus image selected: NU MOA (Mall of Asia Complex, Pasay)."
        ));
        layoutDasma.setOnClickListener(v -> showPopup(
                "NU Dasmarinas",
                "Campus image selected: NU Dasmarinas (Dasmarinas, Cavite)."
        ));
        layoutClark.setOnClickListener(v -> showPopup(
                "NU Clark",
                "Campus image selected: NU Clark (Clark Freeport Zone, Pampanga)."
        ));
        layoutBacolod.setOnClickListener(v -> showPopup(
                "NU Bacolod",
                "Campus image selected: NU Bacolod (Bacolod City, Negros Occidental)."
        ));
    }

    private void showPopup(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}