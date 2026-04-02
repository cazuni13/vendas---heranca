package classes;

// CLasse abstrata nao pode ser instanciada, ou seja, nao posso ter objetos desta classe.
//nao posso dar new classes.Produto()
//ela existe oara servir de base para meus filhos
//toda subclasse que herdar os atributos da classe abstrara sera tambem do tipo classe pai.
public abstract class Produto {
    private String nome;
    private double preco;

    //sobrecarga de metodos
    public Produto(String nome){
        this.nome = nome;
        this.preco = 0.0;
    }

    public Produto(String nome, double preco){
        this.nome = nome;
        //this.preco = preco;
        setPreco(preco);
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if(preco >= 0){
            this.preco = preco;
        }else{
            System.out.println("Preço inválido!");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void exibirInfo(){
        System.out.println("classes.Produto: " + getNome() +
                "| Preço: R$ " + getPreco());
    }

    // metodo abstrato: funciona como uma classe abstrata
    // cada subclasse deve fazer a sua propria implementação

    public abstract double calcularFrete();

}
