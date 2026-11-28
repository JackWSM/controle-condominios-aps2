package factory;

import model.Apartamento;
import model.ApartamentoPadrao;

public class FabricaApartamentoPadrao extends FabricaApartamento {
    private final String tipoArmarios;
    private final String tipoPisos;

    public FabricaApartamentoPadrao(String tipoArmarios, String tipoPisos) {
        this.tipoArmarios = tipoArmarios;
        this.tipoPisos = tipoPisos;
    }

    @Override
    public Apartamento criarApartamento(int numeroIdentificacao, int andar, int idEdificio) {
        return new ApartamentoPadrao(
                numeroIdentificacao,
                andar,
                idEdificio,
                tipoArmarios,
                tipoPisos);
    }
}