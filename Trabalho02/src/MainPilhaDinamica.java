public class MainPilhaDinamica {
    public static void main(String[] args) {

        PilhaDinamica pilha = new PilhaDinamica();

        pilha.adicionarPilha("Frango");
        pilha.adicionarPilha("Carne");
        pilha.adicionarPilha("Peixe");

        pilha.exibir();

        System.out.println("Removido: " + pilha.removerPilha());

        pilha.exibir();

        System.out.println("Topo: " + pilha.topoPilha());

    }
}