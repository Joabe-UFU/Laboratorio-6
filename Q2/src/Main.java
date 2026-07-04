/*
Template: é um padrão que usa herança. Ele define um roteiro fixo de como um processo deve acontecer
em uma classe base, mas deixa algumas partes abertas para que as subclasses possam personalizar. Ou seja,
a estrutura geral não muda, só alguns passos.
Decorator: é um padrão que usa composição. Ele permite adicionar novas funcionalidades a um objeto sem
precisar mexer na classe original. Isso é feito embrulhando o objeto com outro que adiciona o
comportamento extra de forma flexível.
*/
public class Main {
    public static void main(String[] args) {
        System.out.println("Compra Online\n");
        PedidoTemplate compraInternet = new PedidoOnline(4, 120.00, "Cartão de Crédito");
        compraInternet.processarPedido();

        System.out.println("\nCompra Presencial na loja\n");
        PedidoTemplate compraBalcao = new PedidoNaLoja(2, 68.40, "Pix");
        compraBalcao.processarPedido();

        System.out.println("\nCompra via Cripto\n");
        PedidoTemplate compraBitcoin = new PedidoCripto(8, 420.00);
        compraBitcoin.processarPedido();
    }
}