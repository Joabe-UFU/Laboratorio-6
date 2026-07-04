public abstract class PedidoTemplate {
    protected int quantidadeItens;
    protected double valorItem;
    protected String formaPagamento;

    public PedidoTemplate(int quantidadeItens, double valorItem, String formaPagamento) {
        this.quantidadeItens = quantidadeItens;
        this.valorItem = valorItem;
        this.formaPagamento = formaPagamento;
    }

    public final double calcularTotal() {
        return this.quantidadeItens * this.valorItem;
    }

    public final void processarPedido() {
        double valorTotal = calcularTotal();
        System.out.printf("Iniciando processamento do pedido no Valor Bruto de R$ %.2f%n", valorTotal);

        processarPagamento(valorTotal);
        decidirEntrega();

        System.out.println("Pedido finalizado com sucesso!");
    }

    protected abstract void processarPagamento(double valor);
    protected abstract void decidirEntrega();
}