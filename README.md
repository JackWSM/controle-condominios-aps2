# Controle de Condomínios

Aplicação em Java para gerenciamento de condomínios, edifícios, apartamentos (padrão e luxo) e moradores, executada via terminal com armazenamento em memória.

Projeto desenvolvido como Atividade Avaliativa N2 da disciplina de **Análise e Projeto de Sistemas II** do curso de **Tecnologia em Análise e Desenvolvimento de Sistemas (ADS)** — **IFRS Campus Feliz (2026)**.

## Integrantes

- Engels Eduardo Cenci
- Jackson Willian dos Santos de Mello

**Professor:** Franck Joy de Almeida

---

## Funcionalidades

- **Condomínios:** cadastrar, listar, visualizar detalhes (com edifícios vinculados) e editar dados e status (`ATIVO`/`INATIVO`).
- **Edifícios:** cadastrar vinculados a um condomínio ativo, listar, visualizar (com apartamentos vinculados) e editar cores, quantidade de andares e status.
- **Apartamentos:** cadastrar nos tipos **Padrão** (armários e pisos) e **Luxo** (modelo de luminárias, geladeira e fogão embutidos), listar, visualizar e editar.
- **Moradores:** cadastrar vinculados a um apartamento ativo, listar, visualizar (com idade calculada automaticamente) e editar dados, renda mensal e status.
- **Dados de demonstração:** o sistema inicia com um condomínio, um edifício, dois apartamentos (padrão e luxo) e dois moradores pré-carregados em memória para facilitar testes e apresentação.

---

## Regras de Negócio e Validações

- **Condomínio:** número de identificação positivo e único; nome, cidade e bairro obrigatórios.
- **Edifício:** número de identificação positivo e único dentro do condomínio; cores obrigatórias e quantidade de andares positiva (não podendo ser reduzida abaixo do maior andar já ocupado por apartamentos).
- **Apartamento:** identificação única por combinação `número-andar` dentro do edifício; o andar não pode ser negativo nem exceder o total de andares do edifício; atributos específicos obrigatórios.
- **Morador:** CPF (11 dígitos) e RG (mínimo 5 dígitos) únicos no sistema; data de nascimento válida no formato `dd/MM/yyyy` (não futura); renda mensal não negativa.
- **Renda Média:** calculada dinamicamente no apartamento considerando apenas moradores com status `ATIVO`.

---

## Arquitetura e Padrão de Projeto

O sistema utiliza Programação Orientada a Objetos com separação em pacotes e aplica o padrão criacional **Factory Method** para encapsular a instanciação de diferentes tipos de apartamentos (`ApartamentoPadrao` e `ApartamentoLuxo`) a partir da abstração comum `Apartamento`.

```text
controle-condominios/
├── src/
│   ├── Main.java
│   ├── factory/
│   │   ├── FabricaApartamento.java
│   │   ├── FabricaApartamentoLuxo.java
│   │   └── FabricaApartamentoPadrao.java
│   ├── model/
│   │   ├── Apartamento.java
│   │   ├── ApartamentoLuxo.java
│   │   ├── ApartamentoPadrao.java
│   │   ├── Condominio.java
│   │   ├── Edificio.java
│   │   ├── Morador.java
│   │   ├── Sexo.java
│   │   └── Status.java
│   └── view/
│       ├── ConsoleHelper.java
│       ├── MenuApartamento.java
│       ├── MenuCondominio.java
│       ├── MenuEdificio.java
│       ├── MenuMorador.java
│       └── MenuTerminal.java
├── README.md
└── .gitignore


Pré-requisitos
Java JDK (versão 17 ou superior; desenvolvido com JDK 21)

Como Compilar e Executar
Na raiz do projeto, execute:

Windows (PowerShell / CMD)
PowerShell
javac -encoding UTF-8 -d bin src\model\*.java src\factory\*.java src\view\*.java src\Main.java
java -cp bin Main
Linux / macOS
Bash
javac -encoding UTF-8 -d bin src/model/*.java src/factory/*.java src/view/*.java src/Main.java
java -cp bin Main
Navegação no Terminal
Ao iniciar a aplicação, o menu principal oferece as opções numéricas para interação direta:

1 — Gerenciar Condomínios

2 — Gerenciar Edifícios

3 — Gerenciar Apartamentos

4 — Gerenciar Moradores

0 — Sair