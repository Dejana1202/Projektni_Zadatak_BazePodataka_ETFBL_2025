package com.example.dbcontroller;

import com.example.model.UgovoriPodaci;
import com.example.wrapper.UgovoriWrapper;

import java.math.BigDecimal;
import java.util.List;

public class UgovoriController {
    public static List<UgovoriPodaci> selectAll()
    {
        return UgovoriWrapper.selectAllUgovoriPosiljke();
    }
    public static BigDecimal getZaradaZaIzabraniIdPosiljke(Integer idPosiljke)
    {
        return UgovoriWrapper.getZaradaZaIzabraniIdPosiljke(idPosiljke);
    }
}
