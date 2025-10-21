package com.example.model;

import java.util.Objects;

public class Klijent {
    private Integer idKlijenta;
    private String adresa;
    private String brojTelefona;
    private String nazivFirme;
    private String dispecer_zaposleni_jmb;

    public Klijent() {
        super();
    }

    public Klijent(String adresa, String brojTelefona, String nazivFirme,  String dispecer_zaposleni_jmb) {
        this.adresa = adresa;
        this.brojTelefona = brojTelefona;
        this.nazivFirme = nazivFirme;
        this.dispecer_zaposleni_jmb=dispecer_zaposleni_jmb;

    }

    public Klijent(Integer idKlijenta, String adresa, String brojTelefona, String nazivFirme, String dispecer_zaposleni_jmb) {
        this.idKlijenta = idKlijenta;
        this.adresa = adresa;
        this.brojTelefona = brojTelefona;
        this.nazivFirme = nazivFirme;
        this.dispecer_zaposleni_jmb = dispecer_zaposleni_jmb;
    }

    public Klijent(Integer idKlijenta, String adresa, String brojTelefona, String nazivFirme) {
        this.idKlijenta = idKlijenta;
        this.adresa = adresa;
        this.brojTelefona = brojTelefona;
        this.nazivFirme = nazivFirme;


    }

    public Integer getIdKlijenta() {
        return idKlijenta;
    }

    public String getAdresa() {
        return adresa;
    }

    public String getBrojTelefona() {
        return brojTelefona;
    }

    public String getNazivFirme() {
        return nazivFirme;
    }
    public String getDispecer_zaposleni_jmb() { return dispecer_zaposleni_jmb; }

    public void setIdKlijenta(Integer idKlijenta) {
        this.idKlijenta = idKlijenta;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    public void setNazivFirme(String nazivFirme) {
        this.nazivFirme = nazivFirme;
    }
    public String setDispecer_zaposleni_jmb(String dispecer_zaposleni_jmb) { this.dispecer_zaposleni_jmb=dispecer_zaposleni_jmb;
        return dispecer_zaposleni_jmb;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Klijent klijent = (Klijent) o;
        return Objects.equals(idKlijenta, klijent.idKlijenta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idKlijenta);
    }

    @Override
    public String toString() {
        return "Klijent{" +
                "idKlijenta=" + idKlijenta +
                ", adresa='" + adresa + '\'' +
                ", brojTelefona='" + brojTelefona + '\'' +
                ", nazivFirme='" + nazivFirme + '\'' +
                ", dispecer_zaposleni_jmb='" + dispecer_zaposleni_jmb + '\'' +
                '}';
    }
}
