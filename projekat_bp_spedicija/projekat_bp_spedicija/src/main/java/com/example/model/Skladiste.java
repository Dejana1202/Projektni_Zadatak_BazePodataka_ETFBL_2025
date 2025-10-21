package com.example.model;

import java.util.Objects;

public class Skladiste {
    private Integer idSkladista;
    private String kontaktTelefonSkladista;
    private String adresaSkladista;
    private Integer klijent_idKlijenta;

    public Skladiste() {
        super();
    }

    public Skladiste(Integer idSkladista, String kontaktTelefonSkladista, String adresaSkladista, Integer klijent_idKlijenta) {
        this.idSkladista = idSkladista;
        this.kontaktTelefonSkladista = kontaktTelefonSkladista;
        this.adresaSkladista = adresaSkladista;
        this.klijent_idKlijenta = klijent_idKlijenta;
    }

    public Skladiste(String kontaktTelefonSkladista, String adresaSkladista, Integer klijent_idKlijenta) {
        this.kontaktTelefonSkladista = kontaktTelefonSkladista;
        this.adresaSkladista = adresaSkladista;
        this.klijent_idKlijenta = klijent_idKlijenta;
    }

    public Integer getIdSkladista() {
        return idSkladista;
    }

    public void setIdSkladista(Integer idSkladista) {
        this.idSkladista = idSkladista;
    }

    public String getKontaktTelefonSkladista() {
        return kontaktTelefonSkladista;
    }

    public void setKontaktTelefonSkladista(String kontaktTelefonSkladista) {
        this.kontaktTelefonSkladista = kontaktTelefonSkladista;
    }

    public String getAdresaSkladista() {
        return adresaSkladista;
    }

    public void setAdresaSkladista(String adresaSkladista) {
        this.adresaSkladista = adresaSkladista;
    }

    public Integer getKlijent_idKlijenta() {
        return klijent_idKlijenta;
    }

    public void setKlijent_idKlijenta(Integer klijent_idKlijenta) {
        this.klijent_idKlijenta = klijent_idKlijenta;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Skladiste skladiste = (Skladiste) o;
        return Objects.equals(idSkladista, skladiste.idSkladista);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSkladista);
    }

    @Override
    public String toString() {
        return "Skladiste{" +
                "idSkladista=" + idSkladista +
                ", kontaktTelefonSkladista='" + kontaktTelefonSkladista + '\'' +
                ", adresaSkladista='" + adresaSkladista + '\'' +
                ", klijent_idKlijenta=" + klijent_idKlijenta +
                '}';
    }
}
