package view;

import factory.FabricaApartamento;
import factory.FabricaApartamentoLuxo;
import factory.FabricaApartamentoPadrao;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Apartamento;
import model.ApartamentoLuxo;
import model.ApartamentoPadrao;
import model.Condominio;
import model.Edificio;
import model.Morador;
import model.Sexo;
import model.Status;

public class MenuTerminal {
    private final Scanner scanner;
    private final List<Condominio> condominios;

    public MenuTerminal() {
        this.scanner = new Scanner(System.in);
        this.condominios = new ArrayList<>();
        carregarDadosDemonstracao();
    }

    private void carregarDadosDemonstracao() {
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
        String opcao = lerTexto("Opção desejada: ");

        switch (opcao) {
            case "1":
                menuCondominios();
                return true;
            case "2":
                menuEdificios();
                return true;
            case "3":
                menuApartamentos();
                return true;
            case "4":
                menuMoradores();
                return true;
            case "0":
                return false;
            default:
                System.out.println("[ERRO] Opção inválida.");
                return true;
        }
    }

    // ==================== CONDOMÍNIOS ====================

    private void menuCondominios() {
        while (true) {
            System.out.println("\n--- GERENCIAR CONDOMÍNIOS ---");
            System.out.println("Cadastrar condomínio  - digite 1");
            System.out.println("Listar condomínios    - digite 2");
            System.out.println("Visualizar condomínio - digite 3");
            System.out.println("Editar condomínio     - digite 4");
            System.out.println("Voltar                - digite 0");
            String opcao = lerTexto("Opção: ");

            switch (opcao) {
                case "1": cadastrarCondominio(); break;
                case "2": listarCondominios(); break;
                case "3": visualizarCondominio(); break;
                case "4": editarCondominio(); break;
                case "0": return;
                default: System.out.println("[ERRO] Opção inválida.");
            }
        }
    }

