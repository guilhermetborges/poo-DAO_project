package db;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DB {

    private static Connection conn = null;

    private DB() {
    }

    public static Connection getConnection() {
        if (conn == null) {
            try {
                Properties props = getProperties();
                String driver = props.getProperty("dbdriver");

                if (driver != null && !driver.isBlank()) {
                    Class.forName(driver);
                }

                conn = DriverManager.getConnection(
                        props.getProperty("dburl"),
                        props.getProperty("user"),
                        props.getProperty("password"));
            } catch (IOException e) {
                throw new DBException("Erro ao carregar db.properties: " + e.getMessage());
            } catch (ClassNotFoundException e) {
                throw new DBException("Driver JDBC nao encontrado: " + e.getMessage());
            } catch (SQLException e) {
                throw new DBException("Erro ao conectar ao banco de dados: " + e.getMessage());
            }
        }
        return conn;
    }

    public static void closeConnection() {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                throw new DBException("Erro ao fechar conexao: " + e.getMessage());
            } finally {
                conn = null;
            }
        }
    }

    public static void closeStatement(Statement st) {
        if (st != null) {
            try {
                st.close();
            } catch (SQLException e) {
                throw new DBException("Erro ao fechar statement: " + e.getMessage());
            }
        }
    }

    public static void closeResultSet(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                throw new DBException("Erro ao fechar result set: " + e.getMessage());
            }
        }
    }

    public static Properties getProperties() throws IOException {
        Properties props = new Properties();
        try (FileInputStream fs = new FileInputStream("db.properties")) {
            props.load(fs);
        }
        return props;
    }
}
