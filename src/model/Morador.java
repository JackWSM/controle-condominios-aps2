package model;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Morador {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter
            .ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private String nome;
    private String cpf;
    private String rg;
    private Sexo sexo;
    private String dataNascimento;
    private double rendaMensal;
    private Status status;

    public Morador(String nome, String cpf, String rg, Sexo sexo, String dataNascimento, double rendaMensal) {
        validarNome(nome);
        validarCpf(cpf);
        validarRg(rg);
        validarSexo(sexo);
        validarDataNascimento(dataNascimento);
        validarRenda(rendaMensal);

        this.nome = nome.trim();
        this.cpf = cpf.trim();
        this.rg = rg.trim();
        this.sexo = sexo;
        this.dataNascimento = dataNascimento.trim();
        this.rendaMensal = rendaMensal;
        this.status = Status.ATIVO;
    }

    private static void validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do morador não pode ser vazio.");
        }
    }

    private static void validarCpf(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("CPF não pode ser vazio.");
        }
        String digitos = cpf.replaceAll("\\D", "");
        if (digitos.length() != 11) {
            throw new IllegalArgumentException("CPF deve conter 11 dígitos: " + cpf);
        }
    }

    private static void validarRg(String rg) {
        if (rg == null || rg.trim().isEmpty()) {
            throw new IllegalArgumentException("RG não pode ser vazio.");
        }
        String digitos = rg.replaceAll("\\D", "");
        if (digitos.length() < 5) {
            throw new IllegalArgumentException("RG inválido (mínimo 5 dígitos): " + rg);
        }
    }

    private static void validarSexo(Sexo sexo) {
        if (sexo == null) {
            throw new IllegalArgumentException("Sexo não pode ser nulo.");
        }
    }

    private static void validarDataNascimento(String dataNascimento) {
        if (dataNascimento == null || dataNascimento.trim().isEmpty()) {
            throw new IllegalArgumentException("Data de nascimento não pode ser vazia.");
        }
        try {
            LocalDate data = LocalDate.parse(dataNascimento.trim(), FORMATO_DATA);
            if (data.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Data de nascimento não pode ser futura: " + dataNascimento);
            }
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data de nascimento inválida (use uma data real no formato dd/MM/yyyy): " + dataNascimento);
        }
    }

    private static void validarRenda(double rendaMensal) {
        if (Double.isNaN(rendaMensal) || Double.isInfinite(rendaMensal) || rendaMensal < 0) {
            throw new IllegalArgumentException("Renda mensal não pode ser negativa ou inválida: " + rendaMensal);
        }
    }

    public int getIdadeCalculada() {
        LocalDate nascimento = LocalDate.parse(this.dataNascimento, FORMATO_DATA);
        return Period.between(nascimento, LocalDate.now()).getYears();
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { validarNome(nome); this.nome = nome.trim(); }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { validarCpf(cpf); this.cpf = cpf.trim(); }

    public String getRg() { return rg; }
    public void setRg(String rg) { validarRg(rg); this.rg = rg.trim(); }

    public Sexo getSexo() { return sexo; }
    public void setSexo(Sexo sexo) { validarSexo(sexo); this.sexo = sexo; }

    public String getDataNascimento() { return dataNascimento; }

    public void setDataNascimento(String dataNascimento) {
        validarDataNascimento(dataNascimento);
        this.dataNascimento = dataNascimento.trim();
    }

    public double getRendaMensal() { return rendaMensal; }
    public void setRendaMensal(double rendaMensal) { validarRenda(rendaMensal); this.rendaMensal = rendaMensal; }

    public Status getStatus() { return status; }

    public void setStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Status não pode ser nulo.");
        }
        this.status = status;
    }

    public String getCpfNormalizado() {
        return cpf.replaceAll("\\D", "");
    }

    public String getRgNormalizado() {
        return rg.replaceAll("\\D", "");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Morador)) return false;
        Morador outro = (Morador) o;
        return getCpfNormalizado().equals(outro.getCpfNormalizado());
    }

    @Override
    public int hashCode() {
        return getCpfNormalizado().hashCode();
    }

    @Override
    public String toString() {
        return "Morador{" + nome + ", cpf=" + cpf + ", dataNascimento=" + dataNascimento + ", renda=" + rendaMensal + ", status=" + status + "}";
    }
}