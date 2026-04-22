package org.example.domain;

import net.datafaker.Faker;

import java.util.Random;

public class Elemento implements Comparable{
    private String id;
    private String categoria;
    private String palabra;

    public Elemento(String id, String categoria, String palabra) {
        this.id = id;
        this.categoria = categoria;
        this.palabra = palabra;
    }

    public Elemento(){
        Random rand = new Random();
        int numero = rand.nextInt(1,6);
        id = String.valueOf(rand.nextInt());
        if (numero==1){
            palabra = new Faker().eldenRing().npc();
        } else if (numero==2) {
            palabra = new Faker().eldenRing().location();
        } else if (numero == 3) {
            palabra = new Faker().eldenRing().skill();
        } else if (numero == 4) {
            palabra = new Faker().eldenRing().spell();
        } else {
            palabra = new Faker().eldenRing().weapon();
        }
        categoria = "Elden Ring";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPalabra() {
        return palabra;
    }

    public void setPalabra(String palabra) {
        this.palabra = palabra;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Elemento{" +
                "id=" + id + '\'' +
                ", categoria='" + categoria + '\'' +
                ", palabra='" + palabra + '\'' +
                '}'+ "\n";
    }

    public String toStringFichero(){
        StringBuilder sb = new StringBuilder();
        sb.append(this.id);
        sb.append(";");
        sb.append(this.palabra);
        sb.append(";");
        sb.append(this.categoria);
        return sb.toString();
    }

    @Override
    public int compareTo(Object o) {
        int retorno = this.categoria.compareToIgnoreCase(((Elemento)o).getCategoria());
        if (retorno == 0){
            retorno = this.palabra.compareToIgnoreCase(((Elemento)o).getPalabra());
        }
        return retorno;
    }
}
