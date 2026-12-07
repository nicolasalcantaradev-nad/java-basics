package model;

public class Produto {
    private int id;
    private double precoProduto;
    private String nomeProduto;
    private int qtd;

    public Produto() {

    }

    public Produto(double precoProduto, String nomeProduto, int qtd) {
        this.precoProduto = precoProduto;
        this.nomeProduto = nomeProduto;
        this.qtd = qtd;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQtd() {
        return qtd;
    }

    public void setQtd(int qtd) {
        if (qtd <= 0) {
            System.out.println("Produto com quantidade invalida");
            return;
        }
        this.qtd = qtd;
    }

    public double getPrecoProduto() {
        return precoProduto;
    }

    public void setprecoProduto(double precoProduto) {
        if (precoProduto <= 0) {
            System.out.println("Produto com preço inválido");
        }
        this.precoProduto = precoProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        if (nomeProduto == null || nomeProduto.trim().isEmpty()) {
            System.out.println("Nome não pode ser vazio.");
            return;
        }
        this.nomeProduto = nomeProduto.trim();
    }
}
