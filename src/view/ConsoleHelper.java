package view;

import java.util.List;
import java.util.Scanner;
import model.Apartamento;
import model.Condominio;
import model.Edificio;
import model.Morador;
import model.Sexo;
import model.Status;

public class ConsoleHelper {
    private final Scanner scanner;
    private final List<Condominio> condominios;

    public ConsoleHelper(Scanner scanner, List<Condominio> condominios) {
        this.scanner = scanner;
        this.condominios = condominios;
    }

    public List<Condominio> getCondominios() {
        return condominios;
    }

    // ==================== BUSCA E SELEÇÃO ====================

    public Condominio buscarCondominioPorNumero(int numero) {
        for (Condominio c : condominios) {
            if (c.getNumeroIdentificacao() == numero) return c;
        }
        return null;
    }

    public Condominio buscarCondominioDoEdificio(Edificio edificio) {
        for (Condominio c : condominios) {
            if (c.getEdificios().contains(edificio)) return c;
        }
        return null;
    }

    public Edificio buscarEdificioDoApartamento(Apartamento apartamento) {
        for (Condominio c : condominios) {
            for (Edificio e : c.getEdificios()) {
                if (e.getApartamentos().contains(apartamento)) return e;
            }
        }
        return null;
    }

    public Apartamento buscarApartamentoDoMorador(Morador morador) {
        for (Condominio c : condominios) {
            for (Edificio e : c.getEdificios()) {
                for (Apartamento a : e.getApartamentos()) {
                    if (a.getMoradores().contains(morador)) return a;
                }
            }
        }
        return null;
    }

    public boolean existeMoradorComCpf(String cpf, Morador ignorar) {
        String cpfNormalizado = cpf.replaceAll("\\D", "");
        for (Condominio c : condominios) {
            for (Edificio e : c.getEdificios()) {
                for (Apartamento a : e.getApartamentos()) {
                    for (Morador m : a.getMoradores()) {
                        if (m != ignorar && m.getCpfNormalizado().equals(cpfNormalizado)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean existeMoradorComRg(String rg, Morador ignorar) {
        String rgNormalizado = rg.replaceAll("\\D", "");
        for (Condominio c : condominios) {
            for (Edificio e : c.getEdificios()) {
                for (Apartamento a : e.getApartamentos()) {
                    for (Morador m : a.getMoradores()) {
                        if (m != ignorar && m.getRgNormalizado().equals(rgNormalizado)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void exibirListaCondominios() {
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

    public Condominio selecionarCondominio() {
        exibirListaCondominios();
        if (condominios.isEmpty()) return null;
        int numero = lerInt("Digite o número do condomínio: ");
        Condominio c = buscarCondominioPorNumero(numero);
        if (c == null) System.out.println("[ERRO] Condomínio não encontrado.");
        return c;
    }

    public Edificio selecionarEdificio() {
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

    public Apartamento selecionarApartamento() {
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

    public Morador selecionarMorador() {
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

    // ==================== LEITURA DE DADOS ====================

    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    public int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("[ERRO] Digite um número inteiro válido.");
            }
        }
    }

    public double lerDouble(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(mensagem).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("[ERRO] Digite um valor numérico válido.");
            }
        }
    }

    public boolean lerSimNao(String mensagem) {
        while (true) {
            String resp = lerTexto(mensagem);
            if (resp.equalsIgnoreCase("S")) return true;
            if (resp.equalsIgnoreCase("N")) return false;
            System.out.println("[ERRO] Digite S para Sim ou N para Não.");
        }
    }

    public boolean lerSimNaoOpcional(String mensagem, boolean atual) {
        while (true) {
            String resp = lerTexto(mensagem + " [" + (atual ? "S" : "N") + "]: ");
            if (resp.isEmpty()) return atual;
            if (resp.equalsIgnoreCase("S")) return true;
            if (resp.equalsIgnoreCase("N")) return false;
            System.out.println("[ERRO] Digite S para Sim, N para Não ou pressione ENTER para manter.");
        }
    }

    public Sexo lerSexo() {
        while (true) {
            String s = lerTexto("Sexo (M/F): ").toUpperCase();
            if (s.equals("M")) return Sexo.M;
            if (s.equals("F")) return Sexo.F;
            System.out.println("[ERRO] Digite M ou F.");
        }
    }

    public Sexo lerSexoOpcional(Sexo atual) {
        while (true) {
            String s = lerTexto("Sexo (M/F) [" + atual + "]: ").toUpperCase();
            if (s.isEmpty()) return atual;
            if (s.equals("M")) return Sexo.M;
            if (s.equals("F")) return Sexo.F;
            System.out.println("[ERRO] Digite M, F ou pressione ENTER para manter.");
        }
    }

    public Status lerStatusOpcional(Status atual) {
        while (true) {
            String s = lerTexto("Status (ATIVO/INATIVO) [" + atual + "]: ").toUpperCase();
            if (s.isEmpty()) return atual;
            if (s.equals("ATIVO")) return Status.ATIVO;
            if (s.equals("INATIVO")) return Status.INATIVO;
            System.out.println("[ERRO] Digite ATIVO, INATIVO ou pressione ENTER para manter.");
        }
    }
}