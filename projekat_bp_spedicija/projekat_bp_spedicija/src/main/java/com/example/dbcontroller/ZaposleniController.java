package com.example.dbcontroller;

import com.example.model.Dispecer;
import com.example.model.Klijent;
import com.example.model.Telefon;
import com.example.model.Zaposleni;
import com.example.wrapper.DispecerWrapper;
import com.example.wrapper.KlijentWrapper;
import com.example.wrapper.ZaposleniWrapper;

import java.util.List;

public class ZaposleniController {
    public static List<Zaposleni> selectAll()
    {
        return ZaposleniWrapper.selectAllZaposleni();
    }
    public static void dodajNovogZaposlenog(Zaposleni zaposlen, Telefon telefon)
    {
        ZaposleniWrapper.dodajNovogZaposlenog(zaposlen, telefon);
    }
}
