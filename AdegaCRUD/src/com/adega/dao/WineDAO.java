package com.adega.dao;

import com.adega.modelo.User;
import com.adega.modelo.Wine;
import com.adega.util.DatabaseConnection;
import com.adega.modelo.ModelException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WineDAO {

    private UserDAO usuarioDAO = new UserDAO();

    // Método para cadastrar um vinho
    public void cadastrar(Wine vinho) throws ModelException {
        String sql = "INSERT INTO Vinho (nome, safra, precoGarrafa, estoqueGarrafas, idUsuarioCadastro) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, vinho.getNome());
            stmt.setString(2, vinho.getSafra());
            stmt.setDouble(3, vinho.getPrecoGarrafa());
            stmt.setDouble(4, vinho.getEstoqueGarrafas());

            if (vinho.getUsuarioCadastro() != null) {
                stmt.setInt(5, vinho.getUsuarioCadastro().getIdUsuario());
            } else {
                stmt.setNull(5, Types.INTEGER);  // Para o caso de ser null
            }

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    vinho.setIdVinho(rs.getInt(1));  // Recupera o ID gerado
                }
            }

        } catch (SQLException e) {
            throw new ModelException("Erro ao cadastrar vinho. Verifique os dados e tente novamente.", e);
        }
    }

    // Método para criar um objeto Vinho a partir de um ResultSet
    private Wine criarVinho(ResultSet rs) throws SQLException, ModelException {
        Wine vinho = new Wine();
        vinho.setIdVinho(rs.getInt("idVinho"));
        vinho.setNome(rs.getString("nome"));
        vinho.setSafra(rs.getString("safra"));
        vinho.setPrecoGarrafa(rs.getDouble("precoGarrafa"));
        vinho.setEstoqueGarrafas(rs.getDouble("estoqueGarrafas"));

        int idUsuario = rs.getInt("idUsuarioCadastro");
        if (!rs.wasNull()) {
            User usuario = usuarioDAO.buscarPorId(idUsuario);
            vinho.setUsuarioCadastro(usuario);
        }

        return vinho;
    }

    // Método para listar todos os vinhos
    public List<Wine> listarTodos() throws ModelException {
        List<Wine> vinhos = new ArrayList<>();
        String sql = "SELECT * FROM Vinho";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                vinhos.add(criarVinho(rs));  // Adiciona cada vinho encontrado
            }

        } catch (SQLException e) {
            throw new ModelException("Erro ao listar vinhos. Não foi possível recuperar a lista.", e);
        }

        return vinhos;
    }

    
    public Wine buscarPorId(int idVinho) throws ModelException {
        Wine vinho = null;
        String sql = "SELECT * FROM Vinho WHERE idVinho = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idVinho);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    vinho = criarVinho(rs);  
                }
            }

        } catch (SQLException e) {
            throw new ModelException("Erro ao buscar vinho por ID. Verifique se o ID está correto.", e);
        }

        return vinho;
    }

    
    public void atualizar(Wine vinho) throws ModelException {
        String sql = "UPDATE Vinho SET nome = ?, safra = ?, precoGarrafa = ?, estoqueGarrafas = ?, idUsuarioCadastro = ? WHERE idVinho = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, vinho.getNome());
            stmt.setString(2, vinho.getSafra());
            stmt.setDouble(3, vinho.getPrecoGarrafa());
            stmt.setDouble(4, vinho.getEstoqueGarrafas());

            if (vinho.getUsuarioCadastro() != null) {
                stmt.setInt(5, vinho.getUsuarioCadastro().getIdUsuario());
            } else {
                stmt.setNull(5, Types.INTEGER);  
            }

            stmt.setInt(6, vinho.getIdVinho());
            stmt.executeUpdate();  

        } catch (SQLException e) {
            throw new ModelException("Erro ao atualizar vinho. Verifique os dados e tente novamente.", e);
        }
    }

    // Método para excluir um vinho por ID
    public void excluir(int idVinho) throws ModelException {
        String sql = "DELETE FROM Vinho WHERE idVinho = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idVinho);
            stmt.executeUpdate();  // Exclui o vinho pelo ID

        } catch (SQLException e) {
            throw new ModelException("Erro ao excluir vinho. Verifique se o ID está correto.", e);
        }
    }
}
