package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitária responsável por fornecer e fechar a conexão com o MySQL.
 * Utiliza o padrão Singleton para manter uma única conexão ativa por sessão.
 */
public class ConexaoDB {

    private static final String URL      = "jdbc:mysql://localhost:3306/unipao?useSSL=false&serverTimezone=America/Sao_Paulo&allowPublicKeyRetrieval=true";
    private static final String USUARIO  = "root";
    private static final String SENHA    = "";   // padrão XAMPP — altere se necessário

    private static Connection conexao;

    private ConexaoDB() {}

    /**
     * Retorna a conexão ativa, abrindo uma nova caso não exista.
     */
    public static Connection getConexao() throws SQLException {
        if (conexao == null || conexao.isClosed()) {
            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
        }
        return conexao;
    }

    /**
     * Fecha a conexão com o banco, se estiver aberta.
     */
    public static void fecharConexao() {
        if (conexao != null) {
            try {
                if (!conexao.isClosed()) {
                    conexao.close();
                }
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}
