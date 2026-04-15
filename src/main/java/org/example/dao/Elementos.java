package org.example.dao;

import org.example.domain.Elemento;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Elementos {
    private final List<Elemento> listaElementos;


    public Elementos(){
        listaElementos = new ArrayList<Elemento>();
        for (int i = 0; i < 100; i++) {
            listaElementos.add(new Elemento());
        }
    }

    public List<Elemento> getListaElementos() {
        return listaElementos;
    }

    public void vaciarLista(){
        this.listaElementos.clear();
    }

    public void reemplazarLista(List<Elemento> listaElementos){
        this.listaElementos.clear();
        this.listaElementos.addAll(listaElementos);
    }

    @Override
    public String toString() {
        return "Elementos{" +
                "listaElementos=" + listaElementos +
                '}';
    }

}
