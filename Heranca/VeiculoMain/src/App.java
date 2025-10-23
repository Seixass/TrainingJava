// Arquivo: App.java
public class App {
    public static void main(String[] args) {

        // Criando objetos de diferentes tipos
        Veiculo v1 = new Carro("Honda", "Civic", 4);
        Veiculo v2 = new Moto("Yamaha", "MT-07", true);

        // Chamando métodos de forma polimórfica
        System.out.println("=== DADOS DO VEÍCULO 1 ===");
        v1.exibirDados();
        v1.acelerar(); // comportamento do Carro

        System.out.println("\n=== DADOS DO VEÍCULO 2 ===");
        v2.exibirDados();
        v2.acelerar(); // comportamento da Moto
    }
}
