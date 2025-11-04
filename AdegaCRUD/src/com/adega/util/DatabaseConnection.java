package com.adega.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import com.adega.modelo.ModelException;

public class DatabaseConnection {
    
    // Driver do MySQL
    private static final String DRIVER_NAME = "com.mysql.cj.jdbc.Driver";

    // URL de conexão com configurações necessárias
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/adega";

    // Usuário e senha do banco
    private static final String USER = "root";
    private static final String PW = ""; 

    public static Connection getConnection() throws ModelException {
        try {
           
            Class.forName(DRIVER_NAME);

            
            return DriverManager.getConnection(DB_URL, USER, PW);

        } catch (ClassNotFoundException e) {
            throw new ModelException("Driver JDBC não encontrado.", e);
        } catch (SQLException e) {
            throw new ModelException("Erro ao estabelecer conexão com o banco de dados.", e);
        }
    }
}
