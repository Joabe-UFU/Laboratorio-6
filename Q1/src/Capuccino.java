public class Capuccino extends BebidaTemplate {
    @Override
    protected void prepararBebida() {
        System.out.println("Extraindo o café expresso e combinando com leite vaporizado.");
    }

    @Override
    protected void adicionarCondimentos() {
        System.out.println("Acrescentando uma pitada de canela em pó por cima.");
    }
}