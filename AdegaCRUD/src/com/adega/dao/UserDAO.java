package com.adega.dao;

import com.adega.modelo.User;
import com.adega.util.DatabaseConnection;
import com.adega.modelo.ModelException;

import java.sql.*;

public class UserDAO {

    // Método para cadastrar um usuário
    public void cadastrar(User usuario) throws ModelException {
        String sql = "INSERT INTO Usuario (login, senha, nome) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, usuario.getLogin());
            stmt.setString(2, usuario.getSenha());
            stmt.setString(3, usuario.getNome());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    usuario.setIdUsuario(rs.getInt(1));  
                }
            }

        } catch (SQLException e) {
            
            throw new ModelException("Erro ao cadastrar usuário: " + e.getMessage(), e);
        }
    }

    
    public User buscarPorLoginESenha(String login, String senha) throws ModelException {
        String sql = "SELECT * FROM Usuario WHERE login = ? AND senha = ?";
        User usuario = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new User();
                    usuario.setIdUsuario(rs.getInt("idUsuario"));
                    usuario.setLogin(rs.getString("login"));
                    usuario.setSenha(rs.getString("senha"));
                    usuario.setNome(rs.getString("nome"));
                }
            }

        } catch (SQLException e) {
           
            throw new ModelException("Erro ao buscar usuário por login e senha: " + e.getMessage(), e);
        }

        return usuario;
    }

  
    public User buscarPorId(int idUsuario) throws ModelException {
        String sql = "SELECT * FROM Usuario WHERE idUsuario = ?";
        User usuario = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new User();
                    usuario.setIdUsuario(rs.getInt("idUsuario"));
                    usuario.setLogin(rs.getString("login"));
                    usuario.setSenha(rs.getString("senha"));
                    usuario.setNome(rs.getString("nome"));
                }
            }

        } catch (SQLException e) {
           
            throw new ModelException("Erro ao buscar usuário por ID: " + e.getMessage(), e);
        }

        return usuario;
    }
}
