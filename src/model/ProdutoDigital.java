package model;

public class ProdutoDigital extends Produto {
    private int tamanhoArquivo;

    public ProdutoDigital(int id, String nome, double preco, int tamanhoArquivo) {
        super(id, nome, preco);
        this.tamanhoArquivo = tamanhoArquivo;
    }

    @Override
    public void visualizar() {
        System.out.println("Produto Digital:");
        System.out.println("ID: " + getId());
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: R$" + getPreco());
        System.out.println("Tamanho: " + tamanhoArquivo + "MB");
    }
}
