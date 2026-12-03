package view;

import factory.FabricaApartamento;
import factory.FabricaApartamentoLuxo;
import factory.FabricaApartamentoPadrao;
import model.Apartamento;
import model.ApartamentoLuxo;
import model.ApartamentoPadrao;
import model.Condominio;
import model.Edificio;
import model.Morador;
import model.Status;

public class MenuApartamento {
    private final ConsoleHelper console;

    public MenuApartamento(ConsoleHelper console) {
        this.console = console;
    }

    public void exibir() {
        while (true) {
            System.out.println("\n--- GERENCIAR APARTAMENTOS ---");
            System.out.println("Cadastrar apartamento Padrão - digite 1");
            System.out.println("Cadastrar apartamento Luxo   - digite 2");
            System.out.println("Listar apartamentos          - digite 3");
            System.out.println("Visualizar apartamento       - digite 4");
            System.out.println("Editar apartamento           - digite 5");
            System.out.println("Voltar                       - digite 0");
            String opcao = console.lerTexto("Opção: ");

            switch (opcao) {
                case "1": cadastrar(false); break;
                case "2": cadastrar(true); break;
                case "3": listar(); break;
                case "4": visualizar(); break;
                case "5": editar(); break;
                case "0": return;
                default: System.out.println("[ERRO] Opção inválida.");
            }
        }
    }

    private void cadastrar(boolean luxo) {
        Edificio e = console.selecionarEdificio();
        if (e == null) return;
        Condominio c = console.buscarCondominioDoEdificio(e);
        if (c != null && c.getStatus() != Status.ATIVO) {
            System.out.println("[ERRO] O condomínio selecionado está INATIVO. Selecione um condomínio e edifício ATIVOS.");
            return;
        }
        if (e.getStatus() != Status.ATIVO) {
            System.out.println("[ERRO] Selecione um edifício ATIVO para cadastrar apartamentos.");
            return;
        }

        try {
            int numero = console.lerInt("Número do apartamento: ");
            int andar = console.lerInt("Andar (0 a " + e.getAndares() + "): ");

            FabricaApartamento fabrica;
            if (luxo) {
                String luminarias = console.lerTexto("Modelo de luminárias: ");
                boolean geladeira = console.lerSimNao("Possui geladeira embutida? (S/N): ");
                boolean fogao = console.lerSimNao("Possui fogão embutido? (S/N): ");
                fabrica = new FabricaApartamentoLuxo(luminarias, geladeira, fogao);
            } else {
                String armarios = console.lerTexto("Tipo de armários: ");
                String pisos = console.lerTexto("Tipo de pisos: ");
                fabrica = new FabricaApartamentoPadrao(armarios, pisos);
            }

            Apartamento novo = fabrica.criarApartamento(numero, andar, e.getNumeroIdentificacao());
            e.adicionarApartamento(novo);
            System.out.println("[OK] Apartamento " + novo.getTipoApartamento() + " cadastrado com status ATIVO.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] " + ex.getMessage());
        }
    }

    private void listar() {
        boolean encontrou = false;
        System.out.println("\nLista de Apartamentos:");
        for (Condominio c : console.getCondominios()) {
            for (Edificio e : c.getEdificios()) {
                for (Apartamento a : e.getApartamentos()) {
                    encontrou = true;
                    System.out.printf("Cond. %d | Edifício %d | Apto nº %d (Andar %d) | Tipo: %s | Renda média: R$ %.2f | Status: %s%n",
                            c.getNumeroIdentificacao(), e.getNumeroIdentificacao(),
                            a.getNumeroIdentificacao(), a.getAndar(),
                            a.getTipoApartamento(), a.calcularRendaMedia(), a.getStatus());
                }
            }
        }
        if (!encontrou) {
            System.out.println("Não há apartamentos cadastrados.");
        }
    }

    private void visualizar() {
        Apartamento a = console.selecionarApartamento();
        if (a == null) return;

        System.out.println("\nDetalhes do Apartamento:");
        System.out.println("Chave (Número-Andar): " + a.getChaveIdentificacao() + " | Edifício: " + a.getIdEdificio());
        System.out.println("Tipo: " + a.getTipoApartamento() + " | Status: " + a.getStatus());
        System.out.printf("Renda média (moradores ativos): R$ %.2f%n", a.calcularRendaMedia());

        if (a instanceof ApartamentoPadrao) {
            ApartamentoPadrao p = (ApartamentoPadrao) a;
            System.out.println("Armários: " + p.getTipoArmarios() + " | Pisos: " + p.getTipoPisos());
        } else if (a instanceof ApartamentoLuxo) {
            ApartamentoLuxo l = (ApartamentoLuxo) a;
            System.out.println("Luminárias: " + l.getModeloLuminarias()
                    + " | Geladeira embutida: " + (l.isTemGeladeira() ? "Sim" : "Não")
                    + " | Fogão embutido: " + (l.isTemFogao() ? "Sim" : "Não"));
        }

        System.out.println("Moradores vinculados: " + a.getMoradores().size());
        for (Morador m : a.getMoradores()) {
            System.out.printf("  - %s | CPF: %s | Idade: %d | Renda: R$ %.2f [%s]%n",
                    m.getNome(), m.getCpf(), m.getIdadeCalculada(), m.getRendaMensal(), m.getStatus());
        }
    }

    private void editar() {
        Apartamento a = console.selecionarApartamento();
        if (a == null) return;

        try {
            System.out.println("(Pressione ENTER para manter o valor atual)");
            if (a instanceof ApartamentoPadrao) {
                ApartamentoPadrao p = (ApartamentoPadrao) a;
                String armarios = console.lerTexto("Tipo de armários [" + p.getTipoArmarios() + "]: ");
                String pisos = console.lerTexto("Tipo de pisos [" + p.getTipoPisos() + "]: ");
                Status status = console.lerStatusOpcional(a.getStatus());

                if (!armarios.isEmpty()) p.setTipoArmarios(armarios);
                if (!pisos.isEmpty()) p.setTipoPisos(pisos);
                a.setStatus(status);
            } else if (a instanceof ApartamentoLuxo) {
                ApartamentoLuxo l = (ApartamentoLuxo) a;
                String lum = console.lerTexto("Modelo de luminárias [" + l.getModeloLuminarias() + "]: ");
                boolean geladeira = console.lerSimNaoOpcional("Tem geladeira embutida (S/N)", l.isTemGeladeira());
                boolean fogao = console.lerSimNaoOpcional("Tem fogão embutido (S/N)", l.isTemFogao());
                Status status = console.lerStatusOpcional(a.getStatus());

                if (!lum.isEmpty()) l.setModeloLuminarias(lum);
                l.setTemGeladeira(geladeira);
                l.setTemFogao(fogao);
                a.setStatus(status);
            }

            System.out.println("[OK] Apartamento atualizado com sucesso.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] " + ex.getMessage());
        }
    }
}