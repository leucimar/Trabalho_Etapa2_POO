package view;

import controller.FuncionarioController;
import model.Funcionario;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * View responsável pela interface de usuário (console) para Funcionários.
 */
public class FuncionarioView {

    private final Scanner               scanner;
    private final FuncionarioController controller = new FuncionarioController();

    public FuncionarioView(Scanner scanner) { this.scanner = scanner; }

    public void exibir() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- FUNCIONÁRIOS ---");
            System.out.println("  1. Cadastrar funcionário");
            System.out.println("  2. Listar todos");
            System.out.println("  3. Buscar por ID");
            System.out.println("  4. Reajustar salário");
            System.out.println("  5. Atualizar dados");
            System.out.println("  6. Remover funcionário");
            System.out.println("  0. Voltar");
            System.out.print("Escolha: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> cadastrar();
                case "2" -> listar();
                case "3" -> buscarPorId();
                case "4" -> reajustarSalario();
                case "5" -> atualizar();
                case "6" -> deletar();
                case "0" -> voltar = true;
                default  -> System.out.println("Opção inválida.");
            }
        }
    }

    private void cadastrar() {
        try {
            System.out.print("Nome: ");       String nome    = scanner.nextLine();
            System.out.print("CPF: ");        String cpf     = scanner.nextLine();
            System.out.print("Telefone: ");   String tel     = scanner.nextLine();
            System.out.print("Cargo: ");      String cargo   = scanner.nextLine();
            System.out.print("Salário: R$ "); double salario = Double.parseDouble(scanner.nextLine().trim());
            controller.cadastrar(nome, cpf, tel, cargo, salario);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listar() {
        try {
            List<Funcionario> lista = controller.listarTodos();
            if (lista.isEmpty()) { System.out.println("Nenhum funcionário cadastrado."); return; }
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void buscarPorId() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            controller.buscarPorId(id).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Funcionário não encontrado.")
            );
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void reajustarSalario() {
        try {
            System.out.print("ID do funcionário: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Novo salário: R$ ");
            double sal = Double.parseDouble(scanner.nextLine().trim());
            controller.reajustarSalario(id, sal);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void atualizar() {
        try {
            System.out.print("ID do funcionário: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Novo nome: ");     String nome  = scanner.nextLine();
            System.out.print("Novo telefone: "); String tel   = scanner.nextLine();
            System.out.print("Novo cargo: ");    String cargo = scanner.nextLine();
            controller.atualizar(id, nome, tel, cargo);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void deletar() {
        try {
            System.out.print("ID do funcionário a remover: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            controller.deletar(id);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
