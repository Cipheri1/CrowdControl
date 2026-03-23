package br.com.crowdcontrol.service;

import br.com.crowdcontrol.model.OrdensServico;
import br.com.crowdcontrol.model.StatusOs;
import br.com.crowdcontrol.repository.OrdensRepositoryDB;
import java.util.List;

public class OrdensService {

    private OrdensRepositoryDB repository;

    public OrdensService(OrdensRepositoryDB repository) {
        this.repository = repository;
    }

    public void criarOrdem(OrdensServico ordem) {

        if (ordem == null) {
            throw new IllegalArgumentException("Ordem não pode ser nula");
        }

        repository.salvar(ordem);
    }

    public List<OrdensServico> listarOrdens() {
        return repository.listar();
    }

    public OrdensServico buscarPorTitulo(String titulo) {

        if (titulo == null || titulo.isEmpty()) {
            throw new IllegalArgumentException("Título inválido");
        }

        return repository.buscarPorTitulo(titulo);
    }

    public void atualizarOrdem(OrdensServico ordemAtualizada) {

        if (ordemAtualizada == null) {
            throw new IllegalArgumentException("Ordem não pode ser nula");
        }

        repository.atualizar(ordemAtualizada);
    }

    public void excluirOrdem(String titulo) {

        if (titulo == null || titulo.isEmpty()) {
            throw new IllegalArgumentException("Título inválido");
        }

        repository.removerPorTitulo(titulo);
    }

    public List<OrdensServico> listarPorStatus(StatusOs status) {

        if (status == null) {
            throw new IllegalArgumentException("Status não pode ser nulo");
        }

        return repository.listarPorStatus(status);
    }
}
