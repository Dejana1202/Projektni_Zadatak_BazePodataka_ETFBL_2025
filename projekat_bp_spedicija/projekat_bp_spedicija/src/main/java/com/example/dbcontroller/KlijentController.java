package com.example.dbcontroller;

import com.example.model.Klijent;
import com.example.wrapper.KlijentWrapper;

import java.util.List;

public class KlijentController {
    public static List<Klijent> selectAll()
    {
        return KlijentWrapper.selectAllKlijenti();
    }
    public static void dodajNovogKlijenta(Klijent klijent)
    {
        KlijentWrapper.dodajNovogKlijenta(klijent);
    }
    public static void azurirajZadatogKlijenta(Klijent klijent){
        KlijentWrapper.azurirajZadatogKlijenta(klijent);
    }
}
