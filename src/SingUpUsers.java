import java.util.Scanner;

public class SingUpUsers {
    public static void singUpUsers(){

        // Instanciando classes
        Scanner read = new Scanner(System.in);
        DataBase dataBase = new DataBase();

        // Declarando variáveis
        String nome;
        int idade;
        String dataNascimento;
        String cpf;
        String senha;
        double dinheiro = 0;

        // Declarando variável de opção numérica
        int inputNum = 0;

        // Listando as opções para o usuário
        System.out.println("Deseja realizar um cadastro?");
        System.out.println("[1] Sim");
        System.out.println("[2] Não, eu quero voltar");
        System.out.print("$ ");
        inputNum = read.nextInt();
        read.nextLine();

        // Condicional para cadastro ou voltar para o ínicio
        if (inputNum == 1){

            // Limpando o buffer do Scanner
            read.nextLine();

            System.out.println("Cadastro de novo usuário no sistema bancário IV-Bank");

            System.out.println("Informe seu nome completo");
            System.out.print("$ ");
            nome = read.nextLine();

            System.out.println("Informe sua idade");
            System.out.print("$ ");
            idade = read.nextInt();

            // Limpando o buffer do Scanner
            read.nextLine();

            System.out.println("Informe sua data de nascimento");
            System.out.print("$ ");
            dataNascimento = read.nextLine();

            System.out.println("Informe seu CPF");
            System.out.print("$ ");
            cpf = read.nextLine();

            System.out.println("Informe sua senha");
            System.out.print("$ ");
            senha = read.nextLine();

            dinheiro = 0;

            // Setando os valores dentro do banco de dados
            dataBase.setNome(nome);
            dataBase.setIdade(idade);
            dataBase.setDataNascimento(dataNascimento);
            dataBase.setCpf(cpf);
            dataBase.setSenha(senha);
            dataBase.setDinheiro(dinheiro);

            dataBase.createUsers();

        } else if (inputNum == 2) {

            // Pulando linhas para não confundir os textos
            System.out.println("\n\n\n\n\n");

            // Chamando a função main para retornar ao ínicio
            String[] argsVazia = new String[0];
            Main.main(argsVazia);

        }else{

            // Caso o número não seja igual a 1 ou nem 2 Exibe uma mensagem, e o usuário volta para o ínicio
            System.out.println("\n\n\n\n\nOpção inválida, tente novamente\n");
            singUpUsers();

        }


    }
}
