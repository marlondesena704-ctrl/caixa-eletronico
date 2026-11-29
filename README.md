# 🏧 Caixa Eletrônico v2 — Terminal de Autoatendimento Bancário

Simulador completo de um **Terminal de Autoatendimento Bancário (ATM)** desenvolvido em **Java** aplicando os pilares da **Programação Orientada a Objetos (POO)**, acompanhado de uma **interface web interativa** para testes visuais em tempo real.

---

## 🚀 Evoluções da Versão 2 (v2)

Na primeira versão, o sistema utilizava arrays paralelos (`usuarios[]`, `senhas[]`, `saldos[]`) de forma procedural. Nesta **v2**, o projeto foi totalmente refatorado:

### 1. Arquitetura Orientada a Objetos
* **Encapsulamento (`Conta.java`):** Cada cliente agora é uma instância da classe `Conta`, que protege seus atributos (`nomeTitular`, `senha`, `saldo`) com modificadores `private` e valida todas as regras de negócio internamente.
* **Separação de Responsabilidades (`Caixa.java`):** A classe principal atua exclusivamente como a camada de controle do terminal (interação com o usuário, autenticação e gerenciamento físico do inventário de cédulas).
* **Reaproveitamento de Código:** O método `transferir()` reutiliza os métodos já validados `sacar()` e `depositar()`, evitando duplicação de regras.

### 2. Novas Funcionalidades Integradas
* **Transferência entre Contas:** Permite enviar valores entre titulares cadastrados no terminal com validação automática de saldo e destinatário.
* **Simulador de Rendimento:** Calcula projeções de investimento a juros compostos ($1\%$ ao mês) com base no valor aplicado e no prazo em meses.

### 3. Correções de Lógica
* **Prevenção de Saque sem Cédulas:** O terminal agora simula a composição das cédulas (`R$ 100`, `R$ 50`, `R$ 20`, `R$ 10`, `R$ 5` e `R$ 2`) **antes** de debitar o saldo do cliente. Caso não haja combinação exata de notas no cofre (ex.: saque de `R$ 3,00` ou falta de estoque), a operação é cancelada sem prejudicar o saldo.
* **Validação de Depósito e Saque:** Corrigida a regra que impedia depósitos maiores que o saldo atual e bloqueadas entradas negativas ou nulas.
* **Inventário Completo:** Exibição atualizada de todas as 6 denominações de cédulas do terminal (incluindo a cédula de `R$ 2,00`).

---

## 📂 Estrutura do Projeto

```text
├── Conta.java      # Modelo de domínio e regras financeiras do titular
├── Caixa.java      # Controlador do terminal via console (CLI) e estoque de cédulas
├── index.html      # Interface web interativa do ATM (Simulador visual)
└── README.md       # Documentação do projeto
```

---

## 💻 Como Executar

### Opção 1: Versão Console (Java)
Certifique-se de ter o **JDK 11+** instalado e execute no terminal:

```bash
# Compilar as classes
javac Conta.java Caixa.java

# Executar o terminal bancário
java Caixa
```

### Opção 2: Interface Web Interativa (`index.html`)
Basta abrir o arquivo `index.html` em qualquer navegador moderno (ou hospedar via **GitHub Pages**). A interface conta com:
* Visor LCD digital com fluxo completo de atendimento;
* Teclado numérico físico interativo (com teclas `ENTRA`, `CORRIGE`, `CANCELA` e `LIMPAR`);
* Dispensador animado de cédulas;
* Painel lateral com cartões de acesso rápido e monitoramento em tempo real do cofre.

---

## 🔑 Contas Fictícias Disponíveis para Teste

| Titular | Senha | Saldo Inicial |
| :--- | :---: | :---: |
| **CARLOS** | `154` | R$ 1.450,00 |
| **MARIANA** | `223` | R$ 5.200,00 |
| **LUCAS** | `359` | R$ 680,00 |
| **FERNANDA** | `254` | R$ 95,00 |
| **RICARDO** | `893` | R$ 3.850,00 |

---

## 🛠️ Tecnologias Utilizadas

* **Java (JDK 17+):** Lógica principal, encapsulamento e tratamento de exceções (`IllegalArgumentException`).
* **HTML5, Tailwind CSS & JavaScript (ES6+):** Interface web responsiva espelhando a arquitetura orientada a objetos.