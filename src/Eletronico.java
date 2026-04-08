// Eletronico.java
public class Eletronico implements Produto {
    private String nome;
    private double preco;
    private int garantiaMeses;

    @Override
    public String getNome() { return nome; }

    @Override
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public double getPreco() { return preco; }

    @Override
    public void setPreco(double preco) { this.preco = preco; }

    public int getGarantiaMeses() { return garantiaMeses; }

    public void setGarantiaMeses(int garantiaMeses) { this.garantiaMeses = garantiaMeses; }

    @Override
    public void exibirInfo() {
        System.out.println(" Eletrônico: " + nome + " - R$" + preco + " (Garantia: " + garantiaMeses + " meses)");
    }
}