/*
Carlos esta desenvolvendo um sistema de relatórios e precisa padronizar
o texto para que todos os títulos estejam em maiúsculas e as descrições
em minúsculas. Faça um programa que receba um texto e exiba o texto em
maiúsculas e o texto em minúsculas.
 */
//toUpperCase(),toLowerCase()
package ConvertendoParaMaiusculasEMinusculas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o texto: ");
        String texto = scanner.nextLine();

        String maiusculas = texto.toUpperCase();
        String minusculas = texto.toLowerCase();

        System.out.println("Texto em maiúsculas: " + maiusculas);
        System.out.println("Texto em minúsculas: " + minusculas);
        scanner.close();
    }
}
