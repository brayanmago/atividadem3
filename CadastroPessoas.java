import java.util.ArrayList;
import java.util.Scanner;

class Pessoa {
    int codigo;
    String nome;
    double salario;

    Pessoa(int codigo, String nome, double salario) {
        this.codigo = codigo;
        this.nome = nome;
        this.salario = salario;
    }

    void mostrarInfo() {
        System.out.println("Codigo: " + codigo + ", Nome: " + nome + ", Salario: " + salario);
        if (salario >= 5000) {
            System.out.println("Faixa salarial: alta");
        } else {
            System.out.println("Faixa salarial: baixa");
        }
    }
}

public class CadastroPessoas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Pessoa> listaPessoas = new ArrayList<>();
        double[] arraySalarios = new double[100];
        int totalPessoas = 0;
 
        int opcao;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar pessoa");
            System.out.println("2 - Listar pessoas");
            System.out.println("3 - Buscar pessoa por nome");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    int codigo = totalPessoas + 1;
                    System.out.print("Nome: ");
                    String nome = entrada.nextLine();
                    System.out.print("Salario: ");
                    double salario = entrada.nextDouble();
                    entrada.nextLine();
                    listaPessoas.add(new Pessoa(codigo, nome, salario));
                    arraySalarios[totalPessoas] = salario;
                    totalPessoas++;
                    System.out.println("Pessoa cadastrada com sucesso!");
                    break;

                 case 2:
                    System.out.println("\n--- Lista de Pessoas ---");
                    for (Pessoa p : listaPessoas) {
                        p.mostrarInfo();
                        System.out.println("-------------------");
                    }
                    break;

                case 3:
                    System.out.print("Digite o nome para buscar: ");
                    String busca = entrada.nextLine();
                    boolean encontrado = false;
                    for (Pessoa p : listaPessoas) {
                        if (p.nome.equalsIgnoreCase(busca)) {
                            p.mostrarInfo();
                            encontrado = true;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Pessoa não encontrada.");
                    }
                    break;

                case 4:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 4);

        entrada.close();
    }
}