// GerenciamentoProdutos.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Gerenciador {
    private List<Produto> produtos = new ArrayList<>();  // ← Polimorfismo
    private Scanner scanner = new Scanner(System.in);

    public void cadastrarProduto() {
        System.out.println("\n=== CADASTRO DE PRODUTO ===");
        System.out.println("1 - Eletrônico");
        System.out.println("2 - Alimento");
        System.out.println("3 - Livro");
        System.out.print("Opção: ");

        int opcao = scanner.nextInt();
        Produto produto = criarProduto(opcao);

        if (produto != null) {
            System.out.print("Nome: ");
            produto.setNome(scanner.next());
            System.out.print("Preço: ");
            produto.setPreco(scanner.nextDouble());

            // Dados específicos por tipo de produto
            if (produto instanceof Eletronico) {
                System.out.print("Garantia (meses): ");
                ((Eletronico) produto).setGarantiaMeses(scanner.nextInt());
            } else if (produto instanceof Alimento) {
                System.out.print("Data de validade: ");
                ((Alimento) produto).setDataValidade(scanner.next());
            } else if (produto instanceof Produtos) {
                System.out.print("Autor: ");
                ((Produtos) produto).setAutor(scanner.next());
            }

            produtos.add(produto);
            System.out.println(" Produto cadastrado com sucesso!");
            produto.exibirInfo();
        } else {
            System.out.println(" Opção inválida!");
        }
    }

    private Produto criarProduto(int tipo) {
        switch (tipo) {
            case 1: return new Eletronico();
            case 2: return new Alimento();
            case 3: return new Produtos();
            default: return null;
        }
    }

    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("\n Nenhum produto cadastrado!");
            return;
        }

        System.out.println("\n=== LISTA DE PRODUTOS ===");
        for (int i = 0; i < produtos.size(); i++) {
            System.out.print(i + " - ");
            produtos.get(i).exibirInfo();  // ← Chamada polimórfica
        }
    }

    public void atualizarProduto() {
        if (produtos.isEmpty()) {
            System.out.println("\n Nenhum produto para atualizar!");
            return;
        }

        listarProdutos();
        System.out.print("\nNúmero do produto que deseja atualizar: ");
        int indice = scanner.nextInt();

        if (indice >= 0 && indice < produtos.size()) {
            Produto p = produtos.get(indice);
            System.out.println("\nProduto selecionado: ");
            p.exibirInfo();

            System.out.print("Novo nome (atual: " + p.getNome() + "): ");
            p.setNome(scanner.next());

            System.out.print("Novo preço (atual: R$" + p.getPreco() + "): ");
            p.setPreco(scanner.nextDouble());

            // Atualizar dados específicos
            if (p instanceof Eletronico) {
                System.out.print("Nova garantia (atual: " + ((Eletronico) p).getGarantiaMeses() + " meses): ");
                ((Eletronico) p).setGarantiaMeses(scanner.nextInt());
            } else if (p instanceof Alimento) {
                System.out.print("Nova validade (atual: " + ((Alimento) p).getDataValidade() + "): ");
                ((Alimento) p).setDataValidade(scanner.next());
            } else if (p instanceof Produtos) {
                System.out.print("Novo autor (atual: " + ((Produtos) p).getAutor() + "): ");
                ((Produtos) p).setAutor(scanner.next());
            }

            System.out.println(" Produto atualizado com sucesso!");
        } else {
            System.out.println(" Índice inválido!");
        }
    }

    public void excluirProduto() {
        if (produtos.isEmpty()) {
            System.out.println("\n Nenhum produto para excluir!");
            return;
        }

        listarProdutos();
        System.out.print("\nNúmero do produto que deseja excluir: ");
        int indice = scanner.nextInt();

        if (indice >= 0 && indice < produtos.size()) {
            Produto removido = produtos.remove(indice);
            System.out.print(" Produto removido: ");
            removido.exibirInfo();
        } else {
            System.out.println(" Índice inválido!");
        }
    }

    // Método adicional - Sobrecarga (polimorfismo)
    public void buscarProduto(String nome) {
        boolean encontrado = false;
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                p.exibirInfo();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println(" Produto não encontrado!");
        }
    }

    // Sobrecarga do método buscar
    public void buscarProduto(double precoMaximo) {
        boolean encontrado = false;
        for (Produto p : produtos) {
            if (p.getPreco() <= precoMaximo) {
                p.exibirInfo();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println(" Nenhum produto até R$" + precoMaximo);
        }
    }

    public int getTotalProdutos() {
        return produtos.size();
    }
}