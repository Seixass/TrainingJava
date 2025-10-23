import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = sc.nextLine();


       System.out.println("Digite sua primeira nota:");
      double nota = sc.nextDouble();

      System.out.println("Digite sua segunda nota:");
      double nota2 = sc.nextDouble();

      System.out.println("Digite sua terceira nota:");
      double nota3 = sc.nextDouble();

      double soma = nota + nota2 + nota3;
      double mediaNota = soma / 3;

        if(mediaNota >= 5 & mediaNota < 7){
            System.out.println("Atenção, " + nome +"! Você ficou de recuperação com média " + mediaNota);
        } else if(mediaNota >= 7){
            System.out.println("Parabéns, "+ nome + "! Você foi aprovado com média " + mediaNota);
        }else {
            System.out.println("Infelizmente," + nome + "você foi reprovado com média "+ mediaNota);
        } 

        sc.close();

    }
}