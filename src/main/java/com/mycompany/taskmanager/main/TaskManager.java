package com.mycompany.taskmanager.main;

import com.mycompany.taskmanager.exceptions.NenhumaTarefaEncontradaException;
import com.mycompany.taskmanager.model.Tarefa;
import com.mycompany.taskmanager.service.TarefaService;
import java.util.List;
import java.util.Scanner;

public class TaskManager {

    public static void main(String[] args){
        boolean sistemaExecucao = true;
        Scanner leitorInput = new Scanner(System.in);
        TarefaService servico = new TarefaService();
        
        System.out.println("Task Manager em execução\n");
        
        while(sistemaExecucao){  
            System.out.println("Digite 1 para criar tarefa");
            System.out.println("Digite 2 para listar tarefas");
            System.out.println("Digite 3 para concluir tarefa");
            System.out.println("Digite 4 para remover tarefa");
            System.out.println("Digite 5 para fechar a aplicação");

            int num = leitorInput.nextInt();
            leitorInput.nextLine();
            switch(num){
                case 1:
                    try {
                        System.out.println("Digite um título para a tarefa:");
                        String titulo = leitorInput.nextLine();

                        System.out.println("Digite o conteúdo da tarefa:");
                        String conteudo = leitorInput.nextLine();

                        Tarefa tarefa = new Tarefa(titulo, conteudo);
                        servico.adicionarTarefa(tarefa);

                        System.out.println("Tarefa criada com sucesso!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro ao criar tarefa: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Quais tarefas deseja listar?");
                    System.out.println("Digite 1 para listar todas as tarefas");
                    System.out.println("Digite 2 para listar as tarefas concluídas");
                    System.out.println("Digite 3 para listar as tarefas não Concluídas");

                    int casoListas = leitorInput.nextInt();
                    switch (casoListas){
                        case 1:
                            System.out.println("Todas as tarefas:");
                            servico.listarTarefas();
                            break;
                        case 2:
                            System.out.println("Tarefas concluídas:");
                            servico.listarConcluidas();
                            break;
                        case 3:
                            System.out.println("Tarefas não concluídas:");
                            servico.listarNaoConcluidas();
                            break;
                        default:
                        System.out.println("Opção inválida!");
                    }
                    break;
                case 3:
                    try {
                        System.out.println("Pesquise a tarefa por título ou conteúdo:");
                        String pesquisa = leitorInput.nextLine();

                        List<Tarefa> encontradas = servico.pesquisar(pesquisa);

                        if (encontradas.isEmpty()) {
                            throw new NenhumaTarefaEncontradaException("Nenhuma tarefa encontrada");
                        }

                        for (int i = 0; i < encontradas.size(); i++) {
                            Tarefa t = encontradas.get(i);
                            System.out.println(i + " - " + t.getTitulo() + (t.isConcluida() ? " Concluída" : " Não concluída"));
                        }
                        System.out.println();

                        System.out.println("Digite o número da tarefa:");
                        int indice = leitorInput.nextInt();
                        leitorInput.nextLine();

                        if (indice >= 0 && indice < encontradas.size()) {
                            servico.atualizarTarefa(encontradas.get(indice));
                            System.out.println("Tarefa atualizada!\n");
                        } else {
                            System.out.println("Índice inválido!\n");
                        }
                    } catch (NenhumaTarefaEncontradaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        System.out.println("Pesquise a tarefa por título ou conteúdo:");
                        String pesquisa = leitorInput.nextLine();

                        List<Tarefa> encontradas = servico.pesquisar(pesquisa);

                        if (encontradas.isEmpty()) {
                            throw new NenhumaTarefaEncontradaException("Nenhuma tarefa encontrada");
                        }

                        for (int i = 0; i < encontradas.size(); i++) {
                            System.out.println(i + " - " + encontradas.get(i).getTitulo());
                        }
                        System.out.println();

                        System.out.println("Digite o número da tarefa:");
                        int indice = leitorInput.nextInt();
                        leitorInput.nextLine();

                        if (indice >= 0 && indice < encontradas.size()) {
                            servico.removerTarefa(encontradas.get(indice));
                            System.out.println("Tarefa removida!\n");
                        } else {
                            System.out.println("Índice inválido!\n");
                        }

                    } catch (NenhumaTarefaEncontradaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Fechando Task Manager...");
                    sistemaExecucao = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        leitorInput.close();
    }
}