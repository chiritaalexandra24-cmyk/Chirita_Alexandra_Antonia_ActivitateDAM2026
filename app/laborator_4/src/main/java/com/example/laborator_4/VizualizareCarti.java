package com.example.laborator_4;

public class VizualizareCarti {

    private String nume;
    private String urlImg;
    private String urlWeb;

    public VizualizareCarti(String nume, String urlImg, String urlWeb){
        this.nume=nume;
        this.urlImg=urlImg;
        this.urlWeb=urlWeb;
    }


    public String getNume() {
        return nume;
    }

    public String getUrlImg() {
        return urlImg;
    }

    public String getUrlWeb() {
        return urlWeb;
    }
}
