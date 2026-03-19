import java.util.Scanner;

public class EntradaEsaidaDeDados {
    public static void main(String[] args) {
//        System.out.println("ola eu faco impressao e pulo linha");
//        System.out.print("eu faco a impressao na mesma linha");
//        System.out.printf("eu impresssao formatada");

        Scanner scanner = new Scanner(System.in);

        System.out.println("ola digite o deu nome:");
        String nome = scanner.nextLine();
        System.out.println("nome: " + nome);

        System.out.println("digite a sua idade : ");
        int idade = scanner.nextInt();
        System.out.println("idade: " + idade);

        System.out.println("digite se vc esta empregado sim(true) ou nao(false)");
        boolean empregado = scanner.nextBoolean();
        System.out.println("ola sou " + nome + "tenho " +idade + "estol empregado " + empregado);




    }
}
