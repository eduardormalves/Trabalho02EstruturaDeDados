public class MainPilhaSimples {
    public static void main(String[] args) {

        PilhaSimples pilha = new PilhaSimples(5);

        pilha.adicionar("Frango");
        pilha.adicionar("Carne");
        pilha.adicionar("Peixe");

        pilha.exibir();

        System.out.println("Removido: " + pilha.remover());

        pilha.exibir();

        System.out.println("Topo: " + pilha.topoPilha());

        System.out.println("Cheia: " + pilha.estaCheia());
    }
}