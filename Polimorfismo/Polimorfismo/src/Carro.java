// Arquivo: Carro.java
public class Carro extends Veiculo {
    private int portas;

    public Carro(String marca, String modelo, int portas) {
        super(marca, modelo);
        this.portas = portas;
    }

    @Override
    public void acelerar() {
        System.out.println("O carro está acelerando suavemente! 🚗💨");
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Portas: " + portas);
    }
}
