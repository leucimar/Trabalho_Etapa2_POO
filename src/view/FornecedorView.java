package view;

import controller.FornecedorController;
import model.Fornecedor;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class FornecedorView {

    private final Scanner              scanner;
    private final FornecedorController controller = new FornecedorController();

    public FornecedorView(Scanner scanner) { this.scanner = scanner; }

    public void exibir() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- FORNECEDORES ---");
            System.out.println("  1. Cadastrar fornecedor");
            System.out.println("  2. Listar todos");
            System.out.println("  3. Buscar por ID");
            System.out.println("  4. Atualizar dados");
            System.out.println("  5. Remover fornecedor");
            System.out.println("  0. Voltar");
            System.out.print("Escolha: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> cadastrar();
                case "2" -> listar();
                case "3" -> buscarPorId();
                case "4" -> atualizar();
                case "5" -> deletar();
                case "0" -> voltar = true;
                default  -> System.out.println("Opção inválida.");
            }
        }
    }

    private void cadastrar() {
        try {
            System.out.print("Nome da empresa: "); String nome = scanner.nextLine();
            System.out.print("CNPJ: ");            String cnpj = scanner.nextLine();
            System.out.print("Telefone: ");        String tel  = scanner.nextLine();
            System.out.print("Tipo de produto: "); String tipo = scanner.nextLine();
            controller.cadastrar(nome, cnpj, tel, tipo);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listar() {
        try {
            List<Fornecedor> lista = controller.listarTodos();
            if (lista.isEmpty()) { System.out.println("Nenhum fornecedor cadastrado."); return; }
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
                () -> System.out.println("Fornecedor não encontrado.")
            );
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void atualizar() {
        try {
            System.out.print("ID do fornecedor: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Novo nome: ");         String nome = scanner.nextLine();
            System.out.print("Novo telefone: ");     String tel  = scanner.nextLine();
            System.out.print("Novo tipo produto: "); String tipo = scanner.nextLine();
            controller.atualizar(id, nome, tel, tipo);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void deletar() {
        try {
            System.out.print("ID do fornecedor a remover: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            controller.deletar(id);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
