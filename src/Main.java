import classes.Carrinho;
import classes.Eletronico;
import classes.Livro;
import classes.Roupa;

void main() {
    Carrinho carrinho = new Carrinho();


    Eletronico e1 = new Eletronico("celular", 2000, "apple");
    Roupa r1 = new Roupa("camiseta", 50, "G");
    Livro l1 = new Livro("livro java", 100, "linus");

    carrinho.adicionarProduto(e1);
    carrinho.adicionarProduto(r1);
    carrinho.adicionarProduto(l1);

    carrinho.listarItens();

    System.out.println("desconto");
    carrinho.aplicarDescontoEmPromocionais(0.2);

    carrinho.listarItens();
    double total = carrinho.calcularTotal();
    System.out.println("valor total: " + total);
}
