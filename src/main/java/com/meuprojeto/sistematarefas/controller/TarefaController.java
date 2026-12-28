package com.meuprojeto.sistematarefas.controller;
import com.meuprojeto.sistematarefas.model.Tarefa;
import java.util.ArrayList;

public class TarefaController {
    private ArrayList<Tarefa> tarefas = new ArrayList<>();
    
    private int proximold = 1;
    
    public void cadastrar(String descricao) {
        Tarefa tarefa = new Tarefa(proximold, descricao);
        
        tarefas.add(tarefa);
        
        proximold++;
    }
    
public ArrayList<Tarefa> listar() {
    return tarefas;
}

public void excluir(int id) {
    
    for (int i = 0; i < tarefas.size(); i++){
        if (tarefas.get(i).getId() == id){
            tarefas.remove(i);
            break;
        }
    }
}

public void concluir(int id) {
    for (Tarefa tarefa : tarefas) {
        if (tarefa.getId() == id) {
            tarefa.setStatus("Concluída");
        }
    }
  }
public void editar(int id, String novaDescricao) {
    for (Tarefa tarefa : tarefas) {
        if (tarefa.getId() == id) {
            tarefa.setDescricao(novaDescricao);
        }
    }
  }
}
