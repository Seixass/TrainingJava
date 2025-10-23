public class App {
    public static void main(String[] args) {
        Carro c1 = new Carro(); // cria um novo carro
        c1.modelo = "Civic";
        c1.cor = "Prata";
        c1.ano = 2020;

        System.out.println("Modelo: " + c1.modelo);
        c1.buzinar(); // chama o método da classe
    }
}
