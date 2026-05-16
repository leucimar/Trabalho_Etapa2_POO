import db.ConexaoDB;
import view.MenuPrincipal;

/**
 * Ponto de entrada do sistema Unipão — Etapa 2.
 *
 * Responsabilidades:
 *  - Verificar a conexão com o banco de dados
 *  - Iniciar o menu principal
 *  - Garantir que a conexão seja fechada ao encerrar
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Iniciando conexão com o banco de dados...");
        try {
            // Testa a conexão antes de abrir o menu
            ConexaoDB.getConexao();
            System.out.println("Conexão estabelecida com sucesso!\n");

            MenuPrincipal menu = new MenuPrincipal();
            menu.exibir();

        } catch (Exception e) {
            System.err.println("=================================================");
            System.err.println("ERRO FATAL: Não foi possível conectar ao banco.");
            System.err.println("Verifique se o XAMPP está rodando e se o banco");
            System.err.println("'unipao' foi criado corretamente.");
            System.err.println("Detalhe: " + e.getMessage());
            System.err.println("=================================================");
        } finally {
            ConexaoDB.fecharConexao();
        }
    }
}
