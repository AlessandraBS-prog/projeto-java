package model;

public class ProdutoFisico extends Produto {
    private double peso;

    public ProdutoFisico(int id, String nome, double preco, double peso) {
        super(id, nome, preco);
        this.peso = peso;
    }

    @Override
    public void visualizar() {
        System.out.println("Produto Físico:");
        System.out.println("ID: " + getId());
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: R$" + getPreco());
        System.out.println("Peso: " + peso + "kg");
    }
}
