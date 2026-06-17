import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String[] creches = {

                "JoanaTimoteo",
                "AmaroCavalcante",
                "AnaReinaldo",
                "JoaoGama",
                "FranciscoPauloDeOliveira",
                "PedroFernandes",
                "HerculanoDeMelo",
                "PorfirioGabrielDosAnjos",
                "HiginoRoberto",
                "AntonioMartins",
                "JoseVicente"
        };

        Grafo grafo = new Grafo(creches);

        grafo.lerArquivo("grafo.txt");

        Scanner sc = new Scanner(System.in);

        int op;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Matriz de adjacencia");
            System.out.println("2 - Numero de conexoes");
            System.out.println("3 - Listar conexoes");
            System.out.println("4 - Distancia entre creches");
            System.out.println("5 - Inserir nova conexao");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:

                    grafo.mostrarMatriz();
                    break;

                case 2:

                    grafo.numeroConexoes();
                    break;

                case 3:

                    System.out.print("Creche: ");
                    String creche = sc.nextLine();

                    grafo.listarConexoes(creche);
                    break;

                case 4:

                    System.out.print("Origem: ");
                    String origemBusca = sc.nextLine();

                    System.out.print("Destino: ");
                    String destinoBusca = sc.nextLine();

                    grafo.distanciaEntre(
                            origemBusca,
                            destinoBusca);

                    break;

                case 5:

                    System.out.print("Origem: ");
                    String origem = sc.nextLine();

                    System.out.print("Destino: ");
                    String destino = sc.nextLine();

                    System.out.print("Distancia: ");

                    double distancia =
                            Double.parseDouble(
                                    sc.nextLine()
                                            .replace(",", "."));

                    grafo.inserirConexao(
                            origem,
                            destino,
                            distancia);

                    System.out.println(
                            "Conexao inserida com sucesso!");

                    break;

                case 0:

                    System.out.println("Saindo...");
                    break;

                default:

                    System.out.println(
                            "Opcao invalida!");
            }

        } while (op != 0);

        sc.close();
    }
}