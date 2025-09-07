import java.util.ArrayList;
import java.util.Scanner;

class Pessoa {
    private String nome;
    private int idade;
    private String email;

    public Pessoa(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Idade: " + idade + " | Email: " + email;
    }
}

public class SistemaCadastro {
    public static void main(String[] args) {
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- Sistema de Cadastro ---");
            System.out.println("1 - Cadastrar pessoa");
            System.out.println("2 - Listar pessoas");
            System.out.println("3 - Atualizar cadastro");
            System.out.println("4 - Remover pessoa");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    pessoas.add(new Pessoa(nome, idade, email));
                    System.out.println("✅ Pessoa cadastrada com sucesso!");
                    break;

                case 2:
                    System.out.println("\n--- Lista de Pessoas ---");
                    if (pessoas.isEmpty()) {
                        System.out.println("Nenhuma pessoa cadastrada.");
                    } else {
                        for (int i = 0; i < pessoas.size(); i++) {
                            System.out.println(i + " - " + pessoas.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o índice da pessoa para atualizar: ");
                    int indiceAtualizar = scanner.nextInt();
                    scanner.nextLine();
                    if (indiceAtualizar >= 0 && indiceAtualizar < pessoas.size()) {
                        Pessoa p = pessoas.get(indiceAtualizar);
                        System.out.print("Novo nome (" + p.getNome() + "): ");
                        p.setNome(scanner.nextLine());
                        System.out.print("Nova idade (" + p.getIdade() + "): ");
                        p.setIdade(scanner.nextInt());
                        scanner.nextLine();
                        System.out.print("Novo email (" + p.getEmail() + "): ");
                        p.setEmail(scanner.nextLine());
                        System.out.println("✅ Cadastro atualizado!");
                    } else {
                        System.out.println("⚠ Índice inválido.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o índice da pessoa para remover: ");
                    int indiceRemover = scanner.nextInt();
                    scanner.nextLine();
                    if (indiceRemover >= 0 && indiceRemover < pessoas.size()) {
                        pessoas.remove(indiceRemover);
                        System.out.println("✅ Pessoa removida.");
                    } else {
                        System.out.println("⚠ Índice inválido.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("⚠ Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
