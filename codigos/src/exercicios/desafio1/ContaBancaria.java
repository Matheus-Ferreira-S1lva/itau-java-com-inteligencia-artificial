package exercicios.desafio1;

public class ContaBancaria {
    private Double saldo;
    private Double chequeEspecial;
    private double taxaPendente = 0.0;

    public ContaBancaria(Double saldo) {

        if (saldo == null || !Double.isFinite(saldo) || saldo < 0) {
            throw new IllegalArgumentException("O saldo inicial deve ser um valor válido e não negativo.");
        }

        this.saldo = saldo;

        if (saldo <= 500.0) {
            this.chequeEspecial = 50.0;
        } else {
            this.chequeEspecial = saldo * 0.5;
        }

    }

    public Double getSaldo() {
        return saldo;
    }

    public Double getChequeEspecial() {
        return chequeEspecial;
    }

    public void depositar(double valor){
        if (valor <= 0){
            throw new IllegalArgumentException("Valor invalido");
        }

        if (!Double.isFinite(valor)) {
            throw new IllegalArgumentException("Valor invalido");
        }

        // Exemplo de ideia: valor = taxaDeposito(valor);
        // ATENÇÃO EXTRA: Pense no que acontece se o cliente depositar um valor menor que a dívida + taxa
        // (para não cobrar os 20% duas vezes sobre a mesma dívida em depósitos picados).
        if (this.taxaPendente > 0) {
            if ( valor >= this.taxaPendente) {
                valor -= this.taxaPendente;
                this.taxaPendente = 0;
                this.saldo += valor;
            } else {
                this.taxaPendente -= valor;
            }
        } else {
            this.saldo += valor;
        }
    }

    //consulta o limite do cheque especial
    public void consultarChequeEspecial() {
        double disponivel = chequeEspecial - Math.max(0, -saldo);
        System.out.println("Limite total R$" + chequeEspecial + " Limite utilizado R$" + (chequeEspecial - disponivel) + " Limite disponivel R$" + disponivel);
    }

    private void processarDebito(double valor) {
        validarTransacao(valor);
        //Calculo da divida
        //Calculo a divida que eu devia antes
        double dividaAntes = Math.max(0, -this.saldo);
        this.saldo -= valor;
        //Calculo que eu devo agora
        double dividaDepois = Math.max(0, -this.saldo);
        double usadoAgora = dividaDepois - dividaAntes;
        this.taxaPendente += usadoAgora * 0.2;
    }

    public void sacar(double valor) {
        validarTransacao(valor);

        processarDebito(valor);

        System.out.println("Saque realizado com sucesso no valor de R$ " + valor);
    }

    private void validarTransacao(double valor) {

        if (valor <= 0){
            throw new IllegalArgumentException("Valor invalido");
        }

        if (!Double.isFinite(valor)) {
            throw new IllegalArgumentException("Valor invalido");
        }

        if (valor > this.saldo + this.chequeEspecial){
            throw new IllegalArgumentException("Saldo insuficiente");
        }

    }

    public void pagarBoleto(double valor){
        validarTransacao(valor);
        processarDebito(valor);

        System.out.println("Boleto pagado com sucesso no valor de R$" + valor);
    }

    public boolean estarUsandoChequeEspecial(){
        return this.saldo < 0;
    }
}
