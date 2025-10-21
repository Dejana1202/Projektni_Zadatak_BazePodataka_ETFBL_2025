package com.example.model;

import java.util.Objects;

public class Prevoznik {

    private Integer idPrevoznika;
    private String nazivPrevoznika;
    private String brojTelefona;
    private String adresaPrevoznika;
    private String dispecer_zaposleni_jmb;

    public Prevoznik() {
        super();
    }

    public Prevoznik(Integer idPrevoznika, String nazivPrevoznika, String brojTelefona, String adresaPrevoznika, String dispecer_zaposleni_jmb) {
        this.idPrevoznika = idPrevoznika;
        this.nazivPrevoznika = nazivPrevoznika;
        this.brojTelefona = brojTelefona;
        this.adresaPrevoznika = adresaPrevoznika;
        this.dispecer_zaposleni_jmb = dispecer_zaposleni_jmb;
    }

    public Prevoznik(String nazivPrevoznika, String brojTelefona, String adresaPrevoznika, String dispecer_zaposleni_jmb) {
        this.nazivPrevoznika = nazivPrevoznika;
        this.brojTelefona = brojTelefona;
        this.adresaPrevoznika = adresaPrevoznika;
        this.dispecer_zaposleni_jmb = dispecer_zaposleni_jmb;
    }

    public Integer getIdPrevoznika() {
        return idPrevoznika;
    }

    public void setIdPrevoznika(Integer idPrevoznika) {
        this.idPrevoznika = idPrevoznika;
    }

    public String getNazivPrevoznika() {
        return nazivPrevoznika;
    }

    public void setNazivPrevoznika(String nazivPrevoznika) {
        this.nazivPrevoznika = nazivPrevoznika;
    }

    public String getBrojTelefona() {
        return brojTelefona;
    }

    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    public String getAdresaPrevoznika() {
        return adresaPrevoznika;
    }

    public void setAdresaPrevoznika(String adresaPrevoznika) {
        this.adresaPrevoznika = adresaPrevoznika;
    }

    public String getDispecer_zaposleni_jmb() {
        return dispecer_zaposleni_jmb;
    }

    public void setDispecer_zaposleni_jmb(String dispecer_zaposleni_jmb) {
        this.dispecer_zaposleni_jmb = dispecer_zaposleni_jmb;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Prevoznik prevoznik = (Prevoznik) o;
        return Objects.equals(idPrevoznika, prevoznik.idPrevoznika);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPrevoznika);
    }

    @Override
    public String toString() {
        return "Prevoznik{" +
                "idPrevoznika=" + idPrevoznika +
                ", nazivPrevoznika='" + nazivPrevoznika + '\'' +
                ", brojTelefona='" + brojTelefona + '\'' +
                ", adresaPrevoznika='" + adresaPrevoznika + '\'' +
                ", dispecer_zaposleni_jmb='" + dispecer_zaposleni_jmb + '\'' +
                '}';
    }
}
