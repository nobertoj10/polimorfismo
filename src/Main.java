// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Gerenciador sistema = new Gerenciador();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        System.out.println(" SISTEMA DE GERENCIAMENTO DE PRODUTOS");

        do {
            System.out.println("\n==== MENU PRINCIPAL ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Atualizar produto");
            System.out.println("4 - Excluir produto");
            System.out.println("5 - Buscar por nome");
            System.out.println("6 - Buscar por preço máximo");
            System.out.println("7 - Estatísticas");
            System.out.println("0 - Sair");
            System.out.print("\nEscolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    sistema.cadastrarProduto();
                    break;

                case 2:
                    sistema.listarProdutos();
                    break;

                case 3:
                    sistema.atualizarProduto();
                    break;

                case 4:
                    sistema.excluirProduto();
                    break;

                case 5:
                    System.out.print("Digite o nome do produto: ");
                    String nome = scanner.next();
                    sistema.buscarProduto(nome);
                    break;

                case 6:
                    System.out.print("Digite o preço máximo: R$");
                    double preco = scanner.nextDouble();
                    sistema.buscarProduto(preco);
                    break;

                case 7:
                    System.out.println("\n=== ESTATÍSTICAS ===");
                    System.out.println("Total de produtos: " + sistema.getTotalProdutos());
                    break;

                case 0:
                    System.out.println("\n Encerrando sistema...");
                    break;

                default:
                    System.out.println("\n Opção inválida! Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}