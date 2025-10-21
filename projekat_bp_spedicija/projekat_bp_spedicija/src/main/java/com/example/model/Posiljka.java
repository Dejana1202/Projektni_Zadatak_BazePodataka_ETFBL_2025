package com.example.model;

import java.math.BigDecimal;
//import java.util.Date;

import java.sql.Date;

import java.util.Objects;

public class Posiljka {
    private Integer idPosiljke;
    private String sifraPosiljke;
//    private Float tezinaKg;
//    private Float zapreminaUm3;
private BigDecimal tezina;
private BigDecimal zapremina;
    private Date datumSlanja;
    private Date datumIsporuke;
    private String vrstaRobe;
    private String usloviTransporta;
    private enum Stanje {
        ceka_slanje,
        salje_se,
        poslato
    }
    private Stanje stanje;
    private String odrediste;
    private Integer skladiste_idSkladista;

    public Posiljka() {
        super();
    }

    public Posiljka(Integer idPosiljke, String sifraPosiljke, BigDecimal tezina, BigDecimal zapremina, Date datumSlanja,
                    Date datumIsporuke, String vrstaRobe, String usloviTransporta, String stanje, String odrediste, Integer skladiste_idSkladista) {
        this.idPosiljke = idPosiljke;
        this.sifraPosiljke = sifraPosiljke;
        this.tezina = tezina;
        this.zapremina = zapremina;
        this.datumSlanja = datumSlanja;
        this.datumIsporuke = datumIsporuke;
        this.vrstaRobe = vrstaRobe;
        this.usloviTransporta = usloviTransporta;
        this.stanje= Stanje.valueOf(stanje);

        //this.stanje = stanje;
        this.odrediste = odrediste;
        this.skladiste_idSkladista = skladiste_idSkladista;
    }

    public Posiljka(String sifraPosiljke, BigDecimal tezina, BigDecimal zapremina, Date datumSlanja, Date datumIsporuke,
                    String vrstaRobe, String usloviTransporta, String stanje, String odrediste, Integer skladiste_idSkladista) {
        this.sifraPosiljke = sifraPosiljke;
        this.tezina = tezina;
        this.zapremina = zapremina;
        this.datumSlanja = datumSlanja;
        this.datumIsporuke = datumIsporuke;
        this.vrstaRobe = vrstaRobe;
        this.usloviTransporta = usloviTransporta;
        //this.stanje = stanje;
        this.stanje= Stanje.valueOf(stanje);
        this.odrediste = odrediste;
        this.skladiste_idSkladista = skladiste_idSkladista;
    }

    public BigDecimal getTezina() {
        return tezina;
    }

    public void setTezina(BigDecimal tezina) {
        this.tezina = tezina;
    }

    public BigDecimal getZapremina() {
        return zapremina;
    }

    public void setZapremina(BigDecimal zapremina) {
        this.zapremina = zapremina;
    }

    public Integer getIdPosiljke() {
        return idPosiljke;
    }

    public void setIdPosiljke(Integer idPosiljke) {
        this.idPosiljke = idPosiljke;
    }

    public String getSifraPosiljke() {
        return sifraPosiljke;
    }

    public void setSifraPosiljke(String sifraPosiljke) {
        this.sifraPosiljke = sifraPosiljke;
    }


    public java.sql.Date getDatumSlanja() {
        return datumSlanja;
    }

    public void setDatumSlanja(Date datumSlanja) {
        this.datumSlanja = datumSlanja;
    }

    public java.sql.Date getDatumIsporuke() {
        return datumIsporuke;
    }

    public void setDatumIsporuke(Date datumIsporuke) {
        this.datumIsporuke = datumIsporuke;
    }

    public String getVrstaRobe() {
        return vrstaRobe;
    }

    public void setVrstaRobe(String vrstaRobe) {
        this.vrstaRobe = vrstaRobe;
    }

    public String getUsloviTransporta() {
        return usloviTransporta;
    }

    public void setUsloviTransporta(String usloviTransporta) {
        this.usloviTransporta = usloviTransporta;
    }


    public String getStanje() {
        return stanje.toString();
    }

    public void setStanje(Stanje stanje) {
        this.stanje = stanje;
    }

    public String getOdrediste() {
        return odrediste;
    }

    public void setOdrediste(String odrediste) {
        this.odrediste = odrediste;
    }

    public Integer getSkladiste_idSkladista() {
        return skladiste_idSkladista;
    }

    public void setSkladiste_idSkladista(Integer skladiste_idSkladista) {
        this.skladiste_idSkladista = skladiste_idSkladista;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Posiljka posiljka = (Posiljka) o;
        return Objects.equals(idPosiljke, posiljka.idPosiljke);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPosiljke);
    }

    @Override
    public String toString() {
        return "Posiljka{" +
                "idPosiljke=" + idPosiljke +
                ", sifraPosiljke='" + sifraPosiljke + '\'' +
                ", tezina=" + tezina +
                ", zapremina=" + zapremina +
                ", datumSlanja=" + datumSlanja +
                ", datumIsporuke=" + datumIsporuke +
                ", vrstaRobe='" + vrstaRobe + '\'' +
                ", usloviTransporta='" + usloviTransporta + '\'' +
                ", stanje=" + stanje +
                ", odrediste='" + odrediste + '\'' +
                ", skladiste_idSkladista=" + skladiste_idSkladista +
                '}';
    }

}
