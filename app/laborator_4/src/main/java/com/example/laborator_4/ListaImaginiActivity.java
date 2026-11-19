package com.example.laborator_4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class ListaImaginiActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_imagini);

        List<VizualizareCarti> lista = new ArrayList<>();
        lista.add(new VizualizareCarti("The Picture of Dorian Gray", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT7wuOGQAPyUBFP77VubI5jIXqBLivDTlVtivIw51B1wg&s=10", "https://www.simonandschuster.co.uk/books/The-Picture-of-Dorian-Gray/Oscar-Wilde/9781625587534"));
        lista.add(new VizualizareCarti("The Divine Comedy", "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1657540227i/6656.jpg", "https://www.goodreads.com/book/show/6656.The_Divine_Comedy"));
        lista.add(new VizualizareCarti("Moara cu Noroc", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR_9b366am3RFWBV9bkgWLpFMZ3_DzHAzQJw_39uqH79j1kPPn-4f_6fZI&s=10", "https://www.libris.ro/carte/moara-cu-noroc-ioan-slavici/38425436?srsltid=AYCX9vL1_vScjzda7SmBPyhHusFzE8VVYsMsu13sVOQUAlMEa8CEC6v9"));
        lista.add(new VizualizareCarti("Pride and Prejudice", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSmjlnRx8--HlpBvhG6z8rYD4pChqhvft71XWxs-U1vhfNAf_mmM_9AVHs&s=10", "https://www.goodreads.com/ro/book/show/129915654-pride-and-prejudice"));
        lista.add(new VizualizareCarti("Murder On The Orient Express", "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1733926500i/853510.jpg", "https://www.goodreads.com/book/show/853510.Murder_on_the_Orient_Express"));


        ListView lv = findViewById(R.id.lvImaginiCarti);
        adapterImagini adapter = new adapterImagini(lista, ListaImaginiActivity.this, R.layout.adapter_imagini);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((parent, view, position, id) -> {
            VizualizareCarti selectata = lista.get(position);
            Intent intent = new Intent(ListaImaginiActivity.this, WebViewsActivity.class);
            intent.putExtra("URL_WEB", selectata.getUrlWeb());
            startActivity(intent);
        });
    }
}