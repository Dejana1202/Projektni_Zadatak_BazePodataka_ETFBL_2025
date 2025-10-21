package com.example.dbcontroller;

import com.example.model.Klijent;
import com.example.model.Posiljka;
import com.example.wrapper.KlijentWrapper;
import com.example.wrapper.PosiljkaWrapper;

import java.util.List;

public class PosiljkaController {
    public static List<Posiljka> selectAll()
    {
        return PosiljkaWrapper.selectAllPosiljke();
    }
    public static void dodajNovuPosiljku(Posiljka posiljka)
    {
        PosiljkaWrapper.dodajNovuPosiljku(posiljka);
    }
}
