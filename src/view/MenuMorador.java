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
                        System.out.printf("Apto %s (Ed. %d) | Nome: %s | CPF: %s | Sexo: %s | Nasc: %s | Status: %s%n",
                                a.getChaveIdentificacao(), e.getNumeroIdentificacao(), m.getNome(),
                                m.getCpf(), m.getSexo(), m.getDataNascimento(), m.getStatus());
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

        System.out.println("\nDetalhes do Morador:");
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
            if (!nome.isEmpty()) m.setNome(nome);

            String rg = console.lerTexto("RG [" + m.getRg() + "]: ");
            if (!rg.isEmpty()) m.setRg(rg);

            String sexoStr = console.lerTexto("Sexo (M/F) [" + m.getSexo() + "]: ");
            if (!sexoStr.isEmpty()) m.setSexo(Sexo.valueOf(sexoStr.toUpperCase()));

            String data = console.lerTexto("Data de nascimento (dd/MM/yyyy) [" + m.getDataNascimento() + "]: ");
            if (!data.isEmpty()) m.setDataNascimento(data);

            String rendaStr = console.lerTexto("Renda mensal [" + m.getRendaMensal() + "]: ");
            if (!rendaStr.isEmpty()) m.setRendaMensal(Double.parseDouble(rendaStr.replace(",", ".")));

            m.setStatus(console.lerStatusOpcional(m.getStatus()));
            System.out.println("[OK] Morador atualizado com sucesso.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] Valor inválido: " + ex.getMessage());
        }
    }
}