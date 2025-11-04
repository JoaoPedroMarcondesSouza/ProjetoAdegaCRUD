package com.adega.controle;

import com.adega.dao.UserDAO;
import com.adega.modelo.User;
import com.adega.util.HashUtil;
import com.adega.modelo.ModelException;

public class LoginControl {
    private UserDAO usuarioDAO = new UserDAO();

    // Método para autenticar o usuário
    public User autenticar(String login, String senha) {
        if (login == null || login.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            return null; 
        }
        
        String senhaHash = HashUtil.gerarHashSha256(senha);  // Gera o hash da senha
        
        try {
            
            return usuarioDAO.buscarPorLoginESenha(login, senhaHash);
        } catch (ModelException e) {
            
            System.err.println("Erro ao autenticar usuário: " + e.getMessage());
            return null;
        }
    }
    
    // Método para cadastrar um novo usuário
    public String cadastrarUsuario(User usuario) {
        if (usuario.getLogin() == null || usuario.getLogin().trim().isEmpty() || 
            usuario.getSenha() == null || usuario.getSenha().trim().isEmpty()) {
            return "Login e senha são obrigatórios para o cadastro.";
        }
        
        String senhaOriginal = usuario.getSenha();
        
        // Gera o hash da senha antes de cadastrar o usuário
        usuario.setSenha(HashUtil.gerarHashSha256(senhaOriginal));
        
        try {
            
            usuarioDAO.cadastrar(usuario);
        } catch (ModelException e) {
           
            System.err.println("Erro ao cadastrar usuário: " + e.getMessage());
            return "Erro ao cadastrar o usuário. Tente novamente.";
        }
        
        return "Usuário " + usuario.getLogin() + " cadastrado com sucesso!";
    }
}
