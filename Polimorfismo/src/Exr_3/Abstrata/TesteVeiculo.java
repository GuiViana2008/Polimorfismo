/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exr_3.Abstrata;

public class TesteVeiculo {

    public static void moverVeiculo(Veiculo v) {
        v.mover();
    }

    public static void main(String[] args) {
        moverVeiculo(new Carro());
        moverVeiculo(new Bicicleta());
    }
}