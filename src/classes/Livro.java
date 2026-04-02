package classes;

public class Livro extends Produto {
    private String autor;

    public Livro(String nome, double preco, String autor){
        super(nome, preco);
        this.autor = autor;
    }

    @Override
    public double calcularFrete(){
        return 5 + (0.05 * getPreco());
    }

    @Override
    public void exibirInfo(){
        System.out.println("livro: " + getNome() + "| Autor: " + getAutor() + "| Preço: " + getPreco());
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
