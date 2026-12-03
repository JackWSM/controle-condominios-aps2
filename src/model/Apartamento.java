package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Apartamento {
    private int numeroIdentificacao;
    private int andar;
    private int idEdificio;
    private Status status;
    private List<Morador> moradores;

    public Apartamento(int numeroIdentificacao, int andar, int idEdificio) {
        if (numeroIdentificacao <= 0) {
            throw new IllegalArgumentException("Número do apartamento deve ser positivo: " + numeroIdentificacao);
        }
        if (andar < 0) {
            throw new IllegalArgumentException("Andar não pode ser negativo: " + andar);
        }
        if (idEdificio <= 0) {
            throw new IllegalArgumentException("ID do edifício deve ser positivo: " + idEdificio);
        }
        this.numeroIdentificacao = numeroIdentificacao;
        this.andar = andar;
        this.idEdificio = idEdificio;
        this.status = Status.ATIVO;
        this.moradores = new ArrayList<>();
    }

    /**
     * Identificação única do apartamento dentro do edifício (combinação número-andar).
     */
    public String getChaveIdentificacao() {
        return numeroIdentificacao + "-" + andar;
    }

    /**
     * Adiciona morador apenas se não houver duplicidade de CPF ou RG no apartamento.
     */
    public void adicionarMorador(Morador morador) {
        if (morador == null) {
            throw new IllegalArgumentException("Morador não pode ser nulo.");
        }
        for (Morador existente : moradores) {
            if (existente.getCpfNormalizado().equals(morador.getCpfNormalizado())) {
                throw new IllegalArgumentException(
                        "Já existe morador com o CPF " + morador.getCpf() + " neste apartamento.");
            }
            if (existente.getRgNormalizado().equals(morador.getRgNormalizado())) {
                throw new IllegalArgumentException(
                        "Já existe morador com o RG " + morador.getRg() + " neste apartamento.");
            }
        }
        this.moradores.add(morador);
    }

    /**
     * Renda média considerando apenas moradores com status ATIVO.
     */
    public double calcularRendaMedia() {
        double soma = 0.0;
        int count = 0;
        for (Morador m : moradores) {
            if (m.getStatus() == Status.ATIVO) {
                soma += m.getRendaMensal();
                count++;
            }
        }
        return count == 0 ? 0.0 : soma / count;
    }

    public abstract String getTipoApartamento();

    public int getNumeroIdentificacao() { return numeroIdentificacao; }

    public void setNumeroIdentificacao(int numeroIdentificacao) {
        if (numeroIdentificacao <= 0) {
            throw new IllegalArgumentException("Número do apartamento deve ser positivo: " + numeroIdentificacao);
        }
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public int getAndar() { return andar; }

    public void setAndar(int andar) {
        if (andar < 0) {
            throw new IllegalArgumentException("Andar não pode ser negativo: " + andar);
        }
        this.andar = andar;
    }

    public int getIdEdificio() { return idEdificio; }

    public void setIdEdificio(int idEdificio) {
        if (idEdificio <= 0) {
            throw new IllegalArgumentException("ID do edifício deve ser positivo: " + idEdificio);
        }
        this.idEdificio = idEdificio;
    }

    public Status getStatus() { return status; }

    public void setStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Status não pode ser nulo.");
        }
        this.status = status;
    }

    public List<Morador> getMoradores() {
        return Collections.unmodifiableList(moradores);
    }
}