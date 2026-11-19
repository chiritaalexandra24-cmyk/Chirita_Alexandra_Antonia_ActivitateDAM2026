package com.example.laborator_4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class adapterImagini extends BaseAdapter {

    private List<VizualizareCarti> listaImag;
    private Context ctx;
    private int resursaLayout;

    public adapterImagini(List<VizualizareCarti> listaImag, Context ctx, int resursaLayout) {
        this.listaImag = listaImag;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }

    @Override
    public int getCount() { return listaImag.size(); }

    @Override
    public Object getItem(int position) { return listaImag.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(resursaLayout, parent, false);

        ImageView imgvPoza = v.findViewById(R.id.imgvadapterImagini);
        TextView tvPza = v.findViewById(R.id.tvadapterimagini);

        VizualizareCarti cart = (VizualizareCarti) getItem(position);
        tvPza.setText(cart.getNume());

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                InputStream in = new URL(cart.getUrlImg()).openStream();
                Bitmap bitmap = BitmapFactory.decodeStream(in);
                handler.post(() -> imgvPoza.setImageBitmap(bitmap));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        return v;
    }
}