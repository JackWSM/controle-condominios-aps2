package factory;

import model.Apartamento;

public abstract class FabricaApartamento {
    public abstract Apartamento criarApartamento(int numeroIdentificacao, int andar, int idEdificio);
}