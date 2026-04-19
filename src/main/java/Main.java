import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("seja bem vindo ao sistema " + nome + "!!");

        scanner.close();
    }
}
