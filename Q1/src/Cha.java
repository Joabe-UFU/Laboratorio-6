public class Cha extends BebidaTemplate {
    @Override
    protected void prepararBebida() {
        System.out.println("Infundindo as folhas de chá em água quente.");
    }

    @Override
    protected void adicionarCondimentos() {
        System.out.println("Adicionando uma rodela de limão.");
    }
}