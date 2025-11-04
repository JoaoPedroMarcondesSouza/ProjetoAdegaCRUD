package com.adega.controle;

import com.adega.dao.WineDAO;
import com.adega.modelo.Wine;
import com.adega.modelo.ModelException;

import java.util.List;

public class WineControl {
    private WineDAO vinhoDAO = new WineDAO();

    // Método para salvar (cadastrar ou atualizar) o vinho
    public String salvar(Wine vinho) {
        // Validação dos campos obrigatórios
        if (vinho.getNome() == null || vinho.getNome().trim().isEmpty()) {
            return "O nome do vinho é obrigatório.";
        }
        if (vinho.getSafra() == null || vinho.getSafra().trim().isEmpty()) {
            return "A safra do vinho é obrigatória.";
        }
        if (vinho.getPrecoGarrafa() <= 0) {
            return "O preço da garrafa deve ser maior que zero.";
        }
        if (vinho.getEstoqueGarrafas() < 0) {
            return "O estoque de garrafas não pode ser negativo.";
        }
        if (vinho.getUsuarioCadastro() == null || vinho.getUsuarioCadastro().getIdUsuario() == 0) {
            return "Erro de sistema: Usuário logado não identificado para o cadastro.";
        }

       
        try {
            if (vinho.getIdVinho() == 0) { 
                vinhoDAO.cadastrar(vinho);
                return "Vinho cadastrado com sucesso!";
            } else { 
                vinhoDAO.atualizar(vinho);
                return "Vinho atualizado com sucesso!";
            }
        } catch (ModelException e) {
            
            System.err.println("Erro ao salvar vinho: " + e.getMessage());
            return "Erro ao salvar o vinho. Tente novamente.";
        }
    }

    // Método para listar todos os vinhos
    public List<Wine> listarVinhos() {
        try {
            return vinhoDAO.listarTodos();
        } catch (ModelException e) {
            System.err.println("Erro ao listar vinhos: " + e.getMessage());
            return null;  // Retorna null em caso de erro
        }
    }
    
   
    public Wine buscarVinhoPorId(int idVinho) {
        if (idVinho <= 0) {
            return null; 
        }
        
        try {
            return vinhoDAO.buscarPorId(idVinho);
        } catch (ModelException e) {
            System.err.println("Erro ao buscar vinho por ID: " + e.getMessage());
            return null;  
        }
    }

    // Método para excluir um vinho
    public String excluirVinho(int idVinho) {
        if (idVinho <= 0) {
            return "ID inválido para exclusão.";
        }

        try {
            Wine vinho = vinhoDAO.buscarPorId(idVinho);
            if (vinho == null) {
                return "Vinho não encontrado para exclusão.";
            }

           
            vinhoDAO.excluir(idVinho);
            return "Vinho excluído com sucesso!";
        } catch (ModelException e) {
            System.err.println("Erro ao excluir vinho: " + e.getMessage());
            return "Erro ao excluir o vinho. Tente novamente.";
        }
    }
}
