package com.example.model;

import java.math.BigDecimal;
import java.sql.Date;

public class UgovoriPodaci {
    private Integer idPosiljke;
    private String sifraPosiljke;
    private Integer idUgovoraKS;
    private BigDecimal cijenaUgovoraKS;

    private Integer idKlijenta;
    private String jmbDispeceraKS;

    private Integer idUgovoraSP;
    private BigDecimal cijenaUgovoraSP;
    private Integer idPrevoznika;
    private String jmbDispeceraSP;

    public UgovoriPodaci() {
        super();
    }


public UgovoriPodaci(Integer idPosiljke, String sifraPosiljke, Integer idUgovoraKS, String jmbDispeceraKS, Integer idKlijenta, BigDecimal cijenaUgovoraKS,
                     Integer idUgovoraSP, String jmbDispeceraSP, Integer idPrevoznika, BigDecimal cijenaUgovoraSP) {
    this.idPosiljke = idPosiljke;
    this.sifraPosiljke = sifraPosiljke;
    this.idUgovoraKS = idUgovoraKS;
    this.cijenaUgovoraKS = cijenaUgovoraKS;
    this.idKlijenta = idKlijenta;
    this.jmbDispeceraKS = jmbDispeceraKS;
    this.idUgovoraSP = idUgovoraSP;
    this.cijenaUgovoraSP = cijenaUgovoraSP;
    this.idPrevoznika = idPrevoznika;
    this.jmbDispeceraSP = jmbDispeceraSP;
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

    public Integer getIdUgovoraKS() {
        return idUgovoraKS;
    }

    public void setIdUgovoraKS(Integer idUgovoraKS) {
        this.idUgovoraKS = idUgovoraKS;
    }

    public BigDecimal getCijenaUgovoraKS() {
        return cijenaUgovoraKS;
    }

    public void setCijenaUgovoraKS(BigDecimal cijenaUgovoraKS) {
        this.cijenaUgovoraKS = cijenaUgovoraKS;
    }

    public Integer getIdKlijenta() {
        return idKlijenta;
    }

    public void setIdKlijenta(Integer idKlijenta) {
        this.idKlijenta = idKlijenta;
    }

    public String getJmbDispeceraKS() {
        return jmbDispeceraKS;
    }

    public void setJmbDispeceraKS(String jmbDispeceraKS) {
        this.jmbDispeceraKS = jmbDispeceraKS;
    }

    public Integer getIdUgovoraSP() {
        return idUgovoraSP;
    }

    public void setIdUgovoraSP(Integer idUgovoraSP) {
        this.idUgovoraSP = idUgovoraSP;
    }

    public BigDecimal getCijenaUgovoraSP() {
        return cijenaUgovoraSP;
    }

    public void setCijenaUgovoraSP(BigDecimal cijenaUgovoraSP) {
        this.cijenaUgovoraSP = cijenaUgovoraSP;
    }

    public Integer getIdPrevoznika() {
        return idPrevoznika;
    }

    public void setIdPrevoznika(Integer idPrevoznika) {
        this.idPrevoznika = idPrevoznika;
    }

    public String getJmbDispeceraSP() {
        return jmbDispeceraSP;
    }

    public void setJmbDispeceraSP(String jmbDispeceraSP) {
        this.jmbDispeceraSP = jmbDispeceraSP;
    }

    @Override
    public String toString() {
        return "UgovoriPodaci{" +
                "idPosiljke=" + idPosiljke +
                ", sifraPosiljke='" + sifraPosiljke + '\'' +
                ", idUgovoraKS=" + idUgovoraKS +
                ", cijenaUgovoraKS=" + cijenaUgovoraKS +
                ", idKlijenta='" + idKlijenta + '\'' +
                ", jmbDispeceraKS='" + jmbDispeceraKS + '\'' +
                ", idUgovoraSP=" + idUgovoraSP +
                ", cijenaUgovoraSP=" + cijenaUgovoraSP +
                ", idPrevoznika=" + idPrevoznika +
                ", jmbDispeceraSP='" + jmbDispeceraSP + '\'' +
                '}';
    }
}
