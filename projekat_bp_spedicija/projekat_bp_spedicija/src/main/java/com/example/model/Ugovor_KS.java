package com.example.model;

import java.math.BigDecimal;
import java.sql.Date;

public class Ugovor_KS extends Ugovor{
private String dispecer_zaposleni_jmb;
private Integer klijent_idKlijenta;
private Integer posiljka_idPosiljke;

    public String getDispecer_zaposleni_jmb() {
        return dispecer_zaposleni_jmb;
    }

    public void setDispecer_zaposleni_jmb(String dispecer_zaposleni_jmb) {
        this.dispecer_zaposleni_jmb = dispecer_zaposleni_jmb;
    }

    public Integer getKlijent_idKlijenta() {
        return klijent_idKlijenta;
    }

    public void setKlijent_idKlijenta(Integer klijent_idKlijenta) {
        this.klijent_idKlijenta = klijent_idKlijenta;
    }

    public Integer getPosiljka_idPosiljke() {
        return posiljka_idPosiljke;
    }

    public void setPosiljka_idPosiljke(Integer posiljka_idPosiljke) {
        this.posiljka_idPosiljke = posiljka_idPosiljke;
    }

    public Ugovor_KS() {
        super();
    }

    public Ugovor_KS(Integer idUgovora, Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena) {
        super(idUgovora, datumPotpisivanja, datumIsteka, cijena);

    }

    public Ugovor_KS(Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena) {
        super(datumPotpisivanja, datumIsteka, cijena);
    }
    public Ugovor_KS(Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena, String dispecer_zaposleni_jmb, Integer klijent_idKlijenta, Integer posiljka_idPosiljke)
    {
        super(datumPotpisivanja, datumIsteka, cijena);
        this.dispecer_zaposleni_jmb=dispecer_zaposleni_jmb;
        this.posiljka_idPosiljke=posiljka_idPosiljke;
        this.klijent_idKlijenta=klijent_idKlijenta;
    }
    public Ugovor_KS(Integer idUgovora,Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena, String dispecer_zaposleni_jmb, Integer klijent_idKlijenta, Integer posiljka_idPosiljke)
    {
        super(idUgovora,datumPotpisivanja, datumIsteka, cijena);
        this.dispecer_zaposleni_jmb=dispecer_zaposleni_jmb;
        this.posiljka_idPosiljke=posiljka_idPosiljke;
        this.klijent_idKlijenta=klijent_idKlijenta;
    }

    @Override
    public String toString() {
        return "Ugovor_KS{" +
                "dispecer_zaposleni_jmb='" + dispecer_zaposleni_jmb + '\'' +
                ", klijent_idKlijenta='" + klijent_idKlijenta + '\'' +
                ", posiljka_idPosiljke='" + posiljka_idPosiljke + '\'' +
                '}';
    }

}
