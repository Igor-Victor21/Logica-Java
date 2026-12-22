import java.util.Scanner;

public class LoginUsers extends DataBase {
    public static void loginUsers(){

        // Instanciando a classes
        Scanner read = new Scanner(System.in);

        System.out.println("Informe seu CPF: ");
        System.out.printf("$ ");
        String cpf = read.nextLine();
        System.out.println("Informe sua senha: ");
        System.out.printf("$ ");
        String senha = read.nextLine();
    }
}
