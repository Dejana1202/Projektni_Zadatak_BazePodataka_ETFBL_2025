package com.example.dbcontroller;

import com.example.model.Klijent;
import com.example.model.Prevoznik;
import com.example.wrapper.KlijentWrapper;
import com.example.wrapper.PrevoznikWrapper;

import java.util.List;

public class PrevoznikController {
    public static List<Prevoznik> selectAll()
    {
        return PrevoznikWrapper.selectAllPrevoznici();
    }
    public static void dodajNovogPrevoznika(Prevoznik prevoznik)
    {
        PrevoznikWrapper.dodajNovogPrevoznika(prevoznik);
    }
    public static void azurirajZadatogPrevoznika(Prevoznik prevoznik){
        PrevoznikWrapper.azurirajZadatogPrevoznika(prevoznik);
    }
}
