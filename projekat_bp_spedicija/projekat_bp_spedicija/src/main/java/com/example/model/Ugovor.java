package com.example.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.Objects;

public class Ugovor {

    private Integer idUgovora;
    private Date datumPotpisivanja;
    private Date datumIsteka;
    private BigDecimal cijena;

    public Ugovor() {
        super();
    }

    public Ugovor(Integer idUgovora, Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena) {
        this.idUgovora = idUgovora;
        this.datumPotpisivanja = datumPotpisivanja;
        this.datumIsteka = datumIsteka;
        this.cijena = cijena;
    }

    public Ugovor(Date datumPotpisivanja, Date datumIsteka, BigDecimal cijena) {
        this.datumPotpisivanja = datumPotpisivanja;
        this.datumIsteka = datumIsteka;
        this.cijena = cijena;
    }

    public Integer getIdUgovora() {
        return idUgovora;
    }

    public void setIdUgovora(Integer idUgovora) {
        this.idUgovora = idUgovora;
    }

    public Date getDatumPotpisivanja() {
        return datumPotpisivanja;
    }

    public void setDatumPotpisivanja(Date datumPotpisivanja) {
        this.datumPotpisivanja = datumPotpisivanja;
    }

    public Date getDatumIsteka() {
        return datumIsteka;
    }

    public void setDatumIsteka(Date datumIsteka) {
        this.datumIsteka = datumIsteka;
    }

    public BigDecimal getCijena() {
        return cijena;
    }

    public void setCijena(BigDecimal cijena) {
        this.cijena = cijena;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ugovor ugovor = (Ugovor) o;
        return Objects.equals(idUgovora, ugovor.idUgovora);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUgovora);
    }

    @Override
    public String toString() {
        return "Ugovor{" +
                "idUgovora=" + idUgovora +
                ", datumPotpisivanja=" + datumPotpisivanja +
                ", datumIsteka=" + datumIsteka +
                ", cijena=" + cijena +
                '}';
    }
}
