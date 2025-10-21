package com.example.dbcontroller;

import com.example.model.Telefon;
import com.example.model.Zaposleni;
import com.example.wrapper.TelefonWrapper;
import com.example.wrapper.ZaposleniWrapper;

import java.util.List;

public class TelefonController {


    public static List<Telefon> selectAll()
    {
        return TelefonWrapper.selectAllTelefoni();
    }
//    public static void dodajNoviTelefon(Telefon telefon)
//    {
//        TelefonWrapper.dodajNoviTelefon(telefon);
//    }
}
