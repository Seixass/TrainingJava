public class ContaBancaria {
    private double saldo; // atributo protegido

    public void depositar(double valor) {
        saldo += valor;
    }

    public double getSaldo() {
        return saldo;
    }
}