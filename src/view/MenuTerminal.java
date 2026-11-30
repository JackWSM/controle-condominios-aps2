package view;

import factory.FabricaApartamento;
import factory.FabricaApartamentoLuxo;
import factory.FabricaApartamentoPadrao;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Apartamento;
import model.Condominio;
import model.Edificio;
import model.Morador;
import model.Sexo;

public class MenuTerminal {
    private final Scanner scanner;
    private final ConsoleHelper console;
    private final MenuCondominio menuCondominio;
    private final MenuEdificio menuEdificio;
    private final MenuApartamento menuApartamento;
    private final MenuMorador menuMorador;

    public MenuTerminal() {
        this.scanner = new Scanner(System.in);
        List<Condominio> condominios = new ArrayList<>();
        carregarDadosDemonstracao(condominios);

        this.console = new ConsoleHelper(scanner, condominios);
        this.menuCondominio = new MenuCondominio(console);
        this.menuEdificio = new MenuEdificio(console);
        this.menuApartamento = new MenuApartamento(console);
        this.menuMorador = new MenuMorador(console);
    }

    private void carregarDadosDemonstracao(List<Condominio> condominios) {
        Condominio condominio = new Condominio(1, "Residencial Vale Feliz", "Feliz", "Centro");
        Edificio torreA = new Edificio(101, condominio.getNumeroIdentificacao(), "Branco e Cinza", 8);
        condominio.adicionarEdificio(torreA);

        FabricaApartamento fabricaPadrao = new FabricaApartamentoPadrao("MDF Branco", "Porcelanato");
        FabricaApartamento fabricaLuxo = new FabricaApartamentoLuxo("LED Embutido", true, true);

        Apartamento apto101 = fabricaPadrao.criarApartamento(101, 1, torreA.getNumeroIdentificacao());
        Apartamento apto801 = fabricaLuxo.criarApartamento(801, 8, torreA.getNumeroIdentificacao());

        apto101.adicionarMorador(new Morador("Ana Silva", "111.222.333-44", "1234567890", Sexo.F, "15/05/1992", 4500.0));
        apto101.adicionarMorador(new Morador("Carlos Souza", "555.666.777-88", "0987654321", Sexo.M, "20/08/1989", 5500.0));

        torreA.adicionarApartamento(apto101);
        torreA.adicionarApartamento(apto801);
        condominios.add(condominio);
    }

    public void iniciar() {
        boolean executando = true;
        while (executando) {
            executando = menuPrincipal();
        }
        System.out.println("Sistema encerrado.");
        scanner.close();
    }

    private boolean menuPrincipal() {
        System.out.println("\n================ MENU PRINCIPAL ================");
        System.out.println("Gerenciar Condomínios  - digite 1");
        System.out.println("Gerenciar Edifícios    - digite 2");
        System.out.println("Gerenciar Apartamentos - digite 3");
        System.out.println("Gerenciar Moradores    - digite 4");
        System.out.println("Sair                   - digite 0");
        String opcao = console.lerTexto("Opção desejada: ");

        switch (opcao) {
            case "1":
                menuCondominio.exibir();
                return true;
            case "2":
                menuEdificio.exibir();
                return true;
            case "3":
                menuApartamento.exibir();
                return true;
            case "4":
                menuMorador.exibir();
                return true;
            case "0":
                return false;
            default:
                System.out.println("[ERRO] Opção inválida.");
                return true;
        }
    }
}