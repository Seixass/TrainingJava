// Arquivo: App.java
public class App {
    public static void main(String[] args) {

        // Todos os objetos são do tipo "Veiculo"
        Veiculo[] frota = new Veiculo[3];

        frota[0] = new Carro("Honda", "Civic", 4);
        frota[1] = new Moto("Yamaha", "MT-07", true);
        frota[2] = new Caminhao("Volvo", "FH", 18.5);

        // Percorre todos e executa os métodos polimórficos
        for (Veiculo v : frota) {
            System.out.println("\n=========================");
            v.exibirDados();   // chama o método correto de cada tipo
            v.acelerar();      // polimorfismo em ação aqui
        }
    }
}
