package view;

import java.util.Scanner;
import model.Produto;
import model.ProdutoFisico;
import model.ProdutoDigital;
import repository.ProdutoRepository;


public class Menu {

    // Método sobre()
    public static void sobre() {
        System.out.println("\nSistema E-commerce da Ale");
        System.out.println("Desenvolvido por Alessandra");
        System.out.println("Versão 1.0 - Setembro/2025");
    }

    // Método keyPress()
    public static void keyPress(Scanner leia) {
        System.out.println("\nPressione Enter para continuar...");
        leia.nextLine();
    }

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        int opcao = 0;

        sobre(); // Exibe informações do sistema no início

        while (opcao != 3) {
            System.out.println("\n==============================");
            System.out.println("     E-COMMERCE DA ALE   ");
            System.out.println("==============================");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("3 - Sair");
            System.out.print("Digite a opção desejada: ");
            opcao = leia.nextInt();
            leia.nextLine(); // Limpa o Enter que ficou no buffer

            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar Produto...");
                    keyPress(leia);
                    break;
                case 2:
                    Produto p1 = new ProdutoFisico(1, "Camiseta", 49.90, 0.3);
                    Produto p2 = new ProdutoDigital(2, "E-book Java", 29.90, 5);

                    p1.visualizar();
                    System.out.println();
                    p2.visualizar();

                    keyPress(leia);
                    break;

                case 3:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    keyPress(leia);
            }
        }

        leia.close();
    }
}
