package com.mycompany.taskmanager.service;

import com.mycompany.taskmanager.interfaces.Listavel;
import com.mycompany.taskmanager.model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TarefaService implements Listavel{
    private final List<Tarefa> tarefas;

    public TarefaService() {
        this.tarefas = new ArrayList<>();
    }

    public List<Tarefa> getTarefas() {
        return tarefas;
    }

    public void adicionarTarefa(Tarefa tarefa){
        tarefas.add(tarefa);
    }
    
    public void removerTarefa(Tarefa tarefa){
        tarefas.remove(tarefa);
    }
    
    public void atualizarTarefa(Tarefa tarefa){
        tarefa.setConcluida(!tarefa.isConcluida());
    }
    
    public List<Tarefa> pesquisar(String pesquisa){
        List<Tarefa> tarefasEncontradas = new ArrayList<>();
        for(Tarefa tarefa: tarefas){
            if(tarefa.getTitulo().toLowerCase().contains(pesquisa) || tarefa.getConteudo().toLowerCase().contains(pesquisa)){
                tarefasEncontradas.add(tarefa);
            }
        }
        return tarefasEncontradas;
    }
    
    @Override
    public void listarTarefas(){
        for(Tarefa tarefa: tarefas){
            System.out.println("- " + tarefa.getTitulo() + "\n'" + tarefa.getConteudo() + "'" + "\n" + 
                (tarefa.isConcluida() ? "- Estado: Concluída!\n" : "- Estado: Não Concluída!\n"));
        }
    }
    
    @Override
    public void listarConcluidas(){
        for(Tarefa tarefa: tarefas){
            if(tarefa.isConcluida()){
                System.out.println("- " + tarefa.getTitulo() + "\n'" + tarefa.getConteudo() + "'\n");            }
        }
    }
    
    @Override
    public void listarNaoConcluidas(){
        for(Tarefa tarefa: tarefas){
            if(!tarefa.isConcluida()){
                System.out.println("- " + tarefa.getTitulo() + "\n'" + tarefa.getConteudo() + "'\n");            }
        }
    }
}
