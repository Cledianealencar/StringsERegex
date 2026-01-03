/*
Ana está desenvolvendo um sistema de edição de textos e precisa substituir
uma palavra específica por outra em um texto. Crie um programa que:

Receba um texto, uma palavra a ser substituída e uma nova palavra, exiba
o texto com as substituições realizadas.
Se a palavra a ser substituída não for encontrada no texto, o programa
deve informar ao usuário que a palavra não foi encontrada e encerrar a execução.
 */

//replace() para substituir a palavra
package SubstituindoParteDeUmaString;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o texto: ");
        String texto = scanner.nextLine();

        System.out.print("Digite a palavra a ser substituída: ");
        String palavraAntiga = scanner.nextLine();

        if (!texto.contains(palavraAntiga)) {
            System.out.println("Palavra não encontrada.");
            scanner.close();
            return;
        }

        System.out.print("Digite a nova palavra: ");
        String palavraNova = scanner.nextLine();

        String textoModificado = texto.replace(palavraAntiga, palavraNova);
        System.out.println("Texto modificado: " + textoModificado);

        scanner.close();
    }
}
