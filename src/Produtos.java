// Livro.java
public class Produtos implements Produto {
    private String nome;
    private double preco;
    private String autor;

    @Override
    public String getNome() { return nome; }

    @Override
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public double getPreco() { return preco; }

    @Override
    public void setPreco(double preco) { this.preco = preco; }

    public String getAutor() { return autor; }

    public void setAutor(String autor) { this.autor = autor; }

    @Override
    public void exibirInfo() {
        System.out.println(" Livro: " + nome + " - " + autor + " - R$" + preco);
    }
}