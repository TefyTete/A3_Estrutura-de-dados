public class ListaEncadeada {

    No inicio;

    public ListaEncadeada() {
        inicio = null;
    }

    public void inserir(String destino, double distancia) {

        No novo = new No(destino, distancia);

        if (inicio == null || distancia < inicio.distancia) {
            novo.prox = inicio;
            inicio = novo;
            return;
        }

        No atual = inicio;

        while (atual.prox != null &&
               atual.prox.distancia < distancia) {
            atual = atual.prox;
        }

        novo.prox = atual.prox;
        atual.prox = novo;
    }
}