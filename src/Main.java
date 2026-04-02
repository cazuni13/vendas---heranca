import classes.Carrinho;
import classes.Eletronico;
import classes.Livro;
import classes.Roupa;
import java.util.Scanner;

void main() {
    Scanner sc = new Scanner(System.in);
    Carrinho carrinho = new Carrinho();
    int opcao = -1;

    while (opcao != 0) {
        System.out.println("0 - Sair");
        System.out.println("1 - Add");
        System.out.println("2 - Remove");
        System.out.println("3 - Listar");
        System.out.println("4 - Desconto");
        System.out.println("5 - Total");

        opcao = sc.nextInt();
        sc.nextLine();

        switch(opcao){
            case 1:
                System.out.print("Tipo (1-Eletrônico, 2-Roupa, 3-Livro): ");
                int tipo = sc.nextInt();
                sc.nextLine();

                System.out.print("Nome do produto: ");
                String nome = sc.nextLine();

                System.out.print("Preço: ");
                double preco = sc.nextDouble();
                sc.nextLine();

                if (tipo == 1) {
                    System.out.print("Marca do Eletrônico: ");
                    String marca = sc.nextLine();
                    carrinho.adicionarProduto(new Eletronico(nome, preco, marca));
                } else if (tipo == 2) {
                    System.out.print("Tamanho da Roupa: ");
                    String tamanho = sc.nextLine();
                    carrinho.adicionarProduto(new Roupa(nome, preco, tamanho));
                } else if (tipo == 3) {
                    System.out.print("Autor do Livro: ");
                    String autor = sc.nextLine();
                    carrinho.adicionarProduto(new Livro(nome, preco, autor));
                } else {
                    System.out.println("Tipo inválido!");
                }
                break;

            case 2:
                System.out.print("Nome do produto para tentar remover: ");
                String nomeRemover = sc.nextLine();
                // Cria um objeto temporário para passar ao método (Lembrete: requer método equals() na classe Produto para funcionar)
                carrinho.removerProduto(new Livro(nomeRemover, 0, ""));
                break;

            case 3:
                carrinho.listarItens();
                break;

            case 4:
                System.out.print("Digite o desconto (Ex: 0,2 para 20%): ");
                carrinho.aplicarDescontoEmPromocionais(sc.nextDouble());
                break;

            case 5:
                System.out.println("Total do Carrinho: R$ " + carrinho.calcularTotal());
                break;

            case 0:
                System.out.println("Encerrando o programa...");
                break;
        }

    }
}

