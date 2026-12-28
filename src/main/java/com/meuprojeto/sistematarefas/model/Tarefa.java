package com.meuprojeto.sistematarefas.model;


public class Tarefa {
    private int id;
    private String descricao;
    private String status;
    
    public Tarefa(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
        this.status = "Pendente";
    }
    
    public int getId() {
        return id;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
        
    public void setStatus(String status) {
        this.status = status;
    }
  }
