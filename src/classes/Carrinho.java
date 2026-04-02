package classes;

import interfaces.Promocional;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private List<Produto> itens;

    public Carrinho(){
        itens = new ArrayList<>();
    }

    public void adicionarProduto(Produto p){
        itens.add(p);
        System.out.println("Produto adicionado!");
    }

    public double calcularTotal(){
        double total = 0.0;
        for(Produto p : itens){
            total += p.getPreco() + p.calcularFrete();
        }
        return total;
    }

    public void listarItens(){
        System.out.println("itens do carrinho");
        for(Produto p : itens){
            p.exibirInfo();
        }
    }

    public void aplicarDescontoEmPromocionais(double porcentagem){
        for(Produto p : itens){
            if(p instanceof Promocional){
                //precisamos isolar o atributo de promo da interface promocional contido no produto .
                // pois eu nao posso chamar o metodo aplicardesconto na classe
                // o que deve ser executado é a interface com a implementaçao da classe
                //portanto convertemos o produto em interface com o cast e chamamos o metodo da interface
                //(que ja vai pegar a implementaçao do produto
                Promocional promo = (Promocional) p;
                promo.aplicarDesconto(porcentagem);
            }
        }
    }
    public void removerProdutoPorNome(String nome){
        Produto produtoParaRemover = null;
        // Percorre a lista procurando um produto com o mesmo nome
        for(Produto p : itens){
            if(p.getNome().equalsIgnoreCase(nome)){
                produtoParaRemover = p;
                break; // Achou o produto, para a busca
            }
        }

        // Se encontrou, remove da lista
        if(produtoParaRemover != null){
            itens.remove(produtoParaRemover);
            System.out.println("Produto removido com sucesso!");
        } else {
            System.out.println("Produto não encontrado no carrinho.");
        }
    }
}
