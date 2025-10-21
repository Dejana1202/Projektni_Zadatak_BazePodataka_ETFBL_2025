package com.example.model;

public class Telefon {
private String brojTelefonaZaposlenog;
private String jmb;

    public Telefon() {}

    public Telefon( String jmb,String brojTelefonaZaposlenog) {
        this.brojTelefonaZaposlenog = brojTelefonaZaposlenog;
        this.jmb = jmb;
    }

    public Telefon(String brojTelefonaZaposlenog) {
        this.brojTelefonaZaposlenog = brojTelefonaZaposlenog;
    }

    public String getBrojTelefonaZaposlenog() {
        return brojTelefonaZaposlenog;
    }

    public void setBrojTelefonaZaposlenog(String brojTelefonaZaposlenog) {
        this.brojTelefonaZaposlenog = brojTelefonaZaposlenog;
    }

    public String getJmb() {
        return jmb;
    }

    public void setJmb(String jmb) {
        this.jmb = jmb;
    }
}
