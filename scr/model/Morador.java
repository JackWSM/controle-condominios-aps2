package model;

public class Morador {
    private String nome;
    private String cpf;
    private String rg;
    private Sexo sexo;
    private int idade;
    private double rendaMensal;
    private Status status;

    public Morador(String nome, String cpf, String rg, Sexo sexo, int idade, double rendaMensal) {
        validarNome(nome);
        validarCpf(cpf);
        validarRg(rg);
        validarSexo(sexo);
        validarIdade(idade);
        validarRenda(rendaMensal);

        this.nome = nome.trim();
        this.cpf = cpf.trim();
        this.rg = rg.trim();
        this.sexo = sexo;
        this.idade = idade;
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

    private static void validarIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("Idade não pode ser negativa: " + idade);
        }
    }

    private static void validarRenda(double rendaMensal) {
        if (rendaMensal < 0) {
            throw new IllegalArgumentException("Renda mensal não pode ser negativa: " + rendaMensal);
        }
    }

    // ----- validação nos setters -----

    public String getNome() { return nome; }
    public void setNome(String nome) { validarNome(nome); this.nome = nome.trim(); }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { validarCpf(cpf); this.cpf = cpf.trim(); }

    public String getRg() { return rg; }
    public void setRg(String rg) { validarRg(rg); this.rg = rg.trim(); }

    public Sexo getSexo() { return sexo; }
    public void setSexo(Sexo sexo) { validarSexo(sexo); this.sexo = sexo; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { validarIdade(idade); this.idade = idade; }

    public double getRendaMensal() { return rendaMensal; }
    public void setRendaMensal(double rendaMensal) { validarRenda(rendaMensal); this.rendaMensal = rendaMensal; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    // ---- Somente digitos no CPF -----
    public String getCpfNormalizado() {
        return cpf.replaceAll("\\D", "");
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
        return "Morador{" + nome + ", cpf=" + cpf + ", idade=" + idade + ", renda=" + rendaMensal + ", status=" + status + "}";
    }
}