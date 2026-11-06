package com.example.laborator_4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class CartiAdapter extends BaseAdapter {

    private List<Carte> listaCarti = null;
    private Context ctx;
    private int resursaLayout;

    public CartiAdapter(List<Carte> _carti, Context _ctx, int _resursaLayout){
        this.listaCarti=_carti;
        this.ctx=_ctx;
        this.resursaLayout=_resursaLayout;
    }


    @Override
    public int getCount() {
        return listaCarti.size();
    }

    @Override
    public Object getItem(int i) {
        return listaCarti.get(i);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v= inflater.inflate(resursaLayout, parent, false);

        TextView titluTV = v.findViewById(R.id.tvTitluCarte);
        TextView autorTV = v.findViewById(R.id.tvAutor);
        TextView disponibilitateTV = v.findViewById(R.id.tvEsteDisponibila);
        TextView anAparitieTV = v.findViewById(R.id.tvAn);

        Carte carte = (Carte) getItem(position);

        titluTV.setText(carte.getTitlu());
        autorTV.setText(carte.getAutor());
        anAparitieTV.setText(String.valueOf(carte.getAnPublicare()));
        disponibilitateTV.setText(carte.getEsteDisponibila() ? "Disponibilă" : "Indisponibilă");

        return v;

    }


}
