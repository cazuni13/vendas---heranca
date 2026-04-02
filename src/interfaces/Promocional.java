package interfaces;

//boas praticas:
//todo nome da interface deve indicar o que quem a usa será capaz de implementar

// Porque usar interface?
//ás vezes voce tem diferentes classes que devem oferecer desconto mas cada uma o fara de forma diferente e elas nao
// pertecem a mesma hierarquia

//separação de respondsabilidades de contrato de uso
//A interface promocional deixa explicito: tudo o q for promocional tem que implementar o calculo de aplicação de desconto
// isso é um contrato claro e independente de herança

//java nao permite herança multipla. porem permite multiplas interfaces
public interface Promocional {
    //Aqui dentro tem todos os metodos que voce quer que sejam implementados pelas classes que referenciarem essa interface
    // - nao se define um modificador de acesso em interface
    boolean aplicarDesconto(double porcentagem);
}
