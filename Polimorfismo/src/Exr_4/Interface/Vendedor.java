/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exr_4.Interface;

public class Vendedor implements Funcionario {
    private double vendas;

    public Vendedor(double vendas) {
        this.vendas = vendas;
    }

    public double calcularSalario() {
        return 2000 + vendas * 0.1;
    }
}