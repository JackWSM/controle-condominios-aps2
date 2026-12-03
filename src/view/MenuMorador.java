package view;

import model.Apartamento;
import model.Condominio;
import model.Edificio;
import model.Morador;
import model.Sexo;
import model.Status;

public class MenuMorador {
    private final ConsoleHelper console;

    public MenuMorador(ConsoleHelper console) {
        this.console = console;
    }

    public void exibir() {
        while (true) {
            System.out.println("\n--- GERENCIAR MORADORES ---");
            System.out.println("Cadastrar morador  - digite 1");
            System.out.println("Listar moradores   - digite 2");
            System.out.println("Visualizar morador - digite 3");
            System.out.println("Editar morador     - digite 4");
            System.out.println("Voltar             - digite 0");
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
        Apartamento a = console.selecionarApartamento();
        if (a == null) return;
        Edificio e = console.buscarEdificioDoApartamento(a);
        Condominio c = e != null ? console.buscarCondominioDoEdificio(e) : null;
        if ((c != null && c.getStatus() != Status.ATIVO) || (e != null && e.getStatus() != Status.ATIVO)) {
            System.out.println("[ERRO] O condomínio ou edifício selecionado está INATIVO.");
            return;
        }
        if (a.getStatus() != Status.ATIVO) {
            System.out.println("[ERRO] Selecione um apartamento ATIVO para cadastrar moradores.");
            return;
        }

        try {
            String nome = console.lerTexto("Nome completo: ");
            String cpf = console.lerTexto("CPF (11 dígitos): ");
            String rg = console.lerTexto("RG (mínimo 5 dígitos): ");
            Sexo sexo = console.lerSexo();
            String dataNasc = console.lerTexto("Data de nascimento (dd/MM/yyyy): ");
            double renda = console.lerDouble("Renda mensal (ex: 3500.00): ");

            Morador novo = new Morador(nome, cpf, rg, sexo, dataNasc, renda);
            if (console.existeMoradorComCpf(novo.getCpf(), null)) {
                System.out.println("[ERRO] Já existe um morador cadastrado com o CPF " + novo.getCpf() + ".");
                return;
            }
            if (console.existeMoradorComRg(novo.getRg(), null)) {
                System.out.println("[ERRO] Já existe um morador cadastrado com o RG " + novo.getRg() + ".");
                return;
            }

            a.adicionarMorador(novo);
            System.out.println("[OK] Morador cadastrado com status ATIVO.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] " + ex.getMessage());
        }
    }

    private void listar() {
        boolean encontrou = false;
        System.out.println("\nLista de Moradores:");
        for (Condominio c : console.getCondominios()) {
            for (Edificio e : c.getEdificios()) {
                for (Apartamento a : e.getApartamentos()) {
                    for (Morador m : a.getMoradores()) {
                        encontrou = true;
                        System.out.printf("Cond. %d | Ed. %d | Apto %s | Nome: %s | CPF: %s | Sexo: %s | Nasc: %s | Renda: R$ %.2f | Status: %s%n",
                                c.getNumeroIdentificacao(), e.getNumeroIdentificacao(),
                                a.getChaveIdentificacao(), m.getNome(), m.getCpf(),
                                m.getSexo(), m.getDataNascimento(), m.getRendaMensal(), m.getStatus());
                    }
                }
            }
        }
        if (!encontrou) {
            System.out.println("Não há moradores cadastrados.");
        }
    }

    private void visualizar() {
        Morador m = console.selecionarMorador();
        if (m == null) return;

        Apartamento a = console.buscarApartamentoDoMorador(m);
        Edificio e = a != null ? console.buscarEdificioDoApartamento(a) : null;
        Condominio c = e != null ? console.buscarCondominioDoEdificio(e) : null;

        System.out.println("\nDetalhes do Morador:");
        if (c != null && e != null && a != null) {
            System.out.printf("Localização: Condomínio %d (%s) | Edifício %d | Apto %s%n",
                    c.getNumeroIdentificacao(), c.getNome(), e.getNumeroIdentificacao(), a.getChaveIdentificacao());
        }
        System.out.println("Nome: " + m.getNome());
        System.out.println("CPF: " + m.getCpf() + " | RG: " + m.getRg());
        System.out.println("Sexo: " + m.getSexo() + " | Data de Nascimento: " + m.getDataNascimento()
                + " (" + m.getIdadeCalculada() + " anos)");
        System.out.printf("Renda Mensal: R$ %.2f | Status: %s%n", m.getRendaMensal(), m.getStatus());
    }

    private void editar() {
        Morador m = console.selecionarMorador();
        if (m == null) return;

        try {
            System.out.println("(Pressione ENTER para manter o valor atual)");
            String nome = console.lerTexto("Nome [" + m.getNome() + "]: ");
            String rg = console.lerTexto("RG [" + m.getRg() + "]: ");
            Sexo novoSexo = console.lerSexoOpcional(m.getSexo());
            String data = console.lerTexto("Data de nascimento (dd/MM/yyyy) [" + m.getDataNascimento() + "]: ");
            String rendaStr = console.lerTexto("Renda mensal [" + m.getRendaMensal() + "]: ");
            Status novoStatus = console.lerStatusOpcional(m.getStatus());

            String novoNome = nome.isEmpty() ? m.getNome() : nome;
            String novoRg = rg.isEmpty() ? m.getRg() : rg;
            String novaData = data.isEmpty() ? m.getDataNascimento() : data;
            double novaRenda = rendaStr.isEmpty() ? m.getRendaMensal() : Double.parseDouble(rendaStr.replace(",", "."));

            Morador validacao = new Morador(novoNome, m.getCpf(), novoRg, novoSexo, novaData, novaRenda);
            if (console.existeMoradorComRg(validacao.getRg(), m)) {
                System.out.println("[ERRO] Já existe outro morador cadastrado com o RG " + validacao.getRg() + ".");
                return;
            }

            m.setNome(novoNome);
            m.setRg(novoRg);
            m.setSexo(novoSexo);
            m.setDataNascimento(novaData);
            m.setRendaMensal(novaRenda);
            m.setStatus(novoStatus);
            System.out.println("[OK] Morador atualizado com sucesso.");
        } catch (NumberFormatException ex) {
            System.out.println("[ERRO] Renda mensal inválida. Digite um valor numérico.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] " + ex.getMessage());
        }
    }
}