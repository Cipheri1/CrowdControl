package br.com.crowdcontrol.main;

import br.com.crowdcontrol.controller.ChamadosController;
import br.com.crowdcontrol.controller.OrdensController;
import br.com.crowdcontrol.controller.UsuarioController;

import br.com.crowdcontrol.repository.UsuarioRepositoryDB;
import br.com.crowdcontrol.repository.OrdensRepositoryDB;
import br.com.crowdcontrol.repository.ChamadosRepositoryDB;

import br.com.crowdcontrol.service.UsuarioService;
import br.com.crowdcontrol.service.OrdensService;
import br.com.crowdcontrol.service.ChamadosService;

import br.com.crowdcontrol.view.TelaLogin;

public class Main {

    public static void main(String[] args) {

        // REPOSITORY (AGORA COM BANCO)
        UsuarioRepositoryDB usuarioRepo = new UsuarioRepositoryDB();
        OrdensRepositoryDB ordensRepo = new OrdensRepositoryDB();
        ChamadosRepositoryDB chamadosRepo = new ChamadosRepositoryDB();

        // SERVICE
        UsuarioService usuarioService = new UsuarioService(usuarioRepo);
        OrdensService ordensService = new OrdensService(ordensRepo);
        ChamadosService chamadosService = new ChamadosService(chamadosRepo);

        // CONTROLLER
        UsuarioController usuarioController = new UsuarioController(usuarioService);
        OrdensController ordensController = new OrdensController(ordensService);
        ChamadosController chamadosController = new ChamadosController(chamadosService);

        // TELA
        new TelaLogin(usuarioController, ordensController, chamadosController).setVisible(true);
    }
}
    
