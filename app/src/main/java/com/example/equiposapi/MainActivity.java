package com.example.equiposapi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.equiposapi.api.ResultadosActivity;

public class MainActivity extends AppCompatActivity {

    Button btnPL, btnPD, btnSA, btnBL1, btnFL1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPL = findViewById(R.id.btnPL);
        btnPD = findViewById(R.id.btnPD);
        btnSA = findViewById(R.id.btnSA);
        btnBL1 = findViewById(R.id.btnBL1);
        btnFL1 = findViewById(R.id.btnFL1);

        btnPL.setOnClickListener(v -> open("PL"));
        btnPD.setOnClickListener(v -> open("PD"));
        btnSA.setOnClickListener(v -> open("SA"));
        btnBL1.setOnClickListener(v -> open("BL1"));
        btnFL1.setOnClickListener(v -> open("FL1"));
    }

    private void open(String code) {
        Intent i = new Intent(this, ResultadosActivity.class);
        i.putExtra("ligaCode", code);
        startActivity(i);
    }

}