    private void cadastrarCondominio() {
        try {
            int numero = lerInt("Número de identificação: ");
            if (buscarCondominioPorNumero(numero) != null) {
                System.out.println("[ERRO] Já existe condomínio com o número " + numero + ".");
                return;
            }
            String nome = lerTexto("Nome do condomínio: ");
            String cidade = lerTexto("Cidade: ");
            String bairro = lerTexto("Bairro: ");

            Condominio novo = new Condominio(numero, nome, cidade, bairro);
            condominios.add(novo);
            System.out.println("[OK] Condomínio cadastrado com status ATIVO.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    private void listarCondominios() {
        if (condominios.isEmpty()) {
            System.out.println("Não há condomínios cadastrados.");
            return;
        }
        System.out.println("\nLista de Condomínios:");
        for (Condominio c : condominios) {
            System.out.printf("Nº %d | Nome: %s | Status: %s | Edifícios: %d%n",
                    c.getNumeroIdentificacao(), c.getNome(), c.getStatus(), c.getEdificios().size());
        }
    }

    private void visualizarCondominio() {
        Condominio c = selecionarCondominio();
        if (c == null) return;

        System.out.println("\nDetalhes do Condomínio:");
        System.out.println("Número: " + c.getNumeroIdentificacao());
        System.out.println("Nome: " + c.getNome());
        System.out.println("Cidade: " + c.getCidade() + " | Bairro: " + c.getBairro());
        System.out.println("Status: " + c.getStatus());
        System.out.println("Edifícios vinculados: " + c.getEdificios().size());
        for (Edificio e : c.getEdificios()) {
            System.out.printf("  - Edifício nº %d (%d andares, %s) [%s]%n",
                    e.getNumeroIdentificacao(), e.getAndares(), e.getCores(), e.getStatus());
        }
    }

    private void editarCondominio() {
        Condominio c = selecionarCondominio();
        if (c == null) return;

        try {
            System.out.println("(Pressione ENTER para manter o valor atual)");
            String nome = lerTexto("Nome [" + c.getNome() + "]: ");
            if (!nome.isEmpty()) c.setNome(nome);

            String cidade = lerTexto("Cidade [" + c.getCidade() + "]: ");
            if (!cidade.isEmpty()) c.setCidade(cidade);

            String bairro = lerTexto("Bairro [" + c.getBairro() + "]: ");
            if (!bairro.isEmpty()) c.setBairro(bairro);

            Status status = lerStatusOpcional(c.getStatus());
            c.setStatus(status);

            System.out.println("[OK] Condomínio atualizado com sucesso.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    // ==================== EDIFÍCIOS ====================

    private void menuEdificios() {
        while (true) {
            System.out.println("\n--- GERENCIAR EDIFÍCIOS ---");
            System.out.println("Cadastrar edifício  - digite 1");
            System.out.println("Listar edifícios    - digite 2");
            System.out.println("Visualizar edifício - digite 3");
            System.out.println("Editar edifício     - digite 4");
            System.out.println("Voltar              - digite 0");
            String opcao = lerTexto("Opção: ");

            switch (opcao) {
                case "1": cadastrarEdificio(); break;
                case "2": listarEdificios(); break;
                case "3": visualizarEdificio(); break;
                case "4": editarEdificio(); break;
                case "0": return;
                default: System.out.println("[ERRO] Opção inválida.");
            }
        }
    }

    private void cadastrarEdificio() {
        Condominio c = selecionarCondominio();
        if (c == null) return;
        if (c.getStatus() != Status.ATIVO) {
            System.out.println("[ERRO] Selecione um condomínio ATIVO para cadastrar edifícios.");
            return;
        }

        try {
            int numero = lerInt("Número de identificação do edifício: ");
            String cores = lerTexto("Cores de pintura: ");
            int andares = lerInt("Quantidade de andares: ");

            Edificio novo = new Edificio(numero, c.getNumeroIdentificacao(), cores, andares);
            c.adicionarEdificio(novo);
            System.out.println("[OK] Edifício cadastrado com status ATIVO.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    private void listarEdificios() {
        boolean encontrou = false;
        System.out.println("\nLista de Edifícios:");
        for (Condominio c : condominios) {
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

    private void visualizarEdificio() {
        Edificio e = selecionarEdificio();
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

    private void editarEdificio() {
        Edificio e = selecionarEdificio();
        if (e == null) return;

        try {
            System.out.println("(Pressione ENTER para manter o valor atual)");
            String cores = lerTexto("Cores [" + e.getCores() + "]: ");
            if (!cores.isEmpty()) e.setCores(cores);

            String andaresStr = lerTexto("Andares [" + e.getAndares() + "]: ");
            if (!andaresStr.isEmpty()) e.setAndares(Integer.parseInt(andaresStr));

            e.setStatus(lerStatusOpcional(e.getStatus()));
            System.out.println("[OK] Edifício atualizado com sucesso.");
        } catch (NumberFormatException ex) {
            System.out.println("[ERRO] Quantidade de andares inválida.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] " + ex.getMessage());
        }
    }

    // ==================== APARTAMENTOS ====================

    private void menuApartamentos() {
        while (true) {
            System.out.println("\n--- GERENCIAR APARTAMENTOS ---");
            System.out.println("Cadastrar apartamento Padrão - digite 1");
            System.out.println("Cadastrar apartamento Luxo   - digite 2");
            System.out.println("Listar apartamentos          - digite 3");
            System.out.println("Visualizar apartamento       - digite 4");
            System.out.println("Editar apartamento           - digite 5");
            System.out.println("Voltar                       - digite 0");
            String opcao = lerTexto("Opção: ");

            switch (opcao) {
                case "1": cadastrarApartamento(false); break;
                case "2": cadastrarApartamento(true); break;
                case "3": listarApartamentos(); break;
                case "4": visualizarApartamento(); break;
                case "5": editarApartamento(); break;
                case "0": return;
                default: System.out.println("[ERRO] Opção inválida.");
            }
        }
    }

    private void cadastrarApartamento(boolean luxo) {
        Edificio e = selecionarEdificio();
        if (e == null) return;
        if (e.getStatus() != Status.ATIVO) {
            System.out.println("[ERRO] Selecione um edifício ATIVO para cadastrar apartamentos.");
            return;
        }

        try {
            int numero = lerInt("Número do apartamento: ");
            int andar = lerInt("Andar (0 a " + e.getAndares() + "): ");

            FabricaApartamento fabrica;
            if (luxo) {
                String luminarias = lerTexto("Modelo de luminárias: ");
                boolean geladeira = lerSimNao("Possui geladeira embutida? (S/N): ");
                boolean fogao = lerSimNao("Possui fogão embutido? (S/N): ");
                fabrica = new FabricaApartamentoLuxo(luminarias, geladeira, fogao);
            } else {
                String armarios = lerTexto("Tipo de armários: ");
                String pisos = lerTexto("Tipo de pisos: ");
                fabrica = new FabricaApartamentoPadrao(armarios, pisos);
            }

            Apartamento novo = fabrica.criarApartamento(numero, andar, e.getNumeroIdentificacao());
            e.adicionarApartamento(novo);
            System.out.println("[OK] Apartamento " + novo.getTipoApartamento() + " cadastrado com status ATIVO.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] " + ex.getMessage());
        }
    }

    private void listarApartamentos() {
        boolean encontrou = false;
        System.out.println("\nLista de Apartamentos:");
        for (Condominio c : condominios) {
            for (Edificio e : c.getEdificios()) {
                for (Apartamento a : e.getApartamentos()) {
                    encontrou = true;
                    System.out.printf("Edifício %d | Apto nº %d (Andar %d) | Tipo: %s | Renda média: R$ %.2f | Status: %s%n",
                            e.getNumeroIdentificacao(), a.getNumeroIdentificacao(), a.getAndar(),
                            a.getTipoApartamento(), a.calcularRendaMedia(), a.getStatus());
                }
            }
        }
        if (!encontrou) {
            System.out.println("Não há apartamentos cadastrados.");
        }
    }

    private void visualizarApartamento() {
        Apartamento a = selecionarApartamento();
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

    private void editarApartamento() {
        Apartamento a = selecionarApartamento();
        if (a == null) return;

        try {
            System.out.println("(Pressione ENTER para manter o valor atual)");
            if (a instanceof ApartamentoPadrao) {
                ApartamentoPadrao p = (ApartamentoPadrao) a;
                String armarios = lerTexto("Tipo de armários [" + p.getTipoArmarios() + "]: ");
                if (!armarios.isEmpty()) p.setTipoArmarios(armarios);

                String pisos = lerTexto("Tipo de pisos [" + p.getTipoPisos() + "]: ");
                if (!pisos.isEmpty()) p.setTipoPisos(pisos);
            } else if (a instanceof ApartamentoLuxo) {
                ApartamentoLuxo l = (ApartamentoLuxo) a;
                String lum = lerTexto("Modelo de luminárias [" + l.getModeloLuminarias() + "]: ");
                if (!lum.isEmpty()) l.setModeloLuminarias(lum);

                String gel = lerTexto("Tem geladeira embutida (S/N) [" + (l.isTemGeladeira() ? "S" : "N") + "]: ");
                if (!gel.isEmpty()) l.setTemGeladeira(gel.equalsIgnoreCase("S"));

                String fog = lerTexto("Tem fogão embutido (S/N) [" + (l.isTemFogao() ? "S" : "N") + "]: ");
                if (!fog.isEmpty()) l.setTemFogao(fog.equalsIgnoreCase("S"));
            }

            a.setStatus(lerStatusOpcional(a.getStatus()));
            System.out.println("[OK] Apartamento atualizado com sucesso.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] " + ex.getMessage());
        }
    }

    // ==================== MORADORES ====================

    private void menuMoradores() {
        while (true) {
            System.out.println("\n--- GERENCIAR MORADORES ---");
            System.out.println("Cadastrar morador  - digite 1");
            System.out.println("Listar moradores   - digite 2");
            System.out.println("Visualizar morador - digite 3");
            System.out.println("Editar morador     - digite 4");
            System.out.println("Voltar             - digite 0");
            String opcao = lerTexto("Opção: ");

            switch (opcao) {
                case "1": cadastrarMorador(); break;
                case "2": listarMoradores(); break;
                case "3": visualizarMorador(); break;
                case "4": editarMorador(); break;
                case "0": return;
                default: System.out.println("[ERRO] Opção inválida.");
            }
        }
    }

    private void cadastrarMorador() {
        Apartamento a = selecionarApartamento();
        if (a == null) return;
        if (a.getStatus() != Status.ATIVO) {
            System.out.println("[ERRO] Selecione um apartamento ATIVO para cadastrar moradores.");
            return;
        }

        try {
            String nome = lerTexto("Nome completo: ");
            String cpf = lerTexto("CPF (11 dígitos): ");
            String rg = lerTexto("RG (mínimo 5 dígitos): ");
            Sexo sexo = lerSexo();
            String dataNasc = lerTexto("Data de nascimento (dd/MM/yyyy): ");
            double renda = lerDouble("Renda mensal (ex: 3500.00): ");

            Morador novo = new Morador(nome, cpf, rg, sexo, dataNasc, renda);
            a.adicionarMorador(novo);
            System.out.println("[OK] Morador cadastrado com status ATIVO.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] " + ex.getMessage());
        }
    }

    private void listarMoradores() {
        boolean encontrou = false;
        System.out.println("\nLista de Moradores:");
        for (Condominio c : condominios) {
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

    private void visualizarMorador() {
        Morador m = selecionarMorador();
        if (m == null) return;

        System.out.println("\nDetalhes do Morador:");
        System.out.println("Nome: " + m.getNome());
        System.out.println("CPF: " + m.getCpf() + " | RG: " + m.getRg());
        System.out.println("Sexo: " + m.getSexo() + " | Data de Nascimento: " + m.getDataNascimento()
                + " (" + m.getIdadeCalculada() + " anos)");
        System.out.printf("Renda Mensal: R$ %.2f | Status: %s%n", m.getRendaMensal(), m.getStatus());
    }

    private void editarMorador() {
        Morador m = selecionarMorador();
        if (m == null) return;

        try {
            System.out.println("(Pressione ENTER para manter o valor atual)");
            String nome = lerTexto("Nome [" + m.getNome() + "]: ");
            if (!nome.isEmpty()) m.setNome(nome);

            String rg = lerTexto("RG [" + m.getRg() + "]: ");
            if (!rg.isEmpty()) m.setRg(rg);

            String sexoStr = lerTexto("Sexo (M/F) [" + m.getSexo() + "]: ");
            if (!sexoStr.isEmpty()) m.setSexo(Sexo.valueOf(sexoStr.toUpperCase()));

            String data = lerTexto("Data de nascimento (dd/MM/yyyy) [" + m.getDataNascimento() + "]: ");
            if (!data.isEmpty()) m.setDataNascimento(data);

            String rendaStr = lerTexto("Renda mensal [" + m.getRendaMensal() + "]: ");
            if (!rendaStr.isEmpty()) m.setRendaMensal(Double.parseDouble(rendaStr.replace(",", ".")));

            m.setStatus(lerStatusOpcional(m.getStatus()));
            System.out.println("[OK] Morador atualizado com sucesso.");
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERRO] Valor inválido: " + ex.getMessage());
        }
    }

    // ==================== AUXILIARES DE SELEÇÃO E LEITURA ====================

    private Condominio buscarCondominioPorNumero(int numero) {
        for (Condominio c : condominios) {
            if (c.getNumeroIdentificacao() == numero) return c;
        }
        return null;
    }

    private Condominio selecionarCondominio() {
        listarCondominios();
        if (condominios.isEmpty()) return null;
        int numero = lerInt("Digite o número do condomínio: ");
        Condominio c = buscarCondominioPorNumero(numero);
        if (c == null) System.out.println("[ERRO] Condomínio não encontrado.");
        return c;
    }

    private Edificio selecionarEdificio() {
        Condominio c = selecionarCondominio();
        if (c == null) return null;
        if (c.getEdificios().isEmpty()) {
            System.out.println("Este condomínio não possui edifícios cadastrados.");
            return null;
        }
        for (Edificio e : c.getEdificios()) {
            System.out.printf("Edifício nº %d | Andares: %d | Status: %s%n",
                    e.getNumeroIdentificacao(), e.getAndares(), e.getStatus());
        }
        int numero = lerInt("Digite o número do edifício: ");
        for (Edificio e : c.getEdificios()) {
            if (e.getNumeroIdentificacao() == numero) return e;
        }
        System.out.println("[ERRO] Edifício não encontrado.");
        return null;
    }

    private Apartamento selecionarApartamento() {
        Edificio e = selecionarEdificio();
        if (e == null) return null;
        if (e.getApartamentos().isEmpty()) {
            System.out.println("Este edifício não possui apartamentos cadastrados.");
            return null;
        }
        for (Apartamento a : e.getApartamentos()) {
            System.out.printf("Apto nº %d | Andar: %d | Tipo: %s | Status: %s%n",
                    a.getNumeroIdentificacao(), a.getAndar(), a.getTipoApartamento(), a.getStatus());
        }
        int numero = lerInt("Digite o número do apartamento: ");
        int andar = lerInt("Digite o andar do apartamento: ");
        String chave = numero + "-" + andar;
        for (Apartamento a : e.getApartamentos()) {
            if (a.getChaveIdentificacao().equals(chave)) return a;
        }
        System.out.println("[ERRO] Apartamento não encontrado.");
        return null;
    }

    private Morador selecionarMorador() {
        Apartamento a = selecionarApartamento();
        if (a == null) return null;
        if (a.getMoradores().isEmpty()) {
            System.out.println("Este apartamento não possui moradores cadastrados.");
            return null;
        }
        for (Morador m : a.getMoradores()) {
            System.out.printf("Nome: %s | CPF: %s | Status: %s%n", m.getNome(), m.getCpf(), m.getStatus());
        }
        String cpf = lerTexto("Digite o CPF do morador: ").replaceAll("\\D", "");
        for (Morador m : a.getMoradores()) {
            if (m.getCpfNormalizado().equals(cpf)) return m;
        }
        System.out.println("[ERRO] Morador não encontrado.");
        return null;
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("[ERRO] Digite um número inteiro válido.");
            }
        }
    }

    private double lerDouble(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(mensagem).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("[ERRO] Digite um valor numérico válido.");
            }
        }
    }

    private boolean lerSimNao(String mensagem) {
        while (true) {
            String resp = lerTexto(mensagem);
            if (resp.equalsIgnoreCase("S")) return true;
            if (resp.equalsIgnoreCase("N")) return false;
            System.out.println("[ERRO] Digite S para Sim ou N para Não.");
        }
    }

    private Sexo lerSexo() {
        while (true) {
            String s = lerTexto("Sexo (M/F): ").toUpperCase();
            if (s.equals("M")) return Sexo.M;
            if (s.equals("F")) return Sexo.F;
            System.out.println("[ERRO] Digite M ou F.");
        }
    }

    private Status lerStatusOpcional(Status atual) {
        String s = lerTexto("Status (ATIVO/INATIVO) [" + atual + "]: ").toUpperCase();
        if (s.isEmpty()) return atual;
        return Status.valueOf(s);
    }
}