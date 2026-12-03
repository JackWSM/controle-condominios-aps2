package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Edificio {
    private int numeroIdentificacao;
    private int idCondominio;
    private String cores;
    private int andares;
    private Status status;
    private List<Apartamento> apartamentos;

    public Edificio(int numeroIdentificacao, int idCondominio, String cores, int andares) {
        if (numeroIdentificacao <= 0) {
            throw new IllegalArgumentException("Número do edifício deve ser positivo: " + numeroIdentificacao);
        }
        if (idCondominio <= 0) {
            throw new IllegalArgumentException("ID do condomínio deve ser positivo: " + idCondominio);
        }
        if (andares <= 0) {
            throw new IllegalArgumentException("Quantidade de andares deve ser positiva: " + andares);
        }
        if (cores == null || cores.trim().isEmpty()) {
            throw new IllegalArgumentException("Cores do edifício não podem ser vazias.");
        }
        this.numeroIdentificacao = numeroIdentificacao;
        this.idCondominio = idCondominio;
        this.cores = cores.trim();
        this.andares = andares;
        this.status = Status.ATIVO;
        this.apartamentos = new ArrayList<>();
    }

    /**
     * Adiciona um apartamento validando unicidade de número+andar e limite de andares do edifício.
     */
    public void adicionarApartamento(Apartamento apartamento) {
        if (apartamento == null) {
            throw new IllegalArgumentException("Apartamento não pode ser nulo.");
        }
        for (Apartamento existente : apartamentos) {
            if (existente.getChaveIdentificacao().equals(apartamento.getChaveIdentificacao())) {
                throw new IllegalArgumentException(
                        "Já existe apartamento nº " + apartamento.getNumeroIdentificacao()
                                + " no andar " + apartamento.getAndar() + " neste edifício.");
            }
        }
        if (apartamento.getAndar() > andares) {
            throw new IllegalArgumentException(
                    "Andar " + apartamento.getAndar() + " excede os " + andares + " andares do edifício.");
        }
        this.apartamentos.add(apartamento);
    }

    public int getNumeroIdentificacao() { return numeroIdentificacao; }

    public void setNumeroIdentificacao(int numeroIdentificacao) {
        if (numeroIdentificacao <= 0) {
            throw new IllegalArgumentException("Número do edifício deve ser positivo: " + numeroIdentificacao);
        }
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public int getIdCondominio() { return idCondominio; }

    public void setIdCondominio(int idCondominio) {
        if (idCondominio <= 0) {
            throw new IllegalArgumentException("ID do condomínio deve ser positivo: " + idCondominio);
        }
        this.idCondominio = idCondominio;
    }

    public String getCores() { return cores; }

    public void setCores(String cores) {
        if (cores == null || cores.trim().isEmpty()) {
            throw new IllegalArgumentException("Cores do edifício não podem ser vazias.");
        }
        this.cores = cores.trim();
    }

    public int getAndares() { return andares; }

    public void setAndares(int andares) {
        if (andares <= 0) {
            throw new IllegalArgumentException("Quantidade de andares deve ser positiva: " + andares);
        }
        int maiorAndarOcupado = 0;
        for (Apartamento a : apartamentos) {
            if (a.getAndar() > maiorAndarOcupado) {
                maiorAndarOcupado = a.getAndar();
            }
        }
        if (andares < maiorAndarOcupado) {
            throw new IllegalArgumentException(
                    "Não é possível reduzir para " + andares
                            + " andares: já existe apartamento cadastrado no andar " + maiorAndarOcupado + ".");
        }
        this.andares = andares;
    }

    public Status getStatus() { return status; }

    public void setStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Status não pode ser nulo.");
        }
        this.status = status;
    }

    public List<Apartamento> getApartamentos() {
        return Collections.unmodifiableList(apartamentos);
    }
}