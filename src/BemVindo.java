import java.util.Scanner;

public class BemVindo {

    public static void main(String[] args) {

        System.out.println("Bem Vindo!");

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Digite seu CPF: ");
        int cpf = sc.nextInt();
        System.out.println("Digite sua idade: ");
        int idade = sc.nextInt();
        System.out.println("Digite seu peso: ");
        float peso = sc.nextFloat();
        System.out.println("Digite sua altura: ");
        float altura = sc.nextFloat();
        sc.nextLine();
        System.out.println("Digite seu estado civíl: ");
        String estadocivil = sc.nextLine();


        System.out.println("Você se chama " + nome + ", seu CPF é " + cpf + ", tem " + idade + "anos de idade, " + "pesa " + peso + "Kg" + ", tem " + altura + "m" + " e está " + estadocivil + ".");

        sc.close();

    }
}
