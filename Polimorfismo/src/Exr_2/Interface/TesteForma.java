/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exr_2.Interface;

import java.util.ArrayList;

public class TesteForma {
    public static void main(String[] args) {
        ArrayList<Forma> lista = new ArrayList<>();

        lista.add(new Circulo(2));
        lista.add(new Retangulo(3, 4));

        for (Forma f : lista) {
            System.out.println(f.calcularArea());
        }
    }
}
