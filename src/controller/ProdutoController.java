package controller;

import java.util.ArrayList;
import java.util.Optional;

import model.Produto;
import repository.ProdutoRepository;

public class ProdutoController {

    private ArrayList<Produto> listaProdutos = new ArrayList<>();
    private int id = 1;

    
    public void cadastrar(Produto produto) {
    	produto.setId(id++);
        listaProdutos.add(produto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    
    public void listarTodos() {
        for (Produto p : listaProdutos) {
            p.visualizar();
        }
    }

    
    public void procurarPorId(int id) {
        Optional<Produto> produto = listaProdutos.stream()
            .filter(p -> p.getId() == id)
            .findFirst();

        if (produto.isPresent()) {
            produto.get().visualizar();
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    
    public void atualizar(int id) {
        // Implementação será feita via Menu
    }

   
    public void deletar(int id ) {
    	 Optional<Produto> produto = listaProdutos.stream()
    		        .filter(p -> p.getId() == id)
    		        .findFirst();

    		    if (produto.isPresent()) {
    		        listaProdutos.remove(produto.get());
    		        System.out.println("Produto removido com sucesso!");
    		    } else {
    		        System.out.println("Produto não encontrado.");
    		    }
    		}

    // Método auxiliar para adicionar produtos
    public void adicionarProduto(Produto produto) {
        produto.setId(id++);
        listaProdutos.add(produto);
        System.out.println("Produto cadastrado com sucesso!");
    }
}
