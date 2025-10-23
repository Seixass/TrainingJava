// Arquivo: Carro.java
public class Carro extends Veiculo {
    private int portas;

    public Carro(String marca, String modelo, int portas) {
        super(marca, modelo); // chama o construtor da superclasse
        this.portas = portas;
    }

    @Override // polimorfismo: sobrescreve o método da superclasse
    public void acelerar() {
        System.out.println("O carro está acelerando suavemente!");
    }

    @Override
    public void exibirDados() {
        super.exibirDados(); // aproveita o método da classe mãe
        System.out.println("Portas: " + portas);
    }
}
