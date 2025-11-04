package com.adega.modelo;

public class Wine {

    private int idVinho;
    private String nome;
    private String safra;
    private double precoGarrafa;
    private double estoqueGarrafas;
    private User usuarioCadastro;  

   
    public Wine() {}

   
    public Wine(int idVinho, String nome, String safra, double precoGarrafa, double estoqueGarrafas, User usuarioCadastro) {
        this.idVinho = idVinho;
        this.nome = nome;
        this.safra = safra;
        this.precoGarrafa = precoGarrafa;
        this.estoqueGarrafas = estoqueGarrafas;
        this.usuarioCadastro = usuarioCadastro;
    }

  
    public int getIdVinho() {
        return idVinho;
    }

    public void setIdVinho(int idVinho) {
        this.idVinho = idVinho;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSafra() {
        return safra;
    }

    public void setSafra(String safra) {
        this.safra = safra;
    }

    public double getPrecoGarrafa() {
        return precoGarrafa;
    }

    public void setPrecoGarrafa(double precoGarrafa) {
        this.precoGarrafa = precoGarrafa;
    }

    public double getEstoqueGarrafas() {
        return estoqueGarrafas;
    }

    public void setEstoqueGarrafas(double estoqueGarrafas) {
        this.estoqueGarrafas = estoqueGarrafas;
    }

    public User getUsuarioCadastro() {
        return usuarioCadastro;
    }

    public void setUsuarioCadastro(User usuarioCadastro) {
        this.usuarioCadastro = usuarioCadastro;
    }

   
    @Override
    public String toString() {
        return "Vinho{idVinho=" + idVinho + ", nome='" + nome + "', safra='" + safra + "', precoGarrafa=" + precoGarrafa + ", estoqueGarrafas=" + estoqueGarrafas + ", usuarioCadastro=" + usuarioCadastro + "}";
    }
}
