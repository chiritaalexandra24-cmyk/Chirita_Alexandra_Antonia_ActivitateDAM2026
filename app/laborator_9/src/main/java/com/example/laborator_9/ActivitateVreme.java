package com.example.laborator_9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ActivitateVreme extends AppCompatActivity {

    private static final String API_KEY = "zpka_59f3e41d03f6452ea627c556ca01886b_a4ba76dc";
    private EditText etOras;
    private Spinner spZile;
    private Button btnCauta;
    private TextView tvRezultat;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitate_vreme);

        etOras = findViewById(R.id.etAlegeOras);
        spZile = findViewById(R.id.spZile);
        btnCauta = findViewById(R.id.btnCautare);
        tvRezultat = findViewById(R.id.tvRezultat);

        String[] optiuniZile = {"1 zi", "5 zile"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, optiuniZile);
        spZile.setAdapter(adapter);

        btnCauta.setOnClickListener(v -> {
            String oras = etOras.getText().toString().trim();
            if (!oras.isEmpty()) {
                boolean este5Zile = spZile.getSelectedItemPosition() == 1;
                obtineVremea(oras, este5Zile);
            } else {
                Toast.makeText(this, "Alege oras", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void obtineVremea(String oras, boolean este5Zile) {
        executor.execute(() -> {
            try {
                String orasEncodat = URLEncoder.encode(oras, "UTF-8");
                String linkOras = "https://dataservice.accuweather.com/locations/v1/cities/search?apikey=" + API_KEY + "&q=" + orasEncodat;

                String raspunsOras = citesteDeLaUrl(linkOras);
                JSONArray vectorOrase = new JSONArray(raspunsOras);

                if (vectorOrase.length() == 0) {
                    handler.post(() -> tvRezultat.setText("Orașul nu a fost găsit."));
                    return;
                }

                JSONObject obiectOras = vectorOrase.getJSONObject(0);
                String cheieOras = obiectOras.getString("Key");

                String tipPerioada = este5Zile ? "5day" : "1day";
                String linkVreme = "https://dataservice.accuweather.com/forecasts/v1/daily/" + tipPerioada + "/" + cheieOras + "?apikey=" + API_KEY + "&metric=true";

                String raspunsVreme = citesteDeLaUrl(linkVreme);
                JSONObject obiectVreme = new JSONObject(raspunsVreme);
                JSONArray dailyForecasts = obiectVreme.getJSONArray("DailyForecasts");

                StringBuilder rezultatFinal = new StringBuilder();
                rezultatFinal.append("Cod oraș: ").append(cheieOras).append("\n\n");

                for (int i = 0; i < dailyForecasts.length(); i++) {
                    JSONObject zi = dailyForecasts.getJSONObject(i);
                    String data = zi.getString("Date").substring(0, 10); // Luăm doar YYYY-MM-DD

                    JSONObject temperature = zi.getJSONObject("Temperature");
                    JSONObject minObj = temperature.getJSONObject("Minimum");
                    JSONObject maxObj = temperature.getJSONObject("Maximum");

                    double tempMin = minObj.getDouble("Value");
                    double tempMax = maxObj.getDouble("Value");
                    String unitate = maxObj.getString("Unit");

                    rezultatFinal.append("Data: ").append(data).append("\n")
                            .append("Min: ").append(tempMin).append(" °").append(unitate)
                            .append(" | Max: ").append(tempMax).append(" °").append(unitate)
                            .append("\n\n");
                }

                handler.post(() -> tvRezultat.setText(rezultatFinal.toString()));

            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> Toast.makeText(this, "Eroare: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        });
    }

    private String citesteDeLaUrl(String link) throws Exception {
        URL url = new URL(link);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder builder = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            builder.append(line);
        }
        reader.close();
        conn.disconnect();
        return builder.toString();
    }
}