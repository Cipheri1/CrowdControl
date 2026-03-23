package br.com.crowdcontrol.service;

import br.com.crowdcontrol.model.Chamado;
import br.com.crowdcontrol.repository.ChamadosRepositoryDB;
import java.util.List;

public class ChamadosService {

    private ChamadosRepositoryDB repository;

    public ChamadosService(ChamadosRepositoryDB repository) {
        this.repository = repository;
    }

    public void criar(Chamado c) {

        if (c == null) {
            throw new IllegalArgumentException("Chamado não pode ser nulo");
        }

        repository.salvar(c);
    }

    public List<Chamado> listar() {
        return repository.listar();
    }

    public void atualizar(Chamado c) {

        if (c == null) {
            throw new IllegalArgumentException("Chamado não pode ser nulo");
        }

        repository.atualizar(c);
    }

    public void excluir(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        repository.removerPorId(id);
    }
}
