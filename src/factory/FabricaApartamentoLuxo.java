package factory;

import model.Apartamento;
import model.ApartamentoLuxo;

public class FabricaApartamentoLuxo extends FabricaApartamento {
    private final String modeloLuminarias;
    private final boolean temGeladeira;
    private final boolean temFogao;

    public FabricaApartamentoLuxo(String modeloLuminarias, boolean temGeladeira, boolean temFogao) {
        this.modeloLuminarias = modeloLuminarias;
        this.temGeladeira = temGeladeira;
        this.temFogao = temFogao;
    }

    @Override
    public Apartamento criarApartamento(int numeroIdentificacao, int andar, int idEdificio) {
        return new ApartamentoLuxo(
                numeroIdentificacao,
                andar,
                idEdificio,
                modeloLuminarias,
                temGeladeira,
                temFogao);
    }
}