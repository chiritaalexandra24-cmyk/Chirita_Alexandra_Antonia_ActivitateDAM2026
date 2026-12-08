package com.example.laborator_4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

public class AdaugaCarte extends AppCompatActivity {

    private Carte carteDeModificat = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_carte);

        EditText etTitlu = findViewById(R.id.etTitlu);
        Switch switchDisponibilitate = findViewById(R.id.switchDisponibilitate);
        Button btnSalveaza = findViewById(R.id.btnSalveazaCarte);

        CarteDAO carteDAO = AppDatabase.getInstance(getApplicationContext()).carteDAO();

        Intent intentCurent = getIntent();
        if (intentCurent.hasExtra("CARTE_EDITARE")) {
            carteDeModificat = intentCurent.getParcelableExtra("CARTE_EDITARE");

            if (carteDeModificat != null) {
                etTitlu.setText(carteDeModificat.getTitlu());
                switchDisponibilitate.setChecked(carteDeModificat.getEsteDisponibila());

                btnSalveaza.setText("Modifică Cartea");
            }
        }

        btnSalveaza.setOnClickListener(v -> {
            String titluIntrodus = etTitlu.getText().toString();
            boolean esteDisponibila = switchDisponibilitate.isChecked();

            Carte carteReturnata;

            if (carteDeModificat != null) {
                carteDeModificat.setTitlu(titluIntrodus);
                carteDeModificat.setEsteDisponibila(esteDisponibila);


                carteReturnata = carteDeModificat;

                carteDAO.update(carteReturnata);
            } else {
                carteReturnata = new Carte(titluIntrodus, "Autor Necunoscut", 2024, esteDisponibila);
                carteDAO.insert(carteReturnata);
            }

            Intent intentRetur = new Intent();
            intentRetur.putExtra("CHEIE_CARTE", carteReturnata);

            setResult(RESULT_OK, intentRetur);
            finish();
        });
    }
}