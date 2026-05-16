package view;

import controller.VendaController;
import model.Venda;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * View responsável pela interface de usuário (console) para Vendas.
 */
public class VendaView {

    private final Scanner         scanner;
    private final VendaController controller = new VendaController();

    public VendaView(Scanner scanner) { this.scanner = scanner; }

    public void exibir() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- VENDAS ---");
            System.out.println("  1. Nova venda (Dinheiro)");
            System.out.println("  2. Nova venda (Cartão de Crédito)");
            System.out.println("  3. Nova venda (Pix)");
            System.out.println("  4. Listar todas as vendas");
            System.out.println("  5. Buscar venda por ID");
            System.out.println("  6. Listar vendas por funcionário");
            System.out.println("  0. Voltar");
            System.out.print("Escolha: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> novaVendaDinheiro();
                case "2" -> novaVendaCartao();
                case "3" -> novaVendaPix();
                case "4" -> listarTodas();
                case "5" -> buscarPorId();
                case "6" -> listarPorFuncionario();
                case "0" -> voltar = true;
                default  -> System.out.println("Opção inválida.");
            }
        }
    }

    private void novaVendaDinheiro() {
        try {
            Integer idCliente  = lerIdCliente();
            int idFuncionario  = lerIdFuncionario();
            var resultado      = lerItens();

            System.out.print("Valor pago em dinheiro: R$ ");
            double valorPago = Double.parseDouble(scanner.nextLine().trim());

            controller.realizarVendaDinheiro(idCliente, idFuncionario,
                resultado[0], resultado[1], valorPago);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void novaVendaCartao() {
        try {
            Integer idCliente = lerIdCliente();
            int idFuncionario = lerIdFuncionario();
            var resultado     = lerItens();

            System.out.print("Últimos 4 dígitos do cartão: ");
            String digitos = scanner.nextLine().trim();
            System.out.print("Número de parcelas: ");
            int parcelas = Integer.parseInt(scanner.nextLine().trim());

            controller.realizarVendaCartao(idCliente, idFuncionario,
                resultado[0], resultado[1], digitos, parcelas);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void novaVendaPix() {
        try {
            Integer idCliente = lerIdCliente();
            int idFuncionario = lerIdFuncionario();
            var resultado     = lerItens();

            System.out.print("Chave Pix do cliente: ");
            String chave = scanner.nextLine().trim();

            controller.realizarVendaPix(idCliente, idFuncionario,
                resultado[0], resultado[1], chave);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarTodas() {
        try {
            List<Venda> lista = controller.listarTodas();
            if (lista.isEmpty()) { System.out.println("Nenhuma venda registrada."); return; }
            for (Venda v : lista) {
                System.out.printf("Venda #%d | Data: %s | Funcionário: %s | Cliente: %s | Total: R$ %.2f | Status: %s%n",
                    v.getId(), v.getDataVenda(),
                    v.getFuncionario().getNome(),
                    v.getCliente() != null ? v.getCliente().getNome() : "Consumidor Final",
                    v.calcularTotal(),
                    v.getStatusPagamento());
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void buscarPorId() {
        try {
            System.out.print("ID da venda: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            controller.buscarPorId(id).ifPresentOrElse(
                v -> {
                    System.out.println("Venda #" + v.getId() + " | Data: " + v.getDataVenda());
                    System.out.println("Funcionário: " + v.getFuncionario().getNome());
                    System.out.println("Cliente: " + (v.getCliente() != null ? v.getCliente().getNome() : "Consumidor Final"));
                    System.out.println("Itens:");
                    v.getItens().forEach(System.out::println);
                    System.out.printf("TOTAL: R$ %.2f | Status: %s%n", v.calcularTotal(), v.getStatusPagamento());
                },
                () -> System.out.println("Venda não encontrada.")
            );
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarPorFuncionario() {
        try {
            System.out.print("ID do funcionário: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            List<Venda> lista = controller.listarPorFuncionario(id);
            if (lista.isEmpty()) { System.out.println("Nenhuma venda encontrada."); return; }
            lista.forEach(v -> System.out.printf(
                "Venda #%d | %s | R$ %.2f | %s%n",
                v.getId(), v.getDataVenda(), v.calcularTotal(), v.getStatusPagamento()));
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // --------------------------------------------------------
    // Helpers de leitura
    // --------------------------------------------------------
    private Integer lerIdCliente() {
        System.out.print("ID do cliente (Enter para Consumidor Final): ");
        String entrada = scanner.nextLine().trim();
        return entrada.isEmpty() ? null : Integer.parseInt(entrada);
    }

    private int lerIdFuncionario() {
        System.out.print("ID do funcionário: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    /**
     * Retorna um array de duas listas: [idsProdutos, quantidades].
     */
    @SuppressWarnings("unchecked")
    private List<Integer>[] lerItens() {
        List<Integer> idsProdutos = new ArrayList<>();
        List<Integer> quantidades = new ArrayList<>();

        System.out.println("Adicione os itens (Enter sem ID para finalizar):");
        while (true) {
            System.out.print("  ID do produto: ");
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) break;
            System.out.print("  Quantidade: ");
            int qtd = Integer.parseInt(scanner.nextLine().trim());
            idsProdutos.add(Integer.parseInt(entrada));
            quantidades.add(qtd);
        }
        return new List[]{idsProdutos, quantidades};
    }
}
