/**
 * Classe ContaBancaria que demonstra encapsulamento em Kotlin
 * Controla o acesso ao saldo e operações bancárias através de métodos públicos
 */
class ContaBancaria(
    private val numeroConta: String,
    private val titular: String,
    private var saldo: Double = 0.0
) {
    
    // Propriedade privada para histórico de transações
    private val historicoTransacoes = mutableListOf<String>()
    
    // Métodos públicos para acessar propriedades privadas (getters)
    fun getNumeroConta(): String = numeroConta
    
    fun getTitular(): String = titular
    
    fun getSaldo(): Double = saldo
    
    fun getHistoricoTransacoes(): List<String> = historicoTransacoes.toList()
    
    // Método para depositar dinheiro com validação
    fun depositar(valor: Double): Boolean {
        return if (valor > 0) {
            saldo += valor
            historicoTransacoes.add("Depósito: +R$ ${"%.2f".format(valor)} | Saldo: R$ ${"%.2f".format(saldo)}")
            println("Depósito de R$ ${"%.2f".format(valor)} realizado com sucesso!")
            println("Saldo atual: R$ ${"%.2f".format(saldo)}")
            true
        } else {
            println("Erro: Valor de depósito deve ser positivo!")
            false
        }
    }
    
    // Método para sacar dinheiro com validação
    fun sacar(valor: Double): Boolean {
        return when {
            valor <= 0 -> {
                println("Erro: Valor de saque deve ser positivo!")
                false
            }
            valor > saldo -> {
                println("Erro: Saldo insuficiente! Saldo atual: R$ ${"%.2f".format(saldo)}")
                false
            }
            else -> {
                saldo -= valor
                historicoTransacoes.add("Saque: -R$ ${"%.2f".format(valor)} | Saldo: R$ ${"%.2f".format(saldo)}")
                println("Saque de R$ ${"%.2f".format(valor)} realizado com sucesso!")
                println("Saldo atual: R$ ${"%.2f".format(saldo)}")
                true
            }
        }
    }
    
    // Método para transferir dinheiro para outra conta
    fun transferir(valor: Double, contaDestino: ContaBancaria): Boolean {
        return if (sacar(valor)) {
            contaDestino.depositar(valor)
            historicoTransacoes.add("Transferência enviada: -R$ ${"%.2f".format(valor)} para conta ${contaDestino.numeroConta}")
            contaDestino.historicoTransacoes.add("Transferência recebida: +R$ ${"%.2f".format(valor)} de conta $numeroConta")
            println("Transferência de R$ ${"%.2f".format(valor)} para conta ${contaDestino.numeroConta} realizada com sucesso!")
            true
        } else {
            false
        }
    }
    
    // Método para exibir informações da conta
    fun exibirInformacoes() {
        println("=== Informações da Conta ===")
        println("Número da Conta: $numeroConta")
        println("Titular: $titular")
        println("Saldo: R$ ${"%.2f".format(saldo)}")
        println("============================")
    }
    
    // Método para exibir histórico de transações
    fun exibirHistorico() {
        println("=== Histórico de Transações - Conta $numeroConta ===")
        if (historicoTransacoes.isEmpty()) {
            println("Nenhuma transação realizada.")
        } else {
            historicoTransacoes.forEachIndexed { index, transacao ->
                println("${index + 1}. $transacao")
            }
        }
        println("================================================")
    }
    
    // Sobrescrita do método toString
    override fun toString(): String {
        return "ContaBancaria(numero='$numeroConta', titular='$titular', saldo=R$ ${"%.2f".format(saldo)})"
    }
}