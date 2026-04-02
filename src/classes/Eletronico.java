package classes;
import interfaces.Promocional;

public class Eletronico extends Produto implements Promocional {
    private String marca;

    public Eletronico(String nome, String marca){
        super(nome);
        this.marca = marca;
    }
    public Eletronico(String nome, double preco, String marca){
        super(nome, preco);
        this.marca = marca;
    }

    @Override
    public double calcularFrete(){
        return 20 + (0.05 * getPreco());
    }

    @Override
    public void exibirInfo() {
        System.out.println("classes.Eletronico: " + getNome() +
                "| Marca:" + getMarca() +
                "| Preço:" + getPreco());;
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public boolean aplicarDesconto(double porcentagem){
        //vou supor que eletronicos tenham desconto maximo de 10%
        if(porcentagem > 0.1){
            System.out.println("Desconto não aplicado. max 10%");
            return false;
        }
        double novoPreco = getPreco() * (1 - porcentagem);
        System.out.println("Sucesso, novo valor: " + getPreco());
        return true;
    }

}
