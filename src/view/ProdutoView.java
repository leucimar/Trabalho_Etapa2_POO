package view;

import controller.ProdutoController;
import model.Produto;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class ProdutoView {

    private final Scanner           scanner;
    private final ProdutoController controller = new ProdutoController();

    public ProdutoView(Scanner scanner) { this.scanner = scanner; }

    public void exibir() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- PRODUTOS ---");
            System.out.println("  1. Cadastrar produto");
            System.out.println("  2. Listar todos");
            System.out.println("  3. Buscar por ID");
            System.out.println("  4. Listar por categoria");
            System.out.println("  5. Atualizar preço");
            System.out.println("  6. Repor estoque");
            System.out.println("  7. Remover produto");
            System.out.println("  0. Voltar");
            System.out.print("Escolha: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> cadastrar();
                case "2" -> listar();
                case "3" -> buscarPorId();
                case "4" -> listarPorCategoria();
                case "5" -> atualizarPreco();
                case "6" -> reporEstoque();
                case "7" -> deletar();
                case "0" -> voltar = true;
                default  -> System.out.println("Opção inválida.");
            }
        }
    }

    private void cadastrar() {
        try {
            System.out.print("Nome: ");       String nome  = scanner.nextLine();
            System.out.print("Preço: R$ ");   double preco = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Estoque: ");    int est      = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Categoria: ");  String cat   = scanner.nextLine();
            controller.cadastrar(nome, preco, est, cat);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listar() {
        try {
            List<Produto> lista = controller.listarTodos();
            if (lista.isEmpty()) { System.out.println("Nenhum produto cadastrado."); return; }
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
                () -> System.out.println("Produto não encontrado.")
            );
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarPorCategoria() {
        try {
            System.out.print("Categoria: ");
            String cat = scanner.nextLine().trim();
            List<Produto> lista = controller.listarPorCategoria(cat);
            if (lista.isEmpty()) { System.out.println("Nenhum produto nessa categoria."); return; }
            lista.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void atualizarPreco() {
        try {
            System.out.print("ID do produto: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Novo preço: R$ ");
            double preco = Double.parseDouble(scanner.nextLine().trim());
            controller.atualizarPreco(id, preco);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void reporEstoque() {
        try {
            System.out.print("ID do produto: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Quantidade a repor: ");
            int qtd = Integer.parseInt(scanner.nextLine().trim());
            controller.reporEstoque(id, qtd);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void deletar() {
        try {
            System.out.print("ID do produto a remover: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            controller.deletar(id);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
