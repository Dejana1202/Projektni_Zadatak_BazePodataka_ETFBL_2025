package com.example.dbcontroller;

import com.example.model.Klijent;
import com.example.model.Skladiste;
import com.example.wrapper.KlijentWrapper;
import com.example.wrapper.SkladisteWrapper;

import java.util.List;

public class SkladisteController {
    public static List<Skladiste> selectAll()
    {
        return SkladisteWrapper.selectAllSkladista();
    }
    public static void dodajNovoSkladiste(Skladiste skladiste)
    {
        SkladisteWrapper.dodajNovoSkladiste(skladiste);
    }
    public static void azurirajZadatoSkladiste(Skladiste skladiste){
        SkladisteWrapper.azurirajZadatoSkladiste(skladiste);
    }
}
