package view;

import controller.ClienteController;
import model.Cliente;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * View responsável pela interface de usuário (console) para Clientes.
 */
public class ClienteView {

    private final Scanner           scanner;
    private final ClienteController controller = new ClienteController();

    public ClienteView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void exibir() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("  1. Cadastrar cliente");
            System.out.println("  2. Listar todos");
            System.out.println("  3. Buscar por ID");
            System.out.println("  4. Buscar por CPF");
            System.out.println("  5. Atualizar cliente");
            System.out.println("  6. Remover cliente");
            System.out.println("  0. Voltar");
            System.out.print("Escolha: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> cadastrar();
                case "2" -> listar();
                case "3" -> buscarPorId();
                case "4" -> buscarPorCpf();
                case "5" -> atualizar();
                case "6" -> deletar();
                case "0" -> voltar = true;
                default  -> System.out.println("Opção inválida.");
            }
        }
    }

    private void cadastrar() {
        try {
            System.out.print("Nome: ");       String nome = scanner.nextLine();
            System.out.print("CPF: ");        String cpf  = scanner.nextLine();
            System.out.print("Telefone: ");   String tel  = scanner.nextLine();
            System.out.print("Endereço: ");   String end  = scanner.nextLine();
            controller.cadastrar(nome, cpf, tel, end);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listar() {
        try {
            List<Cliente> lista = controller.listarTodos();
            if (lista.isEmpty()) { System.out.println("Nenhum cliente cadastrado."); return; }
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
    }

    private void buscarPorId() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            controller.buscarPorId(id).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Cliente não encontrado.")
            );
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void buscarPorCpf() {
        try {
            System.out.print("CPF: ");
            String cpf = scanner.nextLine().trim();
            controller.buscarPorCpf(cpf).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Cliente não encontrado.")
            );
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void atualizar() {
        try {
            System.out.print("ID do cliente a atualizar: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Novo nome: ");     String nome = scanner.nextLine();
            System.out.print("Novo telefone: "); String tel  = scanner.nextLine();
            System.out.print("Novo endereço: "); String end  = scanner.nextLine();
            controller.atualizar(id, nome, tel, end);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void deletar() {
        try {
            System.out.print("ID do cliente a remover: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            controller.deletar(id);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
