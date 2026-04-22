package org.example.dao;

import org.example.domain.Elemento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class DaoElementosImplementacion implements DaoElementos{
    private Elementos lista;

    public DaoElementosImplementacion(Elementos lista) {
        this.lista = lista;
    }

    public DaoElementosImplementacion() {
        lista = new Elementos();
    }

    @Override
    public boolean isEmptyElementosList() {
        return lista.getListaElementos().isEmpty();
    }

    @Override
    public boolean insertarElemento(Elemento elemento) {
        return lista.getListaElementos().add(elemento);
    }

    @Override
    public boolean insertarElemento(String id, String palabra, String categoria) {
        return lista.getListaElementos().add(new Elemento(id,palabra,categoria));
    }

    @Override
    public List<Elemento> getElementos() {
        return lista.getListaElementos();
    }

    @Override
    public List<Elemento> getElementosCategoria(String categoria) {
        List<Elemento> copia = new ArrayList<>();
        for (int i = 0; i < lista.getListaElementos().size(); i++) {
            if (lista.getListaElementos().get(i).getCategoria().equalsIgnoreCase(categoria)){
                copia.add(lista.getListaElementos().get(i));
            }
        }
        return copia;
    }

    @Override
    public List<Elemento> listadoOrdenado(boolean ascendente) {
        List<Elemento> copiaOrd = new ArrayList<Elemento>(lista.getListaElementos());
        Collections.sort(copiaOrd);
        if (!ascendente){
            Collections.reverse(copiaOrd);
        }
        return copiaOrd;
    }

    @Override
    public boolean modificarCategoria(int id, String categoria) {
        boolean respuesta = false;
        for (int i = 0; i < lista.getListaElementos().size() && !respuesta; i++) {
            if (lista.getListaElementos().get(i).getId().equalsIgnoreCase(String.valueOf(id))){
                lista.getListaElementos().get(i).setCategoria(categoria);
                respuesta = true;
            }
        }
        return respuesta;
    }

    @Override
    public boolean modificarElemento(int id, String palabra) {
        boolean respuesta = false;
        for (int i = 0; i < lista.getListaElementos().size() && !respuesta; i++) {
            if (lista.getListaElementos().get(i).getId().equalsIgnoreCase(String.valueOf(id))){
                lista.getListaElementos().get(i).setPalabra(palabra);
                respuesta = true;
            }
        }
        return respuesta;
    }

    @Override
    public void eliminarElemento(Elemento Elemento) {

    }

    @Override
    public boolean eliminarElemento(int id) {
        boolean respuesta = false;
        for (int i = 0; i < lista.getListaElementos().size() && !respuesta; i++) {
            if (lista.getListaElementos().get(i).getId().equalsIgnoreCase(String.valueOf(id))){
                lista.getListaElementos().remove(i);
                respuesta = true;
            }
        }
        return respuesta;
    }

    @Override
    public String getPalabraAdivinar(String categoria) {
        String palabra ="";
        Random rand = new Random();
        while(palabra.isEmpty()){
            if (lista.getListaElementos().get(rand.nextInt()).getCategoria().equalsIgnoreCase(categoria)){
                palabra = lista.getListaElementos().get(rand.nextInt()).getCategoria();
            }
        }
        return palabra;
    }
}
