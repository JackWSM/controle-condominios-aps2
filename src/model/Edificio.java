package model;

import java.util.ArrayList;
import java.util.List;

public class Edificio {
    private int numeroIdentificacao;
    private int idCondominio;
    private String cores;
    private int andares;
    private Status status;
    private List<Apartamento> apartamentos;

    public Edificio(int numeroIdentificacao, int idCondominio, String cores, int andares) {
        this.numeroIdentificacao = numeroIdentificacao;
        this.idCondominio = idCondominio;
        this.cores = cores;
        this.andares = andares;
        this.status = Status.ATIVO;
        this.apartamentos = new ArrayList<>();
    }

    public void adicionarApartamento(Apartamento apartamento) {
        if (apartamento != null) {
            this.apartamentos.add(apartamento);
        }
    }

    public int getNumeroIdentificacao() {
        return numeroIdentificacao;
    }

    public void setNumeroIdentificacao(int numeroIdentificacao) {
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public int getIdCondominio() {
        return idCondominio;
    }

    public void setIdCondominio(int idCondominio) {
        this.idCondominio = idCondominio;
    }

    public String getCores() {
        return cores;
    }

    public void setCores(String cores) {
        this.cores = cores;
    }

    public int getAndares() {
        return andares;
    }

    public void setAndares(int andares) {
        this.andares = andares;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Apartamento> getApartamentos() {
        return apartamentos;
    }
}