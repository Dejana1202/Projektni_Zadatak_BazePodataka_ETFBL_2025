package com.example.dbcontroller;

import com.example.model.Dispecer;
import com.example.wrapper.DispecerWrapper;

import java.util.List;

public class DispecerController {
    public static List<Dispecer> selectAll()
    {
        return DispecerWrapper.selectAllDispeceri();
    }

}
