package model;

import java.util.ArrayList;
import java.util.List;

public class Condominio {
    private int numeroIdentificacao;
    private String nome;
    private String cidade;
    private String bairro;
    private Status status;
    private List<Edificio> edificios;

    public Condominio(int numeroIdentificacao, String nome, String cidade, String bairro) {
        this.numeroIdentificacao = numeroIdentificacao;
        this.nome = nome;
        this.cidade = cidade;
        this.bairro = bairro;
        this.status = Status.ATIVO;
        this.edificios = new ArrayList<>();
    }

    public void adicionarEdificio(Edificio edificio) {
        if (edificio != null) {
            this.edificios.add(edificio);
        }
    }

    public int getNumeroIdentificacao() {
        return numeroIdentificacao;
    }

    public void setNumeroIdentificacao(int numeroIdentificacao) {
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Edificio> getEdificios() {
        return edificios;
    }
}