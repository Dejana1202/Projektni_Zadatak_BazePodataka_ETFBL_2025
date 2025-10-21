package com.example.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.Objects;

public class Ugovor_SP extends Ugovor{
    private String dispecer_zaposleni_jmb;
    private Integer prevoznik_idPrevoznika;
    private Integer posiljka_idPosiljke;

    public String getDispecer_zaposleni_jmb() {
        return dispecer_zaposleni_jmb;
    }

    public void setDispecer_zaposleni_jmb(String dispecer_zaposleni_jmb) {
        this.dispecer_zaposleni_jmb = dispecer_zaposleni_jmb;
    }

    public Integer getPrevoznik_idPrevoznika() {
        return prevoznik_idPrevoznika;
    }

    public void setPrevoznik_idPrevoznika(Integer prevoznik_idPrevoznika) {
        this.prevoznik_idPrevoznika = prevoznik_idPrevoznika;
    }

    public Integer getPosiljka_idPosiljke() {
        return posiljka_idPosiljke;
    }

    public void setPosiljka_idPosiljke(Integer posiljka_idPosiljke) {
        this.posiljka_idPosiljke = posiljka_idPosiljke;
    }

    public Ugovor_SP() {
        super();
    }

    public Ugovor_SP(Integer idUgovora, Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena) {
        super(idUgovora, datumPotpisivanja, datumIsteka, cijena);
    }

    public Ugovor_SP(Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena) {
        super(datumPotpisivanja, datumIsteka, cijena);
    }

    public Ugovor_SP(Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena, String dispecer_zaposleni_jmb, Integer prevoznik_idPrevoznika, Integer posiljka_idPosiljke) {
        super(datumPotpisivanja, datumIsteka, cijena);
        this.dispecer_zaposleni_jmb = dispecer_zaposleni_jmb;
        this.prevoznik_idPrevoznika = prevoznik_idPrevoznika;
        this.posiljka_idPosiljke = posiljka_idPosiljke;
    }

    public Ugovor_SP(Integer idUgovora, Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena, String dispecer_zaposleni_jmb, Integer prevoznik_idPrevoznika, Integer posiljka_idPosiljke) {
        super(idUgovora, datumPotpisivanja, datumIsteka, cijena);
        this.dispecer_zaposleni_jmb = dispecer_zaposleni_jmb;
        this.prevoznik_idPrevoznika = prevoznik_idPrevoznika;
        this.posiljka_idPosiljke = posiljka_idPosiljke;
    }

    @Override
    public String toString() {
        return "Ugovor_SP{" +
                "dispecer_zaposleni_jmb='" + dispecer_zaposleni_jmb + '\'' +
                ", prevoznik_idPrevoznika=" + prevoznik_idPrevoznika +
                ", posiljka_idPosiljke=" + posiljka_idPosiljke +
                '}';
    }

}
