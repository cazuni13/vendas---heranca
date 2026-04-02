package classes;

import interfaces.Promocional;

public class Roupa extends Produto implements Promocional {
    private String tamanho;

    public Roupa(String nome, double preco, String tamanho){
        super(nome, preco);
        this.tamanho = tamanho;
    }

    @Override
    public boolean aplicarDesconto(double porcentagem){
        if(porcentagem > 0.3){
            System.out.println("Desconto não aplicado. max 30%");
            return false;
        }
        double novoPreco = getPreco() * (1 - porcentagem);
        setPreco(novoPreco);
        System.out.println("Sucesso! ");
        return true;
    }

    @Override
    public double calcularFrete(){
        return 10.0;
    }

    @Override
    public void exibirInfo(){
        System.out.println("nome: " + getNome() + "| tamanho: " + getTamanho() + "| Preço: " + getPreco());
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }
}
