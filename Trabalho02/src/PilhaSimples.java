public class PilhaSimples {

    String[] pilha;
    int topo;

    public PilhaSimples(int tamanho) {
        pilha = new String[tamanho];
        topo = -1;
        System.out.println("pilha simples criada");
    }

    public void adicionar(String elemento) {
        if (topo < pilha.length - 1) {
            topo++;
            pilha[topo] = elemento;
            System.out.println("elemento " + elemento + " empilhado");
        } else {
            System.out.println("pilha cheia");
        }
    }

    public String remover() {
        if (topo >= 0) {
            String removido = pilha[topo];
            pilha[topo] = null;
            topo--;
            return removido;
        } else {
            System.out.println("pilha vazia");
            return null;
        }
    }

    public String topoPilha() {
        if (topo >= 0) {
            return pilha[topo];
        }
        return null;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == pilha.length - 1;
    }

    public void exibir() {
        if (estaVazia()) {
            System.out.println("pilha vazia");
            return;
        }

        for (int i = topo; i >= 0; i--) {
            System.out.println(pilha[i]);
        }
    }
}