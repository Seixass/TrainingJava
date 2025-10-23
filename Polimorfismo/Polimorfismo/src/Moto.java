// Arquivo: Moto.java
public class Moto extends Veiculo {
    private boolean temPartidaEletrica;

    public Moto(String marca, String modelo, boolean temPartidaEletrica) {
        super(marca, modelo);
        this.temPartidaEletrica = temPartidaEletrica;
    }

    @Override
    public void acelerar() {
        System.out.println("A moto está acelerando rapidamente! 🏍️💨");
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Partida elétrica: " + (temPartidaEletrica ? "Sim" : "Não"));
    }
}
