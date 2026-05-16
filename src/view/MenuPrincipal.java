package view;

import java.util.Scanner;

/**
 * Menu principal do sistema Unipão.
 * Ponto de entrada da interface de usuário via console.
 */
public class MenuPrincipal {

    private final Scanner scanner;
    private final ClienteView    clienteView;
    private final FuncionarioView funcionarioView;
    private final FornecedorView fornecedorView;
    private final ProdutoView    produtoView;
    private final VendaView      vendaView;

    public MenuPrincipal() {
        this.scanner         = new Scanner(System.in);
        this.clienteView     = new ClienteView(scanner);
        this.funcionarioView = new FuncionarioView(scanner);
        this.fornecedorView  = new FornecedorView(scanner);
        this.produtoView     = new ProdutoView(scanner);
        this.vendaView       = new VendaView(scanner);
    }

    public void exibir() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     SISTEMA UNIPÃO — GESTÃO v2.0     ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean executando = true;
        while (executando) {
            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println("  1. Clientes");
            System.out.println("  2. Funcionários");
            System.out.println("  3. Fornecedores");
            System.out.println("  4. Produtos");
            System.out.println("  5. Vendas");
            System.out.println("  0. Sair");
            System.out.print("Escolha: ");

            String opcao = scanner.nextLine().trim();
            switch (opcao) {
                case "1" -> clienteView.exibir();
                case "2" -> funcionarioView.exibir();
                case "3" -> fornecedorView.exibir();
                case "4" -> produtoView.exibir();
                case "5" -> vendaView.exibir();
                case "0" -> {
                    System.out.println("\nEncerrando o sistema. Até logo!");
                    executando = false;
                }
                default  -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
