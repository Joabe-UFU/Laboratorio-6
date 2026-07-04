public class Main {
    public static void main(String[] args) {
        System.out.println("Preparando café\n");
        BebidaTemplate meuCafe = new Cafe();
        meuCafe.prepararReceita();

        System.out.println("\nPreparando Capuccino\n");
        BebidaTemplate meuCapuccino = new Capuccino();
        meuCapuccino.prepararReceita();

        System.out.println("\nPreparando chá\n");
        BebidaTemplate meuCha = new Cha();
        meuCha.prepararReceita();
    }
}
