package model;

public class ApartamentoLuxo extends Apartamento {
    private String modeloLuminarias;
    private boolean temGeladeira;
    private boolean temFogao;

    public ApartamentoLuxo(
            int numeroIdentificacao,
            int andar,
            int idEdificio,
            String modeloLuminarias,
            boolean temGeladeira,
            boolean temFogao) {
        super(numeroIdentificacao, andar, idEdificio);
        this.modeloLuminarias = modeloLuminarias;
        this.temGeladeira = temGeladeira;
        this.temFogao = temFogao;
    }

    @Override
    public String getTipoApartamento() {
        return "Luxo";
    }

    public String getModeloLuminarias() {
        return modeloLuminarias;
    }

    public void setModeloLuminarias(String modeloLuminarias) {
        this.modeloLuminarias = modeloLuminarias;
    }

    public boolean isTemGeladeira() {
        return temGeladeira;
    }

    public void setTemGeladeira(boolean temGeladeira) {
        this.temGeladeira = temGeladeira;
    }

    public boolean isTemFogao() {
        return temFogao;
    }

    public void setTemFogao(boolean temFogao) {
        this.temFogao = temFogao;
    }
}