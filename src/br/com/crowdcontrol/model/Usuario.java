package br.com.crowdcontrol.model;

public class Usuario {

    private int id;
    private String nome;
    private String senha;
    private String email;
    private String cargo;
    private String departamento;
    private String status;
    private String telefone;
    private TipoUsuario tipo;


    public Usuario(String nome, String senha, String email, String cargo,
                   String departamento, String status, String telefone, TipoUsuario tipo) {

        this.nome = nome;
        this.senha = senha;
        this.email = email;
        this.cargo = cargo;
        this.departamento = departamento;
        this.status = status;
        this.telefone = telefone;
        this.tipo = tipo;
    }


    public Usuario(int id, String nome, String senha, String email, String cargo,
                   String departamento, String status, String telefone, TipoUsuario tipo) {

        this.id = id;
        this.nome = nome;
        this.senha = senha;
        this.email = email;
        this.cargo = cargo;
        this.departamento = departamento;
        this.status = status;
        this.telefone = telefone;
        this.tipo = tipo;
    }


    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getSenha() {
        return senha;
    }

    public String getEmail() {
        return email;
    }

    public String getCargo() {
        return cargo;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getStatus() {
        return status;
    }

    public String getTelefone() {
        return telefone;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setTipo(TipoUsuario tipo) {
        this.tipo = tipo;
    }


    @Override
    public String toString() {
        return nome + " - " + email;
    }
}
    
    
