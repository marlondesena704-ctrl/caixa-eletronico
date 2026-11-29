public class Conta {

    private String nomeTitular;
    private int senha;
    private double saldo;

    public Conta(String nomeTitular, int senha, double saldo) {
        setNomeTitular(nomeTitular);
        setSenha(senha);
        setSaldo(saldo);
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        if (nomeTitular == null || nomeTitular.isBlank()) {
            throw new IllegalArgumentException("Nome do titular inválido.");
        }
        this.nomeTitular = nomeTitular.trim().toUpperCase();
    }

    public int getSenha() {
        return senha;
    }

    public void setSenha(int senha) {
        if (senha < 100 || senha > 999) {
            throw new IllegalArgumentException("A senha deve conter exatamente 3 dígitos.");
        }
        this.senha = senha;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("O saldo não pode ser negativo.");
        }
        this.saldo = saldo;
    }

    public boolean autenticar(int senhaInformada) {
        return this.senha == senhaInformada;
    }

    public void sacar(double valorSaque) {
        if (valorSaque <= 0) {
            throw new IllegalArgumentException("O valor para saque deve ser maior que zero.");
        }
        if (valorSaque > this.saldo) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar o saque.");
        }
        setSaldo(this.saldo - valorSaque);
    }

    public void depositar(double valorDeposito) {
        if (valorDeposito <= 0) {
            throw new IllegalArgumentException("O valor de depósito deve ser maior que zero.");
        }
        setSaldo(this.saldo + valorDeposito);
    }

    public void transferir(Conta contaDestino, double valorTransferencia) {
        if (contaDestino == null) {
            throw new IllegalArgumentException("Conta de destino não encontrada.");
        }
        if (contaDestino == this) {
            throw new IllegalArgumentException("Não é possível transferir para a mesma conta.");
        }
        this.sacar(valorTransferencia);
        contaDestino.depositar(valorTransferencia);
    }

    public double simularInvestimento(double valorInvestido, int tempoInvestimentoMeses) {
        if (valorInvestido <= 0 || tempoInvestimentoMeses <= 0) {
            throw new IllegalArgumentException("O valor ou prazo informado para simulação é inválido.");
        }
        return valorInvestido * Math.pow(1.01, tempoInvestimentoMeses);
    }

    @Override
    public String toString() {
        return String.format("%s (Saldo: R$ %.2f)", nomeTitular, saldo);
    }
}