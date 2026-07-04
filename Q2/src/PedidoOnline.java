public class PedidoOnline extends PedidoTemplate {

    public PedidoOnline(int quantidadeItens, double valorItem, String formaPagamento) {
        super(quantidadeItens, valorItem, formaPagamento);
    }

    @Override
    protected void processarPagamento(double valor) {
        System.out.printf("[Online] Pagamento efetuado via %s no valor de R$ %.2f%n",
                formaPagamento, valor);
    }

    @Override
    protected void decidirEntrega() {
        double taxaFrete = 25.00;
        System.out.printf("[Online] Pedido com entrega.%nGerando código de rastreio ... Frete fixo: R$ %.2f%n",
                taxaFrete);
    }
}
