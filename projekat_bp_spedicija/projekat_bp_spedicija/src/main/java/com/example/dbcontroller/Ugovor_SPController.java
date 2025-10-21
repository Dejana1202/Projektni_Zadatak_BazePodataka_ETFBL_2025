package com.example.dbcontroller;

import com.example.model.Ugovor_KS;
import com.example.model.Ugovor_SP;
import com.example.wrapper.UgovorKSWrapper;
import com.example.wrapper.UgovorSPWrapper;

import java.util.List;

public class Ugovor_SPController {
    public static List<Ugovor_SP> selectAll()
    {
        return UgovorSPWrapper.selectAllUgovoriSP();
    }
    public static void dodajNoviUgovorSP(Ugovor_SP ugovorSp)
    {
        UgovorSPWrapper.dodajNoviUgovorSP(ugovorSp);
    }
}
