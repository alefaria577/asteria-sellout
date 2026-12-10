package br.com.asteria.sellout.model;

public class Usuario {

    private Long id;
    private String email;
    private String hashSenha;
    private String tipoUsuario; // "INDUSTRIA" ou "VAREJISTA"


    private Long idIndustria;
    private Long idVarejista;


    public Usuario() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHashSenha() {
        return hashSenha;
    }

    public void setHashSenha(String hashSenha) {
        this.hashSenha = hashSenha;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public Long getIdIndustria() {
        return idIndustria;
    }

    public void setIdIndustria(Long idIndustria) {
        this.idIndustria = idIndustria;
    }

    public Long getIdVarejista() {
        return idVarejista;
    }

    public void setIdVarejista(Long idVarejista) {
        this.idVarejista = idVarejista;
    }
}