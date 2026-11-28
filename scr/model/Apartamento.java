package model;

import java.util.ArrayList;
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
        this.numeroIdentificacao = numeroIdentificacao;
        this.andar = andar;
        this.idEdificio = idEdificio;
        this.status = Status.ATIVO;
        this.moradores = new ArrayList<>();
    }

    /**
     * Identificaçao do apartamento - combinaçao numero+andar
     */
    public String getChaveIdentificacao() {
        return numeroIdentificacao + "-" + andar;
    }

    /**
     * Adiciona morador apenas se não houver duplicidade (mesmo CPF) no apartamento.
     */
    public void adicionarMorador(Morador morador) {
        if (morador == null) {
            throw new IllegalArgumentException("Morador não pode ser nulo.");
        }
        if (moradores.contains(morador)) {
            throw new IllegalArgumentException(
                    "Já existe morador com o CPF " + morador.getCpf() + " neste apartamento.");
        }
        this.moradores.add(morador);
    }

    /**
     * Renda média considerando APENAS moradores com status ATIVO.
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
    public void setIdEdificio(int idEdificio) { this.idEdificio = idEdificio; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public List<Morador> getMoradores() { return moradores; }
}