package com.example.model;

import java.util.Objects;

public class Zaposleni {

    private String jmb;
    private String ime;
    private String prezime;
    private String adresaStanovanja;
    private String pozicija;
    private String brojTelefonaZaposlenog;
    public Zaposleni() {
    }
    public Zaposleni(String jmb, String ime, String prezime, String adresaStanovanja, String pozicija, String brojTelefonaZaposlenog) {
        this.jmb = jmb;
        this.ime = ime;
        this.prezime = prezime;
        this.adresaStanovanja = adresaStanovanja;
        this.pozicija = pozicija;
        this.brojTelefonaZaposlenog=brojTelefonaZaposlenog;
    }

    public Zaposleni(String jmb, String ime, String prezime, String adresaStanovanja, String pozicija) {
        this.jmb = jmb;
        this.ime = ime;
        this.prezime = prezime;
        this.adresaStanovanja = adresaStanovanja;
        this.pozicija = pozicija;
    }

    public String getJmb() {
        return jmb;
    }

    public void setJmb(String jmb) {
        this.jmb = jmb;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getAdresaStanovanja() {
        return adresaStanovanja;
    }

    public void setAdresaStanovanja(String adresaStanovanja) {
        this.adresaStanovanja = adresaStanovanja;
    }

    public String getPozicija() {
        return pozicija;
    }

    public void setPozicija(String pozicija) {
        this.pozicija = pozicija;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Zaposleni zaposleni = (Zaposleni) o;
        return Objects.equals(jmb, zaposleni.jmb);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jmb);
    }

    public String getBrojTelefonaZaposlenog() {
        return brojTelefonaZaposlenog;
    }

    public void setBrojTelefonaZaposlenog(String brojTelefonaZaposlenog) {
        this.brojTelefonaZaposlenog = brojTelefonaZaposlenog;
    }

    @Override
    public String toString() {
        return "Zaposleni{" +
                "jmb='" + jmb + '\'' +
                ", ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                ", adresaStanovanja='" + adresaStanovanja + '\'' +
                ", pozicija='" + pozicija + '\'' +
                ", brojTelefonaZaposlenog='" + brojTelefonaZaposlenog + '\'' +
                '}';
    }
}
