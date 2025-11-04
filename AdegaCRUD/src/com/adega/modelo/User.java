package com.adega.modelo;

public class User {
    
    private int idUsuario;
    private String login;
    private String senha;
    private String nome;

    
    public User() {}

    
    public User(int idUsuario, String login, String senha, String nome) {
        this.idUsuario = idUsuario;
        this.login = login;
        this.senha = senha;
        this.nome = nome;
    }

   
    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    
    @Override
    public String toString() {
        return "Usuario{idUsuario=" + idUsuario + ", login='" + login + "', nome='" + nome + "'}";
    }
}
