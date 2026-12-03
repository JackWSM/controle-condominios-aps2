package model;

public class ApartamentoPadrao extends Apartamento {
    private String tipoArmarios;
    private String tipoPisos;

    public ApartamentoPadrao(
            int numeroIdentificacao,
            int andar,
            int idEdificio,
            String tipoArmarios,
            String tipoPisos) {
        super(numeroIdentificacao, andar, idEdificio);
        validarTexto(tipoArmarios, "Tipo de armários");
        validarTexto(tipoPisos, "Tipo de pisos");
        this.tipoArmarios = tipoArmarios.trim();
        this.tipoPisos = tipoPisos.trim();
    }

    private static void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode ser vazio.");
        }
    }

    @Override
    public String getTipoApartamento() {
        return "Padrão";
    }

    public String getTipoArmarios() {
        return tipoArmarios;
    }

    public void setTipoArmarios(String tipoArmarios) {
        validarTexto(tipoArmarios, "Tipo de armários");
        this.tipoArmarios = tipoArmarios.trim();
    }

    public String getTipoPisos() {
        return tipoPisos;
    }

    public void setTipoPisos(String tipoPisos) {
        validarTexto(tipoPisos, "Tipo de pisos");
        this.tipoPisos = tipoPisos.trim();
    }
}