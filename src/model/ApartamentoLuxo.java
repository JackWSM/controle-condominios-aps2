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
        validarModeloLuminarias(modeloLuminarias);
        this.modeloLuminarias = modeloLuminarias.trim();
        this.temGeladeira = temGeladeira;
        this.temFogao = temFogao;
    }

    private static void validarModeloLuminarias(String modeloLuminarias) {
        if (modeloLuminarias == null || modeloLuminarias.trim().isEmpty()) {
            throw new IllegalArgumentException("Modelo de luminárias não pode ser vazio.");
        }
    }

    @Override
    public String getTipoApartamento() {
        return "Luxo";
    }

    public String getModeloLuminarias() {
        return modeloLuminarias;
    }

    public void setModeloLuminarias(String modeloLuminarias) {
        validarModeloLuminarias(modeloLuminarias);
        this.modeloLuminarias = modeloLuminarias.trim();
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