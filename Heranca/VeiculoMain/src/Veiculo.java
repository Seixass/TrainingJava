// Arquivo: Veiculo.java
public class Veiculo {
    protected String marca;
    protected String modelo;

    // Construtor
    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    // Método que será sobrescrito pelas subclasses
    public void acelerar() {
        System.out.println("O veículo está acelerando...");
    }

    // Método comum a todas as subclasses
    public void exibirDados() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
    }
}
