import factory.FabricaApartamento;
import factory.FabricaApartamentoLuxo;
import factory.FabricaApartamentoPadrao;
import model.Apartamento;
import model.Condominio;
import model.Edificio;
import model.Morador;
import model.Sexo;

public class Main {
    public static void main(String[] args) {
        Condominio condominio = new Condominio(1, "Residencial Vale Feliz", "Feliz", "Centro");
        Edificio torreA = new Edificio(101, condominio.getNumeroIdentificacao(), "Branco e Cinza", 8);
        condominio.adicionarEdificio(torreA);

        FabricaApartamento fabricaPadrao = new FabricaApartamentoPadrao("MDF Branco", "Porcelanato");
        FabricaApartamento fabricaLuxo = new FabricaApartamentoLuxo("LED Embutido", true, true);

        Apartamento apto101 = fabricaPadrao.criarApartamento(101, 1, torreA.getNumeroIdentificacao());
        Apartamento apto801 = fabricaLuxo.criarApartamento(801, 8, torreA.getNumeroIdentificacao());

        apto101.adicionarMorador(new Morador("Ana Silva", "111.222.333-44", "1234567890", Sexo.F, 34, 4500.0));
        apto101.adicionarMorador(new Morador("Carlos Souza", "555.666.777-88", "0987654321", Sexo.M, 37, 5500.0));

        torreA.adicionarApartamento(apto101);
        torreA.adicionarApartamento(apto801);

        System.out.println("Condomínio: " + condominio.getNome());
        System.out.println("Edifício nº " + torreA.getNumeroIdentificacao() + " | Apartamentos: " + torreA.getApartamentos().size());
        System.out.println("Apto " + apto101.getChaveIdentificacao() + " (" + apto101.getTipoApartamento() + ") - Renda média: R$ " + apto101.calcularRendaMedia());
        System.out.println("Apto " + apto801.getChaveIdentificacao() + " (" + apto801.getTipoApartamento() + ") - Renda média: R$ " + apto801.calcularRendaMedia());

        // ---------- validaçoes ----------
        System.out.println("\n--- Testes de validação ---");

        tentar("CPF vazio", () ->
                new Morador("X", "", "12345", Sexo.M, 20, 1000.0));

        tentar("CPF com menos de 11 dígitos", () ->
                new Morador("X", "123", "12345", Sexo.M, 20, 1000.0));

        tentar("RG vazio", () ->
                new Morador("X", "111.222.333-44", "", Sexo.M, 20, 1000.0));

        tentar("Idade negativa", () ->
                new Morador("X", "111.222.333-44", "12345", Sexo.M, -1, 1000.0));

        tentar("Renda negativa", () ->
                new Morador("X", "111.222.333-44", "12345", Sexo.M, 20, -500.0));

        tentar("Morador duplicado (mesmo CPF) no apartamento", () ->
                apto101.adicionarMorador(new Morador("Ana Clone", "111.222.333-44", "99999", Sexo.F, 30, 3000.0)));

        tentar("Apartamento duplicado (mesmo número + andar)", () ->
                torreA.adicionarApartamento(fabricaPadrao.criarApartamento(101, 1, torreA.getNumeroIdentificacao())));

        tentar("Apartamento em andar acima do edifício", () ->
                torreA.adicionarApartamento(fabricaPadrao.criarApartamento(901, 9, torreA.getNumeroIdentificacao())));

        tentar("Edifício duplicado no condomínio", () ->
                condominio.adicionarEdificio(new Edificio(101, condominio.getNumeroIdentificacao(), "Azul", 5)));

        // renda média ignorando inativos
        Morador ana = apto101.getMoradores().get(0);
        ana.setStatus(model.Status.INATIVO);
        System.out.println("\nApós Ana ficar INATIVA, renda média do apto 101-1: R$ " + apto101.calcularRendaMedia());
    }

    private static void tentar(String descricao, Runnable acao) {
        try {
            acao.run();
            System.out.println("[FALHOU] " + descricao + " -> deveria ter lançado exceção");
        } catch (IllegalArgumentException e) {
            System.out.println("[OK] " + descricao + " -> " + e.getMessage());
        }
    }
}