public class Main {
    public static void main(String[] args) {
        ApiClient apiClient = new ApiClient();
        ConversorMoedas conversor = new ConversorMoedas(apiClient);
        conversor.iniciar();

    }
}