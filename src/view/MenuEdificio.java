package view;

import model.Apartamento;
import model.Condominio;
import model.Edificio;
import model.Status;

public class MenuEdificio {
    private final ConsoleHelper console;

    public MenuEdificio(ConsoleHelper console) {
        this.console = console;
    }

    public void exibir() {
        while (true) {
            System.out.println("\n--- GERENCIAR EDIFÍCIOS ---");
            System.out.println("Cadastrar edifício  - digite 1");
            System.out.println("Listar edifícios    - digite 2");
            System.out.println("Visualizar edifício - digite 3");
            System.out.println("Editar edifício     - digite 4");
            System.out.println("Voltar              - digite 0");
            String opcao = console.lerTexto("Opção: ");

            switch (opcao) {
                case "1": cadastrar(); break;
                case "2": listar(); break;
                case "3": visualizar(); break;
                case "4": editar(); break;
                case "0": return;
                default: System.out.println("[ERRO] Opção inválida.");
            }
        }
    }

    private void cadastrar() {
        Condominio c = console.selecionarCondominio();
        if (c == null) return;
        if (c.getStatus() != Status.ATIVO) {
            System.out.println("[ERRO] Selecione um condomínio ATIVO para cadastrar edifícios.");
            return;
        }

        try {
            int numero = console.lerInt("Número de identificação do edifício: ");
            String cores = console.lerTexto("Cores de pintura: ");
            int andares = console.lerInt("Quantidade de andares: ");

            Edificio novo = new Edificio(numero, c.getNumeroIdentificacao(), cores, andares);
            c.adicionarEdificio(novo);
            System.out.println("[OK] Edifício cadastrado com status ATIVO.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    private void listar() {
        boolean encontrou = false;
        System.out.println("\nLista de Edifícios:");
        for (Condominio c : console.getCondominios()) {
            for (Edificio e : c.getEdificios()) {
                encontrou = true;
                System.out.printf("Condomínio %d (%s) -> Edifício nº %d | Andares: %d | Cores: %s | Status: %s%n",
                        c.getNumeroIdentificacao(), c.getNome(), e.getNumeroIdentificacao(),
                        e.getAndares(), e.getCores(), e.getStatus());
            }
        }
        if (!encontrou) {
            System.out.println("Não há edifícios cadastrados.");
        }
    }

    private void visualizar() {
        Edificio e = console.selecionarEdificio();
        if (e == null) return;

        System.out.println("\nDetalhes do Edifício:");
        System.out.println("Número: " + e.getNumeroIdentificacao() + " | ID Condomínio: " + e.getIdCondominio());
        System.out.println("Cores: " + e.getCores() + " | Andares: " + e.getAndares());
        System.out.println("Status: " + e.getStatus());
        System.out.println("Apartamentos vinculados: " + e.getApartamentos().size());
        for (Apartamento a : e.getApartamentos()) {
            System.out.printf("  - Apto %s (%s) | Renda média: R$ %.2f [%s]%n",
                    a.getChaveIdentificacao(), a.getTipoApartamento(), a.calcularRendaMedia(), a.getStatus());
        }
    }

    private void editar() {
        Edificio e = console.selecionarEdificio();
        if (e == null) return;

        try {
            System.out.println("(Pressione ENTER para manter o valor atual)");
            String cores = console.lerTexto("Cores [" + e.getCores() + "]: ");
            String andaresStr = console.lerTexto("Andares [" + e.getAndares() + "]: ");
            int novosAndares = andaresStr.isEmpty() ? e.getAndares() : Integer.parseInt(andaresStr);
            Status novoStatus = console.lerStatusOpcional(e.getStatus());

            e.setAndares(novosAndares);
            if (!cores.isEmpty()) e.setCores(cores);
            e.setStatus(novoStatus);
            System.out.println("[OK] Edifício atualizado com sucesso.");
        } catch (NumberFormatException ex) {
            System.out.println("[ERRO] Quantidade de andares inválida.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] " + ex.getMessage());
        }
    }
}