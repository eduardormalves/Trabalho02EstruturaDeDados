public class PilhaDinamica {

    No topo;

    public PilhaDinamica() {
        this.topo = new No(null);
        System.out.println("Pilha dinâmica criada");
    }

    public void adicionarPilha(String elemento) {

        if (estaVazia()) {
            topo.setConteudo(elemento);
        } else {
            No novo = new No(elemento);
            novo.setProx(topo);
            topo = novo;
        }

        System.out.println("elemento " + elemento + " empilhado");
    }

    public String removerPilha() {

        if (estaVazia()) {
            System.out.println("pilha vazia");
            return null;
        }

        String removido = topo.getConteudo();
        topo = topo.getProx();

        return removido;
    }

    public String topoPilha() {
        if (estaVazia()) {
            return null;
        }
        return topo.getConteudo();
    }

    private boolean estaVazia() {
        return topo.getConteudo() == null;
    }

    public void exibir() {

        if (estaVazia()) {
            System.out.println("pilha vazia");
            return;
        }

        No aux = topo;

        while (aux != null) {
            System.out.println(aux.getConteudo());
            aux = aux.getProx();
        }
    }
}