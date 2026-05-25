package br.com.agenda.factory;

import java.sql.Connection;
import java.sql.DriverManager;

// Conexão do BD
public class ConnectionFactory {

    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    // Caminho do BD
    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/agenda";

    // Conexão
    public static Connection createConnectionToMySQL() throws Exception {
        // Faz com que a classe seja carregada pela JVM
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Cria a conexão com o BD
        Connection connection = DriverManager.getConnection(DATABASE_URL, USERNAME, PASSWORD);

        return connection;
    }

    public static void main(String[] args) throws Exception {
        // Recupera uma conexão com o BD
        Connection conn = createConnectionToMySQL();

        // Testar se a conexão é null
        if(conn != null){
            System.out.println("Conexão efetuada com sucesso!");
            conn.close();
        }
    }

}
