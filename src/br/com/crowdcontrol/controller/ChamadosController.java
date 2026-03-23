package br.com.crowdcontrol.controller;

import br.com.crowdcontrol.model.Chamado;
import br.com.crowdcontrol.service.ChamadosService;
import java.util.List;

public class ChamadosController {

    private ChamadosService service;

    public ChamadosController(ChamadosService service) {
        this.service = service;
    }

    //CREATE
    public void criarChamado(Chamado c) {
        service.criar(c);
    }

    //READ
    public List<Chamado> listarChamados() {
        return service.listar();
    }

    //UPDATE
    public void atualizarChamado(Chamado c) {
        service.atualizar(c);
    }

    //DELETE
    public void excluirChamado(int id) {
        service.excluir(id);
    }
}
