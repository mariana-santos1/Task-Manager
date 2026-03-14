package com.mycompany.taskmanager.model;

public class Tarefa {
    private String titulo;
    private String conteudo;
    private boolean concluida;

    public Tarefa(String titulo, String conteudo) {
        setTitulo(titulo);
        setConteudo(conteudo);
        setConcluida(false);
    }

    public String getTitulo() {
        return this.titulo;
    }

    public void setTitulo(String titulo) {
        if(titulo != null && !titulo.isEmpty()){
            this.titulo = titulo;
        } else {
            throw new IllegalArgumentException("Título inválido!");
        }
    }

    public String getConteudo() {
        return this.conteudo;
    }

    public void setConteudo(String conteudo) {
        if(conteudo != null && !conteudo.isEmpty()){
            this.conteudo = conteudo;
        } else {
            throw new IllegalArgumentException("Conteúdo inválido!");
        }
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}
