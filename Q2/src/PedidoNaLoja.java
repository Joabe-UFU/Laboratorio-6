public class PedidoNaLoja extends PedidoTemplate {

    public PedidoNaLoja(int quantidadeItens, double valorItem, String formaPagamento) {
        super(quantidadeItens, valorItem, formaPagamento);
    }

    @Override
    protected void processarPagamento(double valor) {
        System.out.printf("[Na Loja] Processando transação diretamente no balcão via %s no valor de R$ %.2f%n",
                formaPagamento, valor);
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("[Na Loja] Não há entrega.");
    }
}