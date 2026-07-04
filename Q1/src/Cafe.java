public class Cafe extends BebidaTemplate {
    @Override
    protected void prepararBebida() {
        System.out.println("Coando o café no filtro.");
    }

    @Override
    protected void adicionarCondimentos() {
        System.out.println("Adicionando açúcar.");
    }
}