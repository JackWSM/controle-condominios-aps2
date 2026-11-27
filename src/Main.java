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
        System.out.println("Apto " + apto101.getNumeroIdentificacao() + " (" + apto101.getTipoApartamento() + ") - Renda média: R$ " + apto101.calcularRendaMedia());
        System.out.println("Apto " + apto801.getNumeroIdentificacao() + " (" + apto801.getTipoApartamento() + ") - Renda média: R$ " + apto801.calcularRendaMedia());
    }
}