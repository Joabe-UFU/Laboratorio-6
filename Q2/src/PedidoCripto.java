public class PedidoCripto extends PedidoTemplate {

    public PedidoCripto(int quantidadeItens, double valorItem) {
        super(quantidadeItens, valorItem, "Criptomoeda");
    }

    @Override
    protected void processarPagamento(double valor) {
        System.out.printf("[Cripto] Pagamento processado via rede Blockchain no valor de R$ %.2f!%n",
                valor);
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("[Cripto] Depende da escolha do cliente!... Liberando entrega!");
    }
}