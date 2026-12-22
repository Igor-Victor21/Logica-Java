# Retomando Lógica de Programação em Java

Este material reúne os principais conceitos de lógica de programação e Programação Orientada a Objetos (POO) em Java. A ideia é revisar os fundamentos, entender como cada recurso funciona e avançar gradualmente para conceitos mais completos.

---

## Navegação

### Fundamentos de Java
- [Declarando variáveis](#declarando-variáveis)
- [Tipos de dados](#tipos-de-dados)
- [Condicionais](#condicionais)
- [Arrays](#arrays)
- [ArrayList](#arraylist)
- [Laços de repetição](#laços-de-repetição)
- [Conversão de tipos (Casting)](#conversão-de-tipos-casting)

### Programação Orientada a Objetos (POO)
- [Introdução à POO](#programação-orientada-a-objetos-poo)
- [Classes](#classes)
- [Objetos](#objetos)
- [Atributos](#atributos)
- [Métodos](#métodos)
- [Construtores](#construtores)
- [Modificadores de acesso](#modificadores-de-acesso)
- [Packages](#packages)
- [Os pilares da POO](#os-pilares-da-poo)
    - [1. Abstração](#1-abstração)
    - [2. Encapsulamento](#2-encapsulamento)
    - [3. Herança](#3-herança)
    - [4. Polimorfismo](#4-polimorfismo)

### Outros recursos
- [Java Swing](#java-swing)

---

# Fundamentos de Java

## Declarando variáveis

Uma variável é um espaço utilizado para armazenar uma informação durante a execução do programa.

Para declarar uma variável, precisamos informar o tipo de dado, o nome que ela terá e, se quisermos, o valor inicial.

A estrutura básica é:

```java
tipo nomeDaVariavel = valor;
```

**Exemplo:**

```java
String nome = "Igor Victor da Silva";
int idade = 23;
```

Também podemos utilizar `var` para que o Java identifique automaticamente o tipo da variável com base no valor informado.

```java
var nome = "Igor Victor da Silva";
var idade = 23;
```

Nesse exemplo, o Java identifica `nome` como `String` e `idade` como `int`.

**Importante:** `var` não significa que a variável pode mudar de tipo. Depois que o Java identifica o tipo durante a declaração, ele continua sendo o mesmo. Além disso, `var` só pode ser utilizado em variáveis locais com valor inicial.

---

## Tipos de dados

Existem diferentes tipos de dados em Java, e cada um é utilizado para armazenar determinadas informações.

Os tipos primitivos possuem tamanhos e faixas de representação definidos. Escolher o tipo adequado ajuda a representar os dados corretamente e pode contribuir para o uso eficiente da memória.

### Tipos inteiros

Os tipos inteiros são utilizados para armazenar números sem casas decimais. Em Java, existem quatro tipos inteiros primitivos:

| Tipo | Tamanho | Faixa de representação |
|---|---:|---|
| `byte` | 8 bits | -128 até 127 |
| `short` | 16 bits | -32.768 até 32.767 |
| `int` | 32 bits | -2.147.483.648 até 2.147.483.647 |
| `long` | 64 bits | -9.223.372.036.854.775.808 até 9.223.372.036.854.775.807 |

O `int` costuma ser utilizado para números inteiros no dia a dia. Já o `long` é útil quando precisamos representar valores inteiros maiores.

**Exemplo:**

```java
int idade = 23;
long populacao = 8000000000L;
```

Observe o `L` no final do valor de `populacao`. Ele indica que o literal é do tipo `long`.

### Tipos decimais

Os tipos decimais primitivos são utilizados para representar números com casas decimais.

| Tipo | Tamanho | Precisão aproximada |
|---|---:|---|
| `float` | 32 bits | 6 a 7 dígitos significativos |
| `double` | 64 bits | 15 a 16 dígitos significativos |

- `float` utiliza menos memória, mas possui menor precisão.
- `double` oferece maior precisão e costuma ser a escolha padrão para números decimais em Java.
- Os dois tipos podem apresentar pequenas imprecisões em operações com números decimais.

**Exemplo:**

```java
float altura = 1.75f;
double preco = 19.99;
```

Observe o `f` no final do valor de `altura`. Ele indica que o literal é do tipo `float`.

**Atenção:** para cálculos financeiros que exigem precisão decimal, geralmente é mais adequado estudar e utilizar `BigDecimal`, em vez de depender diretamente de `float` ou `double`.

### String e char

O tipo `String` é utilizado para representar textos, como palavras e frases.

Já o tipo primitivo `char` representa um único caractere.

**Exemplo de String:**

```java
String nome = "Igor Victor da Silva";
```

Para representar uma `String`, utilizamos aspas duplas.

**Exemplo de char:**

```java
char letra = 'A';
```

Para representar um `char`, utilizamos aspas simples.

### Tipo boolean

O tipo `boolean` armazena apenas dois valores: `true` ou `false`.

Ele é bastante utilizado em verificações, condicionais e situações em que precisamos representar algo que pode ser verdadeiro ou falso.

**Exemplo:**

```java
boolean maiorDeIdade = true;
```

Também podemos utilizar um valor booleano diretamente em uma condição:

```java
boolean usuarioAtivo = true;

if (usuarioAtivo) {
    System.out.println("Usuário está ativo");
}
```

O uso desse tipo de variável depende da lógica que queremos implementar no sistema.

---

## Condicionais

As estruturas condicionais são utilizadas para realizar verificações e permitir que o programa tome decisões.

Elas executam diferentes blocos de código dependendo de uma condição ser verdadeira ou falsa.

Em Java, podemos utilizar `if`, `else if` e `else`.

- `if`: verifica uma condição.
- `else if`: verifica outra condição caso as anteriores não tenham sido verdadeiras.
- `else`: executa um bloco quando nenhuma das condições anteriores é verdadeira.

Também podemos utilizar operadores lógicos para combinar condições:

- `&&` - operador lógico **E**: retorna `true` quando as duas condições são verdadeiras.
- `||` - operador lógico **OU**: retorna `true` quando pelo menos uma das condições é verdadeira.
- `!` - operador lógico **NÃO**: inverte o valor lógico de uma condição.

**Exemplo:**

```java
int idade = 18;

if (idade < 12) {
    System.out.println("Você é criança");
} else if (idade >= 12 && idade < 18) {
    System.out.println("Você é adolescente");
} else {
    System.out.println("Você é adulto");
}
```

Nesse exemplo, temos uma variável chamada `idade`, que recebe o valor `18`.

Primeiro, o programa verifica se a idade é menor que 12. Como essa condição é falsa, ele passa para a próxima verificação.

Depois, verifica se a idade é maior ou igual a 12 e menor que 18. Como essa condição também é falsa, o programa executa o bloco `else` e exibe "Você é adulto".

As condicionais são muito utilizadas em sistemas para validar informações, controlar acessos, verificar dados e executar ações diferentes dependendo da situação.

### Switch-case

O `switch` é uma estrutura condicional utilizada para comparar o valor de uma expressão com diferentes possibilidades.

Ele pode ser uma alternativa ao `if` e `else if` quando precisamos verificar várias opções para o mesmo valor.

- `switch`: inicia a estrutura.
- `case`: define um valor que será comparado.
- `break`: encerra a execução do `switch` naquele ponto.
- `default`: executa quando nenhum dos casos corresponde ao valor analisado.

**Exemplo:**

```java
int dia = 3;

switch (dia) {
    case 1:
        System.out.println("Domingo");
        break;
    case 2:
        System.out.println("Segunda-feira");
        break;
    case 3:
        System.out.println("Terça-feira");
        break;
    case 4:
        System.out.println("Quarta-feira");
        break;
    case 5:
        System.out.println("Quinta-feira");
        break;
    case 6:
        System.out.println("Sexta-feira");
        break;
    case 7:
        System.out.println("Sábado");
        break;
    default:
        System.out.println("Dia inválido");
}
```

Nesse exemplo, a variável `dia` recebe o valor `3`. O `switch` procura um `case` que corresponda a esse valor. Como encontra o `case 3`, exibe "Terça-feira".

Em seguida, o `break` encerra o `switch`, impedindo que os próximos casos sejam executados.

Caso nenhum `case` corresponda ao valor, o bloco `default` será executado.

---

## Arrays

Um array permite armazenar vários valores do mesmo tipo em uma única estrutura.

Ele pode ser utilizado, por exemplo, para guardar notas de alunos, números, nomes ou outras informações.

Existem algumas formas de criar um array.

### Array com tamanho definido

Podemos definir a quantidade de posições que o array terá, sem informar manualmente os valores de cada posição.

```java
double[] notas = new double[3];
```

Nesse exemplo, criamos um array com três posições. Como o tipo é `double`, as posições começam com o valor padrão `0.0`.

### Array inicializado com valores

Também podemos criar um array e informar seus valores no momento da declaração.

```java
double[] notas = {7.0, 8.5, 2.5};
```

Nesse caso, o Java identifica o tamanho do array pela quantidade de valores informados. Como existem três valores, o array terá três posições.

A principal diferença é que, no primeiro exemplo, definimos o tamanho e podemos preencher as posições depois. No segundo, já informamos os valores durante a criação.

**Importante:** o tamanho de um array é fixo depois que ele é criado. Não é possível aumentar ou diminuir diretamente a quantidade de posições. Quando precisamos de uma estrutura que possa crescer ou diminuir, podemos utilizar um `ArrayList`.

### Índices de um array

Cada posição de um array possui um índice, que começa em `0`.

Por exemplo, um array com três posições possui os índices `0`, `1` e `2`.

**Exemplo:**

```java
// Criando um array de notas
double[] notas = new double[3];

// Armazenando um valor na primeira posição
notas[0] = 7.0;

// Exibindo o valor armazenado no índice 0
System.out.println(notas[0]);
```

Nesse exemplo, criamos um array com três posições, armazenamos o valor `7.0` no índice `0` e depois exibimos esse valor.

Para acessar uma posição, precisamos utilizar um índice válido. Tentar acessar uma posição que não existe gera um erro chamado `ArrayIndexOutOfBoundsException`.

---

## ArrayList

O `ArrayList` é uma classe do Java utilizada para armazenar um conjunto de elementos, de forma parecida com um array.

A principal diferença é que o `ArrayList` pode aumentar ou diminuir de tamanho conforme adicionamos ou removemos elementos.

Por isso, ele é bastante útil quando não sabemos previamente quantas informações precisaremos armazenar.

Para utilizar essa classe, precisamos importá-la do pacote `java.util`.

```java
import java.util.ArrayList;
```

**Exemplo:**

```java
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Criando uma lista de nomes
        ArrayList<String> nomes = new ArrayList<>();

        // Adicionando nomes à lista
        nomes.add("Igor Victor da Silva");
        nomes.add("Felipe");
        nomes.add("Vinicius");

        // Removendo o elemento do índice 2
        nomes.remove(2);

        // Exibindo o elemento do índice 0
        System.out.println(nomes.get(0));
    }
}
```

Nesse exemplo, criamos uma lista de nomes utilizando `ArrayList<String>`. O `String` indica que essa lista armazenará textos.

- `add()`: adiciona um elemento à lista.
- `remove()`: remove um elemento, que pode ser indicado pelo índice ou pelo próprio valor.
- `get()`: acessa um elemento utilizando seu índice.
- `size()`: informa quantos elementos existem na lista.

Assim como nos arrays, os índices do `ArrayList` começam em `0`.

**Importante:** o `ArrayList` não é literalmente ilimitado. Ele está sujeito aos limites de memória e capacidade da aplicação, mas permite alterar a quantidade de elementos com muito mais facilidade do que um array comum.

---

## Laços de repetição

Os laços de repetição, também conhecidos como loops, são utilizados para executar um bloco de código várias vezes.

Em Java, temos algumas estruturas principais:

- `while`
- `for`
- `for-each`
- `do-while`

Elas são utilizadas em diferentes situações, como percorrer arrays e listas, exibir informações e repetir uma operação até que determinada condição seja atendida.

### while

O `while` executa um bloco de código enquanto uma condição for verdadeira.

A condição é verificada antes de cada execução. Por isso, se ela já começar como falsa, o bloco não será executado nenhuma vez.

**Exemplo:**

```java
public class Main {
    public static void main(String[] args) {
        // Declarando uma variável para o contador
        int contador = 0;

        // Contando de 0 até 10
        while (contador <= 10) {
            System.out.println(contador);
            contador++;
        }
    }
}
```

Nesse exemplo, criamos uma variável chamada `contador`, que começa com o valor `0`.

Enquanto `contador` for menor ou igual a `10`, o programa exibirá seu valor e acrescentará `1` ao contador.

Quando o contador chegar a `11`, a condição será falsa e o looping terminará.

Também podemos utilizar `break` para interromper um looping imediatamente.

**Atenção:** é importante garantir que a condição possa se tornar falsa. Caso contrário, podemos criar um looping infinito.

### for

O `for` é bastante utilizado quando sabemos quantas vezes queremos repetir uma operação ou quando precisamos percorrer posições de um array.

Na declaração do `for`, normalmente definimos três partes:

```java
for (int i = 0; i <= 10; i++) {
    System.out.println(i);
}
```

- `int i = 0`: declara a variável de controle e define seu valor inicial.
- `i <= 10`: define a condição para continuar repetindo.
- `i++`: aumenta o valor de `i` em uma unidade a cada repetição.

Nesse exemplo, o programa exibe os números de `0` até `10`. Quando `i` chega a `11`, a condição se torna falsa e o looping termina.

### for-each

O `for-each` é utilizado para percorrer os elementos de um array ou de uma coleção, como um `ArrayList`, sem precisar controlar manualmente os índices.

**Exemplo:**

```java
public class Main {
    public static void main(String[] args) {
        String[] nomes = {"Igor", "Fernando", "Luiz"};

        for (String nome : nomes) {
            System.out.println(nome);
        }
    }
}
```

Para entender a linha do `for-each`, podemos ler o símbolo `:` como "em" ou "dentro de".

```java
for (String nome : nomes)
```

A leitura fica assim: "Para cada `String` chamada `nome` dentro de `nomes`".

A cada repetição, a variável `nome` recebe o próximo elemento do array, até que todos tenham sido percorridos.

Uma vantagem do `for-each` é que não precisamos acessar cada posição utilizando índices, como `nomes[0]`, `nomes[1]` e assim por diante.

### do-while

O `do-while` funciona de uma forma um pouco diferente: ele executa o bloco de código pelo menos uma vez e só depois verifica a condição.

Isso pode ser útil em situações como menus de sistemas, nos quais queremos exibir as opções pelo menos uma vez antes de verificar se o usuário deseja continuar.

**Exemplo:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        String senhaDigitada;
        String senhaCorreta = "java123";

        // O bloco do será executado pelo menos uma vez
        do {
            System.out.print("Digite a senha para entrar no sistema: ");
            senhaDigitada = leitor.nextLine();

            if (!senhaDigitada.equals(senhaCorreta)) {
                System.out.println("Senha incorreta! Tente novamente.\n");
            }

        } while (!senhaDigitada.equals(senhaCorreta));

        System.out.println("Acesso liberado! Bem-vindo ao sistema.");

        leitor.close();
    }
}
```

Nesse exemplo, o programa solicita uma senha ao usuário. Caso ele digite a senha incorretamente, o looping continua e solicita a senha novamente.

Quando a senha estiver correta, a condição se tornará falsa e o looping terminará.

Observe que utilizamos `equals()` para comparar os textos. Em Java, para comparar o conteúdo de duas `String`, normalmente utilizamos `equals()`, e não `==`.

Também utilizamos `!` antes da comparação. Esse símbolo representa a negação, ou seja, inverte o resultado da condição.

A principal diferença entre `while` e `do-while` é:

- `while`: verifica a condição antes de executar o bloco.
- `do-while`: executa o bloco pelo menos uma vez e verifica a condição depois.

---

## Conversão de tipos (Casting)

Casting é o processo de conversão de um tipo de dado para outro.

Durante o desenvolvimento, podemos receber informações em um formato e precisar utilizá-las em outro. Por exemplo, podemos ter um número decimal e precisar trabalhar com um número inteiro.

Em Java, existem conversões implícitas e explícitas.

### Casting explícito

A conversão explícita acontece quando precisamos informar manualmente o tipo para o qual queremos converter.

**Exemplo:**

```java
public class Main {
    public static void main(String[] args) {
        double idade = 12.5;

        // Convertendo double para int
        int idadeConvertida = (int) idade;

        System.out.println(idadeConvertida);
    }
}
```

Nesse exemplo, utilizamos `(int)` para converter o valor de `double` para `int`.

O resultado será `12`, pois a parte decimal é descartada. Isso significa que a conversão não arredonda o valor.

### Conversão implícita

A conversão implícita acontece quando o Java consegue realizar a conversão automaticamente, sem que precisemos informar o tipo manualmente.

**Exemplo:**

```java
public class Main {
    public static void main(String[] args) {
        int idade = 17;

        // Convertendo int para double
        double idadeConvertida = idade;

        System.out.println(idadeConvertida);
    }
}
```

Nesse caso, o Java converte o `int` para `double` automaticamente, pois o tipo `double` consegue representar valores inteiros e também valores decimais.

### Conversão entre String e tipos numéricos

Quando precisamos converter uma `String` para um número, utilizamos métodos específicos, como `Integer.parseInt()` e `Double.parseDouble()`.

**Exemplo:**

```java
public class Main {
    public static void main(String[] args) {
        String idadeTexto = "10";
        int idade = Integer.parseInt(idadeTexto);

        // Convertendo um número para String
        String idadeConvertida = String.valueOf(idade);

        System.out.println(idade);
        System.out.println(idadeConvertida);
    }
}
```

Nesse exemplo:

- `Integer.parseInt()`: converte uma `String` que representa um número inteiro para `int`.
- `String.valueOf()`: converte um valor para sua representação em texto.

Essas conversões não são casting propriamente dito. São conversões realizadas por métodos disponibilizados pelas classes do Java.

**Atenção:** se tentarmos converter um texto que não representa um número válido, como `"abc"`, utilizando `Integer.parseInt()`, o Java lançará uma exceção chamada `NumberFormatException`.

---

# Programação Orientada a Objetos (POO)

A Programação Orientada a Objetos, também conhecida como POO, é um paradigma de programação muito utilizado em Java.

Ela permite organizar o código por meio de classes e objetos, reunindo informações e comportamentos relacionados em estruturas próprias.

Com isso, conseguimos reaproveitar código, separar responsabilidades e facilitar a manutenção e a expansão de um sistema.

Antes de estudar os pilares da POO, é importante entender alguns conceitos que serão utilizados durante todo o desenvolvimento: classes, objetos, atributos, métodos e construtores.

## Classes

Uma classe funciona como um modelo utilizado para definir a estrutura de determinados objetos.

Uma analogia simples seria a planta de uma casa. A planta apresenta uma estrutura que pode servir como base para construir diferentes casas. Cada casa construída pode ter suas próprias características, mas todas seguem o modelo definido.

É basicamente essa a ideia de uma classe: ela define uma estrutura que poderá ser utilizada para criar objetos.

Por exemplo, podemos criar uma classe chamada `Pessoa`, que define quais informações uma pessoa poderá ter.

**Exemplo:**

```java
public class Pessoa {

}
```

No IntelliJ, podemos criar uma classe clicando com o botão direito na pasta em que queremos criá-la, selecionando `New` e depois `Java Class`.

Por convenção, os nomes das classes começam com letra maiúscula, como `Pessoa`, `Carro` ou `Produto`.

Observe que `public` e `class` são palavras reservadas do Java e devem ser escritas em letras minúsculas. Já `Pessoa` é o nome escolhido para a classe.

## Objetos

Um objeto é uma criação feita a partir de uma classe.

Se a classe funciona como um modelo, o objeto é algo criado seguindo esse modelo.

Imagine que estamos desenvolvendo um sistema de cadastro de pessoas. Cada pessoa possui informações próprias, como nome, idade e CPF.

Podemos criar uma classe `Pessoa` para definir essa estrutura e, a partir dela, criar diferentes objetos.

**Exemplo de classe:**

```java
public class Pessoa {
    String nome;
    int idade;
    String cpf;
}
```

Nesse exemplo, definimos três informações que poderão ser utilizadas pelos objetos criados a partir da classe `Pessoa`.

Agora podemos criar objetos utilizando essa classe:

```java
public class Main {
    public static void main(String[] args) {
        // Criando o primeiro objeto
        Pessoa pessoa1 = new Pessoa();
        pessoa1.nome = "Igor";
        pessoa1.idade = 20;
        pessoa1.cpf = "111";

        // Criando o segundo objeto
        Pessoa pessoa2 = new Pessoa();
        pessoa2.nome = "Felipe";
        pessoa2.idade = 25;
        pessoa2.cpf = "222";
    }
}
```

Observe que criamos dois objetos utilizando a mesma classe `Pessoa`, mas cada um possui suas próprias informações.

Também podemos armazenar esses objetos em um array:

```java
Pessoa[] pessoas = new Pessoa[2];

pessoas[0] = pessoa1;
pessoas[1] = pessoa2;
```

Nesse caso, cada posição do array armazena uma referência para um objeto `Pessoa`.

## Atributos

Atributos são as variáveis declaradas dentro de uma classe. Eles representam as informações ou características que os objetos daquela classe podem possuir.

Por exemplo, uma classe `Carro` pode ter atributos como marca, modelo, cor e ano.

**Exemplo:**

```java
public class Carro {
    String marca;
    String modelo;
    String cor;
    int ano;
}
```

Nesse exemplo, `marca`, `modelo`, `cor` e `ano` são atributos da classe `Carro`.

Cada objeto criado a partir dessa classe poderá armazenar seus próprios valores para esses atributos.

**Importante:** os atributos de instância possuem valores próprios em cada objeto. Quando não informamos um valor inicial, o Java atribui um valor padrão de acordo com o tipo, como `0` para tipos numéricos primitivos, `false` para `boolean` e `null` para referências.

## Métodos

Métodos são blocos de código que representam ações ou comportamentos que podem ser executados pelo programa.

Por exemplo, imagine uma calculadora. Em vez de escrever o código de uma soma toda vez que precisarmos realizar essa operação, podemos criar um método chamado `somar()` e utilizá-lo quando necessário.

Isso deixa o código mais organizado, evita repetições e facilita a manutenção.

**Exemplo:**

```java
public class Main {
    public static void main(String[] args) {
        int num1 = 2;
        int num2 = 3;

        // Chamando o método
        somar(num1, num2);
    }

    // Método responsável por realizar a soma
    public static void somar(int num1, int num2) {
        int resultado = num1 + num2;

        System.out.println(resultado);
    }
}
```

Nesse exemplo, temos dois métodos: `main()` e `somar()`.

O método `main()` é o ponto de entrada do programa. Dentro dele, criamos duas variáveis e chamamos o método `somar()`, enviando os valores que queremos somar.

Já o método `somar()` recebe esses valores por meio dos parâmetros, realiza a operação e exibe o resultado no console.

Vamos separar algumas partes da declaração:

- `public`: indica que o método pode ser acessado de outros lugares, respeitando as regras de acesso.
- `static`: permite chamar o método diretamente pela classe, sem precisar criar um objeto.
- `void`: indica que o método não retorna um valor.
- `somar`: é o nome escolhido para o método.
- `int num1, int num2`: são os parâmetros que recebem os valores enviados na chamada.

Um método também pode retornar um valor. Para isso, substituímos `void` pelo tipo que será retornado e utilizamos `return`.

**Exemplo:**

```java
public static int somar(int num1, int num2) {
    return num1 + num2;
}
```

Nesse caso, o método realiza a soma e devolve o resultado para quem o chamou.

## Construtores

Um construtor é um recurso especial da classe que é executado quando um objeto é criado.

Ele é utilizado principalmente para inicializar os atributos do objeto, definindo os valores que ele terá no momento da criação.

Por exemplo, imagine um sistema de cadastro de clientes. Podemos utilizar um construtor para receber o nome e a idade do cliente quando criamos seu objeto.

**Exemplo:**

```java
public class Cliente {
    String nome;
    int idade;

    // Construtor
    public Cliente(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
}
```

Nesse exemplo, criamos um construtor chamado `Cliente`, que recebe o nome e a idade.

Observe duas características importantes:

- O construtor possui o mesmo nome da classe.
- O construtor não possui tipo de retorno, nem mesmo `void`.

Também utilizamos `this` para indicar que estamos nos referindo aos atributos do objeto atual.

Agora podemos criar um cliente informando os dados no momento da criação:

```java
public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Igor Victor da Silva", 23);
    }
}
```

Quando executamos `new Cliente("Igor Victor da Silva", 23)`, o construtor é chamado e recebe as informações utilizadas para inicializar o objeto.

**Resumindo:** o construtor inicializa o objeto no momento em que ele é criado. Já os métodos comuns representam ações que podem ser executadas quando necessário.

---

## Modificadores de acesso

Os modificadores de acesso controlam a visibilidade de classes, atributos, métodos e outros membros dentro do Java.

Com eles, conseguimos definir quais partes do código podem ser acessadas de outros lugares e quais devem ficar restritas.

Os principais níveis de acesso são:

- `public`: permite acesso de qualquer lugar em que a classe ou membro esteja visível.
- `private`: permite acesso somente dentro da própria classe.
- `protected`: permite acesso dentro do mesmo pacote e também por subclasses, mesmo quando estão em outros pacotes, respeitadas as regras específicas de herança.
- *package-private* (sem modificador): permite acesso somente dentro do mesmo pacote.

**Exemplo:**

```java
public class Pessoa {
    public String nome;
    private int idade;
    protected String cidade;
    String profissao;
}
```

Nesse exemplo, cada atributo possui um nível de acesso diferente.

- `nome` pode ser acessado de outros lugares, desde que a classe esteja visível.
- `idade` só pode ser acessado diretamente dentro da própria classe.
- `cidade` segue as regras de acesso do `protected`.
- `profissao`, por não possuir modificador, tem acesso restrito ao mesmo pacote.

**Importante:** `private` não é utilizado em classes de nível superior (top-level). Essas classes podem ser declaradas como `public` ou sem modificador, ficando com acesso restrito ao pacote. Classes internas possuem outras possibilidades de modificadores.

## Packages

Os `packages` são utilizados para organizar classes e interfaces em grupos dentro do Java.

Eles ajudam a manter o projeto organizado, facilitam a localização dos arquivos e permitem diferenciar classes que possuem o mesmo nome, mas pertencem a pacotes diferentes.

Para declarar um package, escrevemos sua declaração no início do arquivo, antes da classe:

```java
package logica_em_java;

public class Main {

}
```

O nome do package deve corresponder à estrutura de pastas do projeto.

Por exemplo, em um projeto que utiliza a estrutura `src/main/java`, o package `logica_em_java` normalmente corresponde a uma pasta com esse nome dentro de `src/main/java`.

Em projetos maiores, principalmente APIs e sistemas com várias funcionalidades, podemos organizar as classes em packages com responsabilidades diferentes.

Exemplos comuns:

- `config`: configurações da aplicação.
- `controllers`: classes responsáveis por receber e organizar as requisições.
- `middlewares`: componentes que executam verificações durante o processamento das requisições.
- `utils`: recursos auxiliares utilizados em diferentes partes do sistema.

Também podemos utilizar classes que estão em outros packages, desde que estejam acessíveis. Para isso, normalmente utilizamos `import`.

**Exemplo:**

```java
import java.util.ArrayList;
```

Nesse caso, estamos importando a classe `ArrayList`, que pertence ao package `java.util`.

Os packages ajudam a organizar o projeto, enquanto os modificadores de acesso controlam a visibilidade das classes e de seus membros.

---

# Os pilares da POO

Os quatro pilares tradicionalmente reconhecidos da Programação Orientada a Objetos são Abstração, Encapsulamento, Herança e Polimorfismo.

Cada um possui uma função importante na organização do código. Juntos, eles ajudam a criar sistemas mais organizados, reutilizáveis e fáceis de manter.

## 1. Abstração

A abstração consiste em representar no sistema apenas as características e comportamentos que são importantes para o contexto em que estamos trabalhando.

Imagine que estamos desenvolvendo um sistema para uma concessionária. Para representar um carro, podemos precisar de informações como marca, modelo, ano e preço.

Provavelmente não precisamos representar todos os detalhes físicos e mecânicos do veículo, pois eles não são necessários para o objetivo desse sistema.

A abstração ajuda justamente nisso: identificar o que é importante representar e deixar de lado os detalhes que não fazem diferença para aquela aplicação.

**Exemplo:**

```java
public class Carro {
    String marca;
    String modelo;
    int ano;

    public void ligar() {
        System.out.println("O carro está ligado");
    }
}
```

Nesse exemplo, representamos um carro com algumas informações e um comportamento que fazem sentido para o nosso sistema.

Não precisamos reproduzir todos os detalhes de um carro real. Selecionamos apenas o que será útil para a aplicação.

**Resumindo:** abstração é identificar e representar as características e os comportamentos relevantes de algo dentro do sistema, sem precisar reproduzir todos os seus detalhes.

## 2. Encapsulamento

O encapsulamento é um dos pilares da programação orientada a objetos em Java e é muito utilizado em conjunto com os modificadores de acesso.

Ele serve para proteger os atributos e controlar como as informações de uma classe podem ser consultadas ou modificadas por outras classes.

Geralmente, utilizamos `private` para impedir que os atributos sejam acessados diretamente de fora da própria classe.

**Exemplo:**

```java
public class Carro {
    private String nomeCarro;

    // Construtor para inicializar o atributo
    public Carro(String nomeCarro) {
        this.nomeCarro = nomeCarro;
    }

    // Método para consultar o nome do carro
    public String getNomeCarro() {
        return this.nomeCarro;
    }

    // Método para modificar o nome do carro
    public void setNomeCarro(String nomeCarro) {
        this.nomeCarro = nomeCarro;
    }
}
```

Nesse exemplo, criamos um atributo privado chamado `nomeCarro`.

Como ele é `private`, outras classes não podem acessá-lo diretamente. Para consultar ou modificar seu valor, disponibilizamos os métodos públicos `getNomeCarro()` e `setNomeCarro()`.

- `getNomeCarro()`: retorna o nome armazenado no atributo.
- `setNomeCarro()`: recebe um novo nome e altera o atributo.

**Exemplo na classe Main:**

```java
public class Main {
    public static void main(String[] args) {
        // Criando o carro e inicializando seu nome
        Carro carro = new Carro("BMW X6");

        // Consultando o nome do carro
        System.out.println(carro.getNomeCarro());

        // Alterando o nome do carro
        carro.setNomeCarro("Mercedes-AMG G 63");

        // Consultando o novo nome
        System.out.println(carro.getNomeCarro());
    }
}
```

Observe que utilizamos o construtor para definir o nome inicial do carro. Depois, utilizamos `setNomeCarro()` para alterar esse valor, sem precisar criar outro objeto.

Também é possível controlar quais alterações serão permitidas. Por exemplo, podemos verificar se um nome recebido é válido antes de armazená-lo.

### Encapsulamento de métodos

Assim como podemos restringir o acesso aos atributos, também podemos restringir o acesso aos métodos.

Para isso, utilizamos modificadores como `private`. Dessa forma, determinados métodos só poderão ser chamados diretamente de dentro da própria classe.

Imagine que temos um método responsável por calcular um desconto. Não precisamos permitir que outras classes chamem esse cálculo diretamente. Podemos deixar o método privado e disponibilizar uma operação pública que utilize esse cálculo internamente.

**Exemplo:**

```java
public class Produto {
    private double preco = 100;

    // Método privado para calcular o desconto
    private double calcularDesconto() {
        return preco * 0.10;
    }

    // Método público para exibir o preço com desconto
    public void exibirPrecoComDesconto() {
        double desconto = calcularDesconto();

        System.out.println(preco - desconto);
    }
}
```

Nesse exemplo, `calcularDesconto()` é privado e só pode ser chamado diretamente dentro da classe `Produto`.

Já `exibirPrecoComDesconto()` é público, permitindo que outras classes utilizem essa funcionalidade sem precisar acessar diretamente o cálculo do desconto.

**Resumindo:** o encapsulamento protege os detalhes internos de uma classe e permite controlar como outras partes do sistema acessam suas informações e funcionalidades.

## 3. Herança

A herança é um dos pilares da POO e permite que uma classe herde atributos e métodos de outra classe.

A classe que fornece os recursos é chamada de classe pai ou superclasse. Já a classe que recebe esses recursos é chamada de classe filha ou subclasse.

Imagine que estamos desenvolvendo um sistema para uma loja que vende produtos pela internet e também possui uma loja física.

As duas modalidades podem compartilhar informações e comportamentos de um produto, como nome, preço e quantidade em estoque.

Em vez de repetir toda essa estrutura nas duas classes, podemos criar uma classe `Produto` e fazer as outras classes herdarem dela.

**Classe Produto (pai):**

```java
public class Produto {
    protected String nomeProduto;
    protected double preco;
    protected int quantidadeEstoque;

    // Construtor para inicializar os atributos
    public Produto(String nomeProduto, double preco, int quantidadeEstoque) {
        this.nomeProduto = nomeProduto;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // Método que poderá ser herdado pelas classes filhas
    public void exibirProduto() {
        System.out.println("Nome do produto: " + this.nomeProduto);
        System.out.println("Preço do produto: " + this.preco);
        System.out.println("Quantidade em estoque: " + this.quantidadeEstoque);
    }
}
```

**Classe Ecommerce (filha):**

```java
public class Ecommerce extends Produto {

    public Ecommerce(String nomeProduto, double preco, int quantidadeEstoque) {
        super(nomeProduto, preco, quantidadeEstoque);
    }
}
```

**Classe LojaFisica (filha):**

```java
public class LojaFisica extends Produto {

    public LojaFisica(String nomeProduto, double preco, int quantidadeEstoque) {
        super(nomeProduto, preco, quantidadeEstoque);
    }
}
```

Observe que utilizamos `extends` para indicar que uma classe está herdando de outra.

Também utilizamos `super()` dentro dos construtores das classes filhas. Ele chama o construtor da classe pai e envia os valores necessários para inicializar os atributos herdados.

Como os atributos foram declarados como `protected`, as subclasses podem acessá-los diretamente, respeitando as regras desse modificador.

Agora podemos criar objetos das classes filhas e utilizar o método herdado:

```java
public class Main {
    public static void main(String[] args) {
        Ecommerce produtoOnline = new Ecommerce("Notebook", 3500, 10);
        LojaFisica produtoLoja = new LojaFisica("Teclado", 150, 20);

        produtoOnline.exibirProduto();
        produtoLoja.exibirProduto();
    }
}
```

Nesse exemplo, as duas classes conseguem utilizar `exibirProduto()`, pois herdaram esse método da classe `Produto`.

**Importante:** herança é útil quando existe uma relação de "é um". Por exemplo, um `Cachorro` é um `Animal`. Ela não deve ser utilizada apenas para evitar qualquer repetição de código; a relação entre as classes precisa fazer sentido.

## 4. Polimorfismo

Polimorfismo é um dos pilares da POO e permite que uma mesma referência ou operação apresente comportamentos diferentes dependendo do contexto.

Em Java, um exemplo bastante comum acontece quando uma classe filha sobrescreve um método herdado da classe pai.

Também existe a sobrecarga de métodos, que permite criar métodos com o mesmo nome, mas com parâmetros diferentes.

### Sobrescrita de métodos (Override)

A sobrescrita acontece quando uma classe filha fornece uma implementação própria para um método que já existe na classe pai.

Imagine que temos uma classe `Animal` com um método chamado `emitirSom()`. Porém, cada animal pode emitir um som diferente.

**Classe Animal:**

```java
public class Animal {
    public void emitirSom() {
        System.out.println("O animal está emitindo um som");
    }
}
```

Agora podemos criar uma classe `Cachorro` que herda de `Animal` e sobrescreve esse método.

**Classe Cachorro:**

```java
public class Cachorro extends Animal {

    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }
}
```

Utilizamos `@Override` para indicar que estamos sobrescrevendo um método herdado.

Agora podemos criar um objeto `Cachorro` e chamar o método:

```java
public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro();

        cachorro.emitirSom();
    }
}
```

O resultado será:

```text
Au au!
```

A classe `Cachorro` utiliza uma implementação própria de `emitirSom()`, substituindo o comportamento herdado de `Animal`.

### Polimorfismo com referência da classe pai

Também podemos utilizar uma referência do tipo da classe pai para armazenar um objeto de uma classe filha.

**Exemplo:**

```java
public class Main {
    public static void main(String[] args) {
        Animal animal = new Cachorro();

        animal.emitirSom();
    }
}
```

Mesmo que a variável `animal` seja do tipo `Animal`, o objeto criado é um `Cachorro`. Por isso, quando chamamos `emitirSom()`, o Java executa a versão sobrescrita pela classe `Cachorro`.

Esse é um exemplo importante de polimorfismo: a mesma chamada de método pode apresentar comportamentos diferentes dependendo do objeto.

### Sobrecarga de métodos (Overload)

A sobrecarga acontece quando criamos métodos com o mesmo nome, mas com parâmetros diferentes.

A diferença pode estar na quantidade, nos tipos ou na ordem dos parâmetros.

**Exemplo:**

```java
public class Calculadora {

    public int somar(int num1, int num2) {
        return num1 + num2;
    }

    public int somar(int num1, int num2, int num3) {
        return num1 + num2 + num3;
    }

    public double somar(double num1, double num2) {
        return num1 + num2;
    }
}
```

Nesse exemplo, temos três métodos chamados `somar()`, mas cada um recebe parâmetros diferentes.

Podemos utilizá-los assim:

```java
public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        System.out.println(calculadora.somar(2, 3));
        System.out.println(calculadora.somar(2, 3, 4));
        System.out.println(calculadora.somar(2.5, 3.5));
    }
}
```

O Java identifica qual método deve executar com base nos argumentos enviados.

**Atenção:** sobrecarga não é sobrescrever um método já sobrescrito. São conceitos diferentes:

- **Override (sobrescrita):** uma classe filha fornece outra implementação para um método herdado.
- **Overload (sobrecarga):** existem métodos com o mesmo nome, mas com listas de parâmetros diferentes.

**Resumindo:** o polimorfismo permite trabalhar com diferentes comportamentos por meio de uma mesma estrutura. A sobrescrita e a sobrecarga são recursos relacionados, mas funcionam de maneiras diferentes.

---

# Java Swing

Java Swing é uma biblioteca do Java utilizada para criar interfaces gráficas para aplicações desktop.

Com ela, podemos criar janelas, botões, campos de texto, menus, tabelas e outros componentes visuais.

É uma biblioteca com muitos recursos, então vale a pena estudá-la separadamente, principalmente se você quiser desenvolver aplicações desktop utilizando Java.

Para avançar nesse assunto, recomendo consultar a documentação oficial do Java e praticar criando pequenas telas com componentes como `JFrame`, `JButton`, `JLabel` e `JTextField`.
