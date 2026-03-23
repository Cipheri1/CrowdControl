package br.com.crowdcontrol.controller;

import br.com.crowdcontrol.model.OrdensServico;
import br.com.crowdcontrol.model.StatusOs;
import br.com.crowdcontrol.service.OrdensService;
import java.util.List;

public class OrdensController {

    private OrdensService service;

    public OrdensController(OrdensService service) {
        this.service = service;
    }

    // CREATE
    public void criarOrdem(OrdensServico os) {
        service.criarOrdem(os);
    }

    // READ (LISTAR TODAS)
    public List<OrdensServico> listarOrdens() {
        return service.listarOrdens();
    }

    // READ (BUSCAR UMA)
    public OrdensServico buscarPorTitulo(String titulo) {
        return service.buscarPorTitulo(titulo);
    }

    // UPDATE
    public void atualizarOrdem(OrdensServico ordemAtualizada) {
        service.atualizarOrdem(ordemAtualizada);
    }

    // DELETE
    public void excluirOrdem(String titulo) {
        service.excluirOrdem(titulo);
    }

    // 🔥 NOVO MÉTODO (FILTRO)
    public List<OrdensServico> listarPorStatus(StatusOs status) {
        return service.listarPorStatus(status);
    }
}
