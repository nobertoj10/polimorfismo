// Alimento.java
public class Alimento implements Produto {
    private String nome;
    private double preco;
    private String dataValidade;

    @Override
    public String getNome() { return nome; }

    @Override
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public double getPreco() { return preco; }

    @Override
    public void setPreco(double preco) { this.preco = preco; }

    public String getDataValidade() { return dataValidade; }

    public void setDataValidade(String dataValidade) { this.dataValidade = dataValidade; }

    @Override
    public void exibirInfo() {
        System.out.println(" Alimento: " + nome + " - R$" + preco + " (Validade: " + dataValidade + ")");
    }
}