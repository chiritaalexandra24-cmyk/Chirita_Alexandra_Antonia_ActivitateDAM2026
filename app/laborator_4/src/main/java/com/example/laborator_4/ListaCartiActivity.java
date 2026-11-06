package com.example.laborator_4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListaCartiActivity extends AppCompatActivity {

    private ArrayList<Carte> listaPrimita;
    private CartiAdapter adapter;
    private int pozitieModificata = -1;

    private ActivityResultLauncher<Intent> launcherEditare = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Carte carteModificata = result.getData().getParcelableExtra("CHEIE_CARTE");

                    if (carteModificata != null && pozitieModificata != -1) {
                        listaPrimita.set(pozitieModificata, carteModificata);
                        adapter.notifyDataSetChanged(); // Dăm refresh la ListView
                        Toast.makeText(this, "Carte modificată cu succes!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_carti);

        ListView listViewCarti = findViewById(R.id.listViewCarti);

        if (getIntent().hasExtra("LISTA_CARTI")) {
            listaPrimita = getIntent().getParcelableArrayListExtra("LISTA_CARTI");
        }
        if(listaPrimita == null) {
            listaPrimita = new ArrayList<>();
        }

        adapter = new CartiAdapter(listaPrimita, this, R.layout.adapter);
        listViewCarti.setAdapter(adapter);

        listViewCarti.setOnItemClickListener((parent, view, position, id) -> {
            pozitieModificata = position;
            Carte carteSelectata = listaPrimita.get(position);

            Intent intentEditare = new Intent(ListaCartiActivity.this, AdaugaCarte.class);
            intentEditare.putExtra("CARTE_EDITARE", carteSelectata);
            launcherEditare.launch(intentEditare);
        });

        listViewCarti.setOnItemLongClickListener((parent, view, position, id) -> {
            listaPrimita.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(ListaCartiActivity.this, "Cartea a fost ștearsă!", Toast.LENGTH_SHORT).show();
            return true;
        });
    }
}