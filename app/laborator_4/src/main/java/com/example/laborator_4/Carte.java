package com.example.laborator_4;

import android.os.Parcel;
import android.os.Parcelable;

public class Carte implements Parcelable {
    private String titlu;
    private String autor;
    private int anPublicare;
    private boolean esteDisponibila;

    public Carte() {}

    public Carte(String titlu, String autor, int anPublicare, boolean esteDisponibila){
        this.titlu = titlu;
        this.autor = autor;
        this.anPublicare = anPublicare;
        this.esteDisponibila = esteDisponibila;
    }

    protected Carte(Parcel in) {
        titlu = in.readString();
        autor = in.readString();
        anPublicare = in.readInt();
        esteDisponibila = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(titlu);
        dest.writeString(autor);
        dest.writeInt(anPublicare);
        dest.writeByte((byte) (esteDisponibila ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Carte> CREATOR = new Creator<Carte>() {
        @Override
        public Carte createFromParcel(Parcel in) {
            return new Carte(in);
        }
        @Override
        public Carte[] newArray(int size) {
            return new Carte[size];
        }
    };

    public String getTitlu() { return titlu; }
    public void setTitlu(String titlu) { this.titlu = titlu; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public int getAnPublicare() { return anPublicare; }
    public void setAnPublicare(int anPublicare) { this.anPublicare = anPublicare; }
    public boolean getEsteDisponibila() { return esteDisponibila; }
    public void setEsteDisponibila(boolean esteDisponibila) { this.esteDisponibila = esteDisponibila; }

    @Override
    public String toString(){
        return "Carte: "+titlu+" de "+autor+" (an aparitie: "+anPublicare+", disponibilitate: "+esteDisponibila+")";
    }
}