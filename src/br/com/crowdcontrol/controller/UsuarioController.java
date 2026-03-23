package br.com.crowdcontrol.controller;

import br.com.crowdcontrol.service.UsuarioService;
import br.com.crowdcontrol.model.Usuario;
import java.util.List;

public class UsuarioController {

    private UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // CREATE
    public void criarUsuario(Usuario u) {
        service.criarUsuario(u);
    }

    // READ (LISTAR TODOS)
    public List<Usuario> listarUsuarios() {
        return service.listarUsuarios();
    }

    // READ (BUSCAR UM)
    public Usuario buscarPorEmail(String email) {
        return service.buscarPorEmail(email);
    }

    // UPDATE
    public void atualizarUsuario(Usuario usuarioAtualizado) {
        service.atualizarUsuario(usuarioAtualizado);
    }

    // DELETE
    public void excluirUsuario(String email) {
        service.excluirUsuario(email);
    }
}
