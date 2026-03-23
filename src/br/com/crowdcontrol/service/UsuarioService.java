package br.com.crowdcontrol.service;

import br.com.crowdcontrol.model.Usuario;
import br.com.crowdcontrol.repository.UsuarioRepositoryDB;
import java.util.List;

public class UsuarioService {

    private UsuarioRepositoryDB repository;

    public UsuarioService(UsuarioRepositoryDB repository) {
        this.repository = repository;
    }

    public void criarUsuario(Usuario usuario) {

        if (repository.buscarPorEmail(usuario.getEmail()) != null) {
            throw new RuntimeException("Email já cadastrado!");
        }

        repository.salvar(usuario);
    }

    public List<Usuario> listarUsuarios() {
        return repository.listar();
    }

    public Usuario buscarPorEmail(String email) {
        return repository.buscarPorEmail(email);
    }

    public void atualizarUsuario(Usuario usuarioAtualizado) {

        Usuario existente = repository.buscarPorEmail(usuarioAtualizado.getEmail());

        if (existente == null) {
            throw new RuntimeException("Usuário não encontrado!");
        }

        repository.atualizar(usuarioAtualizado);
    }

    public void excluirUsuario(String email) {

        Usuario existente = repository.buscarPorEmail(email);

        if (existente == null) {
            throw new RuntimeException("Usuário não encontrado!");
        }

        repository.removerPorEmail(email);
    }
}

    

