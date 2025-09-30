package view;

import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n==============================");
            System.out.println("     E-COMMERCE DA ALE   ");
            System.out.println("==============================");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("3 - Sair");
            System.out.print("Digite a opção desejada: ");
            opcao = leia.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar Produto...");
                    break;
                case 2:
                    System.out.println("Listar Produtos...");
                    break;
                case 3:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        leia.close();
    }
}
