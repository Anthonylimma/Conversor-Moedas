import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.Scanner;

public class ConversorMoedas {

    private final ApiClient apiClient;
    private final Scanner scanner;

    public ConversorMoedas(ApiClient apiClient) {
        this.apiClient = apiClient;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        try {
            exibirMenu();
        } catch (IOException | InterruptedException e) {
            System.out.println("Erro no conversor de moedas: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private void exibirMenu() throws IOException, InterruptedException {
        int opcao;


        do {

            System.out.println("******************************");
            System.out.println("Seja bem-vindo/a ao Conversor de Moeda =]");
            System.out.println();

            System.out.println("1) Dólar => Peso argentino");
            System.out.println("2) Peso argentino => Dólar");
            System.out.println("3) Dólar => Real brasileiro");
            System.out.println("4) Real brasileiro => Dólar");
            System.out.println("5) Dólar => Peso colombiano");
            System.out.println("6) Peso colombiano => Dólar");
            System.out.println("7) Sair");
            System.out.println();
            System.out.print("Escolha uma opção válida: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            System.out.println("********************************");

            switch (opcao) {
                case 1:
                    converterMoeda("USD", "ARS", "Dólar", "Peso argentino");
                    break;
                case 2:
                    converterMoeda("ARS", "USD", "Peso argentino", "Dólar");
                    break;
                case 3:
                    converterMoeda("USD", "BRL", "Dólar", "Real brasileiro");
                    break;
                case 4:
                    converterMoeda("BRL", "USD", "Real brasileiro", "Dólar");
                    break;
                case 5:
                    converterMoeda("USD", "COP", "Dólar", "Peso colombiano");
                    break;
                case 6:
                    converterMoeda("COP", "USD", "Peso colombiano", "Dólar");
                    break;
                case 7:
                    System.out.println("Saindo do conversor de moedas. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Por favor, escolha uma opção de 1 a 7.");
            }

            if (opcao != 7) {
                System.out.println("\nPressione Enter para continuar...");
                scanner.nextLine();
            }

        } while (opcao != 7);
    }

    private void converterMoeda(String deMoeda, String paraMoeda, String deNome, String paraNome)
            throws IOException, InterruptedException {
        JsonObject taxasCambio = apiClient.getTaxasCambio();

        System.out.print("Digite o valor em " + deNome + " que deseja converter para " + paraNome + ": ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        double taxaDe = taxasCambio.get(deMoeda).getAsDouble();
        double taxaPara = taxasCambio.get(paraMoeda).getAsDouble();

        double valorConvertido;

        if (deMoeda.equals("USD")) {
            valorConvertido = valor * taxaPara;
        } else if (paraMoeda.equals("USD")) {
            valorConvertido = valor / taxaDe;
        } else {
            valorConvertido = (valor / taxaDe) * taxaPara;
        }

        System.out.printf("%.2f %s = %.2f %s%n", valor, deNome, valorConvertido, paraNome);
    }
}