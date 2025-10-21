package com.example.dbcontroller;

import com.example.model.Posiljka;
import com.example.model.Ugovor_KS;
import com.example.wrapper.PosiljkaWrapper;
import com.example.wrapper.UgovorKSWrapper;

import java.util.List;

public class Ugovor_KSController {
    public static List<Ugovor_KS> selectAll()
    {
        return UgovorKSWrapper.selectAllUgovoriKS();
    }
    public static void dodajNoviUgovorKS(Ugovor_KS ugovorKs)
    {
        UgovorKSWrapper.dodajNoviUgovorKS(ugovorKs);
    }
}
