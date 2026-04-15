package org.example.ui;

import org.example.service.GestionElementos;
import org.example.service.GestionElementosImplementacion;

import java.util.Scanner;

public class EntradaSalida {
    private GestionElementos servicio;

    public EntradaSalida(GestionElementos servicio) {
        this.servicio = servicio;
    }

    public EntradaSalida(){
        servicio = new GestionElementosImplementacion();
    }

    public static String entradaTexto(){
        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }

    public static void salidaTexto(String texto){
        System.out.println(texto);
    }

    public static void salidaSinSalto(String texto){
        System.out.print(texto);
    }

    public static int entradaNumero(){
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }



}