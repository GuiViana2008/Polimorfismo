/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exr_5.Interface;

public class TesteInstrumento{
    public static void main(String[] args) {
        Instrumento i1 = new Guitarra();
        Instrumento i2 = new Piano();

        i1.tocar();
        i2.tocar();
    }
}
