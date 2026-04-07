package org.example.ui;

import java.util.Scanner;

public class EntradaSalida {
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