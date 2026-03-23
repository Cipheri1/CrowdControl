package br.com.crowdcontrol.model;

import java.time.LocalDate;

public class OrdensServico {

    private int id;
    private String titulo;
    private String descricao;
    private StatusOs status;
    private String prioridade;
    private LocalDate prazo;


    private String solicitante;
    private String categoria;
    private String atribuidaPara;
    private String local;

    
    public OrdensServico(String titulo, String descricao, StatusOs status,
                     String prioridade, String solicitante, String categoria) {

        this.titulo = titulo;
        this.descricao = descricao;
        this.status = status;
        this.prioridade = prioridade;
        this.solicitante = solicitante;
        this.categoria = categoria;
    }
    
    public OrdensServico(int id, String titulo, String descricao, StatusOs status,
                         String prioridade, LocalDate prazo,
                         String atribuidaPara, String local) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = status;
        this.prioridade = prioridade;
        this.prazo = prazo;
        this.atribuidaPara = atribuidaPara;
        this.local = local;
    }


    public OrdensServico(int id, String titulo, String descricao, StatusOs status,
                         String prioridade, LocalDate prazo,
                         String solicitante, String categoria,
                         String atribuidaPara, String local) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = status;
        this.prioridade = prioridade;
        this.prazo = prazo;
        this.solicitante = solicitante;
        this.categoria = categoria;
        this.atribuidaPara = atribuidaPara;
        this.local = local;
    }


    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusOs getStatus() {
        return status;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public LocalDate getPrazo() {
        return prazo;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getAtribuidaPara() {
        return atribuidaPara;
    }

    public String getLocal() {
        return local;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setStatus(StatusOs status) {
        this.status = status;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public void setPrazo(LocalDate prazo) {
        this.prazo = prazo;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setAtribuidaPara(String atribuidaPara) {
        this.atribuidaPara = atribuidaPara;
    }

    public void setLocal(String local) {
        this.local = local;
    }


    @Override
    public String toString() {
        return titulo + " - " + status.toString().replace("_", " ");
    }
}