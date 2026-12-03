package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Condominio {
    private int numeroIdentificacao;
    private String nome;
    private String cidade;
    private String bairro;
    private Status status;
    private List<Edificio> edificios;

    public Condominio(int numeroIdentificacao, String nome, String cidade, String bairro) {
        if (numeroIdentificacao <= 0) {
            throw new IllegalArgumentException("Número do condomínio deve ser positivo: " + numeroIdentificacao);
        }
        validarTexto(nome, "Nome do condomínio");
        validarTexto(cidade, "Cidade");
        validarTexto(bairro, "Bairro");
        this.numeroIdentificacao = numeroIdentificacao;
        this.nome = nome.trim();
        this.cidade = cidade.trim();
        this.bairro = bairro.trim();
        this.status = Status.ATIVO;
        this.edificios = new ArrayList<>();
    }

    private static void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode ser vazio.");
        }
    }

    /**
     * Adiciona um edifício ao condomínio, impedindo duplicidade de número de identificação.
     */
    public void adicionarEdificio(Edificio edificio) {
        if (edificio == null) {
            throw new IllegalArgumentException("Edifício não pode ser nulo.");
        }
        for (Edificio existente : edificios) {
            if (existente.getNumeroIdentificacao() == edificio.getNumeroIdentificacao()) {
                throw new IllegalArgumentException(
                        "Já existe edifício com número " + edificio.getNumeroIdentificacao()
                                + " neste condomínio.");
            }
        }
        this.edificios.add(edificio);
    }

    public int getNumeroIdentificacao() { return numeroIdentificacao; }

    public void setNumeroIdentificacao(int numeroIdentificacao) {
        if (numeroIdentificacao <= 0) {
            throw new IllegalArgumentException("Número do condomínio deve ser positivo: " + numeroIdentificacao);
        }
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { validarTexto(nome, "Nome do condomínio"); this.nome = nome.trim(); }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { validarTexto(cidade, "Cidade"); this.cidade = cidade.trim(); }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { validarTexto(bairro, "Bairro"); this.bairro = bairro.trim(); }

    public Status getStatus() { return status; }

    public void setStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Status não pode ser nulo.");
        }
        this.status = status;
    }

    public List<Edificio> getEdificios() {
        return Collections.unmodifiableList(edificios);
    }
}