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
        this.tipoArmarios = tipoArmarios;
        this.tipoPisos = tipoPisos;
    }

    @Override
    public String getTipoApartamento() {
        return "Padrão";
    }

    public String getTipoArmarios() {
        return tipoArmarios;
    }

    public void setTipoArmarios(String tipoArmarios) {
        this.tipoArmarios = tipoArmarios;
    }

    public String getTipoPisos() {
        return tipoPisos;
    }

    public void setTipoPisos(String tipoPisos) {
        this.tipoPisos = tipoPisos;
    }
}