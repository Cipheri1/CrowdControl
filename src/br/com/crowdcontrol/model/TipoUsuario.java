
package br.com.crowdcontrol.model;


public enum TipoUsuario {
    
    KEY_USER("Key_user"),
    ADMINISTRADOR("Administrador"),
    FUNCIONARIO("Funcionario");
    
    private String tipo;
    
    TipoUsuario(String tipo){
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
    
}
