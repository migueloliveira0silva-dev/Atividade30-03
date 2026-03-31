/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividade4;

import java.util.Scanner;

/**
 *
 * @author 326128330
 */
public class Atividade4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

System.out.print("Digite um número inteiro: ");
int numero = sc.nextInt();


    long fatorial = 1;

    if (numero < 0) {
        System.out.println("Não existe fatorial de número negativo.");
    } else {
        for (int i = 1; i <= numero; i++) {
            fatorial *= i;
        }

        System.out.println("O fatorial de " + numero + " é: " + fatorial);
    }

    sc.close();
}


}
    

