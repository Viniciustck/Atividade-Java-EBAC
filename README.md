# Exercício: Cadastro de Usuário (Java)

Exercício para praticar conceitos fundamentais de entrada e saída de dados no console.

## Descrição da Tarefa

O objetivo do programa é interagir com o usuário diretamente pelo console da IDE (como o IntelliJ). O fluxo do programa segue os seguintes passos:

1.  **Boas-vindas**: Exibe uma mensagem de boas-vindas.
2.  **Solicitação de Dados**: Pede ao usuário que insira as seguintes informações:
    * Nome Completo
    * CPF
    * Idade
    * Peso (em kg)
    * Altura (em metros)
    * Estado Civil
3.  **Leitura de Dados**: O programa captura cada dado fornecido pelo usuário.
4.  **Exibição dos Dados**: Ao final, o programa exibe um resumo com todos os dados que foram coletados.

## Tecnologias e Conceitos

* **Java**: Linguagem de programação principal.
* **Classe `Scanner`**: (do pacote `java.util.Scanner`) Usada para ler as entradas do usuário no console.
* **Classe `Locale`**: (do pacote `java.util.Locale`) Usada para definir o padrão regional do programa.

## Pontos Importantes deste Código

Esta versão do código tem duas características importantes:

1.  **`Locale.setDefault(Locale.US);`**
    * Esta linha no início do método `main` define que o programa deve usar as convenções dos Estados Unidos.
    * Na prática, isso força o `Scanner` a esperar que números decimais (como peso e altura) sejam digitados com **PONTO** (`.`) como separador (ex: `1.75` ou `70.5`). Se o usuário digitar uma vírgula, o programa gerará um erro.

2.  **Mistura de `nextInt()`, `nextDouble()` e `nextLine()`**
    * O código lê `idade` com `nextInt()` e `peso`/`altura` com `nextDouble()`.
    * Esses métodos leem *apenas* o número, mas deixam o caractere "Enter" (a quebra de linha) no buffer de entrada.
    * Para corrigir isso, a linha `scanner.nextLine();` é usada logo após a leitura da `altura`. Ela serve para "consumir" esse "Enter" pendente, limpando o buffer antes que o programa tente ler o `estadoCivil` (que usa `nextLine()` e leria o "Enter" vazio por engano).

## Como Executar

1.  Salve o código em um arquivo chamado `CadastroUsuario.java`.
2.  Abra o projeto na sua IDE Java (preferencialmente IntelliJ IDEA).
3.  Encontre o arquivo `CadastroUsuario.java` ( dentro de `src/`).
4.  Clique com o botão direito no arquivo e selecione "Run 'CadastroUsuario.main()'.
5.  O console aparecerá na parte inferior da IDE.
6.  Preencha as informações conforme solicitado, **lembrando de usar ponto (`.`) para decimais**.