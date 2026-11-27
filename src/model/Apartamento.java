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
        this.numeroIdentificacao = numeroIdentificacao;
        this.andar = andar;
        this.idEdificio = idEdificio;
        this.status = Status.ATIVO;
        this.moradores = new ArrayList<>();
    }

    public void adicionarMorador(Morador morador) {
        if (morador != null) {
            this.moradores.add(morador);
        }
    }

    public double calcularRendaMedia() {
        if (moradores.isEmpty()) {
            return 0.0;
        }
        double soma = 0.0;
        for (Morador m : moradores) {
            soma += m.getRendaMensal();
        }
        return soma / moradores.size();
    }

    public abstract String getTipoApartamento();

    public int getNumeroIdentificacao() {
        return numeroIdentificacao;
    }

    public void setNumeroIdentificacao(int numeroIdentificacao) {
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }

    public int getIdEdificio() {
        return idEdificio;
    }

    public void setIdEdificio(int idEdificio) {
        this.idEdificio = idEdificio;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Morador> getMoradores() {
        return moradores;
    }
}