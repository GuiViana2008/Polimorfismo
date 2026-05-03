/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exr_4.Interface;

public class Testeuncionario {
    public static void main(String[] args) {
        Funcionario f1 = new Gerente();
        Funcionario f2 = new Vendedor(10000);

        System.out.println(f1.calcularSalario());
        System.out.println(f2.calcularSalario());
    }
}