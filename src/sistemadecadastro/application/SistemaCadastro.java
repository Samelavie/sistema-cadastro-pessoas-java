package sistemadecadastro.application;

import sistemadecadastro.dominio.Pessoa;

import java.util.Scanner;

public class SistemaCadastro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Pessoa[] pessoas = new Pessoa [10];
        int quantidaDePessoas = 0;

        int opcao = 0;

        while (opcao != 5){
            System.out.println("1 - Cadastrar Pessoa");
            System.out.println("2 - Listar Pessoa");
            System.out.println("3 - Buscar Pessoa");
            System.out.println("4 - Remover Pessoa");
            System.out.println("5 - Sair Pessoa");

            System.out.println("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao){

                case 1:
                    scanner.nextLine();

                    System.out.println("Insira o nome: ");
                    String nome = scanner.nextLine();

                    System.out.println("Insira a idade: ");
                    int idade = scanner.nextInt();

                    Pessoa p = new Pessoa();
                    p.setNome(nome);
                    p.setIdade(idade);

                    if (quantidaDePessoas < pessoas.length) {
                        pessoas[quantidaDePessoas] = p;
                        quantidaDePessoas++;
                        System.out.println("Pessoa cadastrada com sucesso!");
                    } else {
                        System.out.println("Limite de pessoas atingido!");
                    }

                    break;

                case 2:
                    if (quantidaDePessoas == 0) {
                        System.out.println("Nenhuma pessoa cadastrada.");
                    } else {
                        for (int i = 0; i < quantidaDePessoas; i++){
                            System.out.println(pessoas[i].getNome()+ " - "+ pessoas[i].getIdade());
                        }
                    }

                    break;

                case 3:
                    scanner.nextLine();

                    System.out.println("Digite o nome: ");
                    String busca = scanner.nextLine();

                    boolean encontrado = false;

                    for (int i = 0; i<quantidaDePessoas; i++){
                        if (pessoas[i].getNome().equalsIgnoreCase(busca)) {
                            System.out.println("Pessoa encontrada!");
                            System.out.println(pessoas[i].getNome() + " - " + pessoas[i].getIdade());
                            encontrado = true;
                        }
                    }
                    if (!encontrado){
                        System.out.println("Pessoa não encontrada :( ");
                    }

                    break;

                case 4:
                    if (quantidaDePessoas == 0) {
                        System.out.println("Nenhuma pessoa cadastrada.");
                        break;
                    }

                    for (int i = 0; i < quantidaDePessoas; i++) {
                        System.out.println((i + 1) + " - " + pessoas[i].getNome());
                    }

                    System.out.println("Digite o número da pessoa que quer remover:");
                    int indice = scanner.nextInt() - 1;

                    if (indice >= 0 && indice < quantidaDePessoas) {

                        for (int i = indice; i < quantidaDePessoas - 1; i++) {
                            pessoas[i] = pessoas[i + 1];
                        }

                        quantidaDePessoas--;
                        System.out.println("Pessoa removida com sucesso!");

                    } else {
                        System.out.println("Índice inválido!");
                    }


                    break;

                case 5:
                    System.out.println("Encerrando o sistema... ");
                    break;
            }

        }

    }

}
