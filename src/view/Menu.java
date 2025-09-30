package view;

import java.util.Scanner;
import model.Produto;
import model.ProdutoFisico;
import model.ProdutoDigital;
import repository.ProdutoRepository;
import controller.ProdutoController;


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
        ProdutoController controller = new ProdutoController();


        sobre(); // Exibe informações do sistema no início

        while (opcao != 5) {

            System.out.println("\n==============================");
            System.out.println("     E-COMMERCE DA ALE   ");
            System.out.println("==============================");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("3 - Buscar Produto por ID");
            System.out.println("4 - Deletar Produto por ID");
            System.out.println("5 - Sair");
            System.out.print("Digite a opção desejada: ");
            opcao = leia.nextInt();
            leia.nextLine(); // Limpa o Enter que ficou no buffer

            switch (opcao) {

            case 1:
                System.out.println("Cadastrar Produto...");

                System.out.print("Digite o nome do produto: ");
                String nome = leia.nextLine();

                System.out.print("Digite o preço do produto: ");
                double preco = leia.nextDouble();
                leia.nextLine(); // limpa o buffer

                System.out.print("Digite o tipo (1 - Físico | 2 - Digital): ");
                int tipo = leia.nextInt();
                leia.nextLine();

                Produto novoProduto;

                if (tipo == 1) {
                    System.out.print("Digite o peso do produto (kg): ");
                    double peso = leia.nextDouble();
                    leia.nextLine();
                    novoProduto = new ProdutoFisico(0, nome, preco, peso);
                } else {
                    System.out.print("Digite o tamanho do arquivo (MB): ");
                    int tamanho = leia.nextInt();
                    leia.nextLine();
                    novoProduto = new ProdutoDigital(0, nome, preco, tamanho);
                }

                controller.cadastrar(novoProduto);
                keyPress(leia);
                break;

            case 2:
                controller.listarTodos();
                keyPress(leia);
                break;

            case 3:
                System.out.print("Digite o ID do produto: ");
                int idBusca = leia.nextInt();
                leia.nextLine();
                controller.procurarPorId(idBusca);
                keyPress(leia);
                break;

            case 4:
                System.out.print("Digite o ID do produto que deseja deletar: ");
                int idDelete = leia.nextInt();
                leia.nextLine();
                controller.deletar(idDelete);
                keyPress(leia);
                break;

            case 5:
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
