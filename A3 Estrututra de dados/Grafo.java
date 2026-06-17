import java.io.BufferedReader;
import java.io.FileReader;

public class Grafo {

    private String[] creches;
    private int[][] matriz;
    private ListaEncadeada[] listas;

    public Grafo(String[] creches) {

        this.creches = creches;

        int n = creches.length;

        matriz = new int[n][n];
        listas = new ListaEncadeada[n];

        for (int i = 0; i < n; i++) {
            listas[i] = new ListaEncadeada();
        }
    }

    private int buscarIndice(String nome) {

        for (int i = 0; i < creches.length; i++) {

            if (creches[i].equalsIgnoreCase(nome)) {
                return i;
            }
        }

        return -1;
    }

    public void inserirConexao(String origem,
                               String destino,
                               double distancia) {

        int i = buscarIndice(origem);
        int j = buscarIndice(destino);

        if (i == -1 || j == -1) {

            System.out.println("Creche nao encontrada.");
            return;
        }

        matriz[i][j] = 1;
        matriz[j][i] = 1;

        listas[i].inserir(destino, distancia);
        listas[j].inserir(origem, distancia);
    }

    public void lerArquivo(String arquivo) {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(arquivo));

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                inserirConexao(
                        dados[0],
                        dados[1],
                        Double.parseDouble(dados[2]));
            }

            br.close();

        } catch (Exception e) {

            System.out.println("Erro ao ler arquivo.");
            e.printStackTrace();
        }
    }

    public void numeroConexoes() {

        System.out.println("\n=== NUMERO DE CONEXOES ===");

        for (int i = 0; i < creches.length; i++) {

            int contador = 0;

            for (int j = 0; j < creches.length; j++) {

                if (matriz[i][j] == 1) {
                    contador++;
                }
            }

            System.out.println(
                    creches[i] + " -> " + contador);
        }
    }

    public void listarConexoes(String creche) {

        int i = buscarIndice(creche);

        if (i == -1) {

            System.out.println("Creche nao encontrada.");
            return;
        }

        System.out.println(
                "\nConexoes de " + creche + ":");

        No aux = listas[i].inicio;

        while (aux != null) {

            System.out.println(
                    aux.destino +
                    " - " +
                    aux.distancia +
                    " km");

            aux = aux.prox;
        }
    }

    public void distanciaEntre(String origem,
                               String destino) {

        int i = buscarIndice(origem);

        if (i == -1) {

            System.out.println("Creche nao encontrada.");
            return;
        }

        No aux = listas[i].inicio;

        while (aux != null) {

            if (aux.destino.equalsIgnoreCase(destino)) {

                System.out.println(
                        "Distancia: "
                        + aux.distancia
                        + " km");

                return;
            }

            aux = aux.prox;
        }

        System.out.println(
                "Nao existe conexao direta.");
    }

    public void mostrarMatriz() {

        System.out.println(
                "\n=== MATRIZ DE ADJACENCIA ===");

        for (int i = 0; i < matriz.length; i++) {

            for (int j = 0; j < matriz.length; j++) {

                System.out.print(
                        matriz[i][j] + " ");
            }

            System.out.println();
        }
    }
}