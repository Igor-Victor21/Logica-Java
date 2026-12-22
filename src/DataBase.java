import java.util.ArrayList;

public class DataBase {

    // Encapsulando as variáveis
    private String nome;
    private int idade;
    private String dataNascimento;
    private String cpf;
    private String senha;
    private double dinheiro = 0;

    // Arraylist que armazena o objeto usuário
    static ArrayList<DataBase> db = new ArrayList<>();

    // Criando o metodo construtor para iniciar as variáveis
    public DataBase(){
        this.nome = nome;
        this.idade = idade;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.senha = senha;
        this.dinheiro = dinheiro;
    }

    //Setando os valores nas variáveis que estão encapsuladas
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public double getDinheiro() {
        return dinheiro;
    }

    public void setDinheiro(double dinheiro) {
        this.dinheiro = dinheiro;
    }

    // Tem 3 formas de adicionar
    public void createUsers(){

        // Cadastrando as variáveis no Arraylist em forma de objeto
        // O "this" representa o objeto inteiro atual, ou seja, todas as variáveis encapsuladas
        db.add(this);

        // Pulando linhas para não confundir os textos
        System.out.println("\n\n\n---Usuário cadastrado---\n\n\n");
        readUsers();
    }

    // Exibindo os usuários de dentro do Arraylist
    public static void readUsers(){

        //Exibindo usuários os com for-each
        for(DataBase user : db){
            System.out.println("\n\n\n\n\n\n\n");
            System.out.println("Nome: "+user.nome);
            System.out.println("Idade: "+user.idade);
            System.out.println("Data de nascimento: "+user.dataNascimento);
            System.out.println("CPF: "+user.cpf);
            System.out.println("Senha: "+user.senha);
            System.out.println("Dinheiro: "+user.dinheiro);
            System.out.println("--------------------------------------");
        }

        // Pulando linhas para não confundir os textos
        System.out.println("\n\n\n\n\n");

        // Chamando a função main para retornar ao ínicio
        String[] argsVazia = new String[0];
        Main.main(argsVazia);
    }

}

