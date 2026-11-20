package com.example.kartkowka2011;

public class Pytanie {
    private int idZdjecia;
    private String text;
    private String liczba;
    public Pytanie(int idZdjecia, String text){
        this.idZdjecia = idZdjecia;
        this.text = text;
        liczba = this.text;
    }

    public int getIdZdjecia() {
        return idZdjecia;
    }

    public void setIdZdjecia(int idZdjecia) {
        this.idZdjecia = idZdjecia;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getLiczba() {
        return liczba;
    }
}
