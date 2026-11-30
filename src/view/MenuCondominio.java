package view;

import model.Condominio;
import model.Edificio;
import model.Status;

public class MenuCondominio {
    private final ConsoleHelper console;

    public MenuCondominio(ConsoleHelper console) {
        this.console = console;
    }

    public void exibir() {
        while (true) {
            System.out.println("\n--- GERENCIAR CONDOMÍNIOS ---");
            System.out.println("Cadastrar condomínio  - digite 1");
            System.out.println("Listar condomínios    - digite 2");
            System.out.println("Visualizar condomínio - digite 3");
            System.out.println("Editar condomínio     - digite 4");
            System.out.println("Voltar                - digite 0");
            String opcao = console.lerTexto("Opção: ");

            switch (opcao) {
                case "1": cadastrar(); break;
                case "2": console.exibirListaCondominios(); break;
                case "3": visualizar(); break;
                case "4": editar(); break;
                case "0": return;
                default: System.out.println("[ERRO] Opção inválida.");
            }
        }
    }

    private void cadastrar() {
        try {
            int numero = console.lerInt("Número de identificação: ");
            if (console.buscarCondominioPorNumero(numero) != null) {
                System.out.println("[ERRO] Já existe condomínio com o número " + numero + ".");
                return;
            }
            String nome = console.lerTexto("Nome do condomínio: ");
            String cidade = console.lerTexto("Cidade: ");
            String bairro = console.lerTexto("Bairro: ");

            Condominio novo = new Condominio(numero, nome, cidade, bairro);
            console.getCondominios().add(novo);
            System.out.println("[OK] Condomínio cadastrado com status ATIVO.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    private void visualizar() {
        Condominio c = console.selecionarCondominio();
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

    private void editar() {
        Condominio c = console.selecionarCondominio();
        if (c == null) return;

        try {
            System.out.println("(Pressione ENTER para manter o valor atual)");
            String nome = console.lerTexto("Nome [" + c.getNome() + "]: ");
            if (!nome.isEmpty()) c.setNome(nome);

            String cidade = console.lerTexto("Cidade [" + c.getCidade() + "]: ");
            if (!cidade.isEmpty()) c.setCidade(cidade);

            String bairro = console.lerTexto("Bairro [" + c.getBairro() + "]: ");
            if (!bairro.isEmpty()) c.setBairro(bairro);

            Status status = console.lerStatusOpcional(c.getStatus());
            c.setStatus(status);

            System.out.println("[OK] Condomínio atualizado com sucesso.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
}