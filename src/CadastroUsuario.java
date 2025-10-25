import java.util.Locale;
import java.util.Scanner;

public class CadastroUsuario {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);


        System.out.println("Bem-vindo ao Sistema de Cadastro!");
        System.out.println("Por favor, insira os dados solicitados abaixo.");


        System.out.print("Digite seu Nome Completo: ");
        String nomeCompleto = scanner.nextLine();


        System.out.print("Digite seu CPF (ex: 123.456.789-00): ");
        String cpf = scanner.nextLine();


        System.out.print("Digite sua Idade: ");
        int idade = scanner.nextInt();


        System.out.print("Digite seu Peso (em kg, ex: 70.5): ");
        double peso = scanner.nextDouble();


        System.out.print("Digite sua Altura (em metros, ex: 1.75): ");
        double altura = scanner.nextDouble();


        scanner.nextLine();

        System.out.print("Digite seu Estado Civil: ");
        String estadoCivil = scanner.nextLine();

        System.out.println("\n--- Cadastro Concluído! ---");
        System.out.println("Obrigado! Confira os dados informados:");
        System.out.println("Nome: " + nomeCompleto);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Altura: " + altura + " m");
        System.out.println("Estado Civil: " + estadoCivil);
        System.out.println("---------------------------------");


        scanner.close();
    }
}