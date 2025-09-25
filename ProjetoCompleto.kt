/**
 * PROJETO DE RECUPERAÇÃO - KOTLIN POO
 * Arquivo único com todas as classes para execução no Kotlin Playground
 * 
 * Para testar online: https://play.kotlinlang.org/
 * Copie este código completo e execute
 */

/**
 * Classe Livro que demonstra encapsulamento em Kotlin
 * Propriedades privadas com acesso controlado através de métodos públicos
 */
class Livro(
    private var titulo: String,
    private var autor: String,
    private var anoPublicacao: Int,
    private var disponivel: Boolean = true
) {
    
    // Propriedade privada para controlar o número de empréstimos
    private var numeroEmprestimos: Int = 0
    
    // Métodos públicos para acessar propriedades privadas (getters)
    fun getTitulo(): String = titulo
    
    fun getAutor(): String = autor
    
    fun getAnoPublicacao(): Int = anoPublicacao
    
    fun isDisponivel(): Boolean = disponivel
    
    fun getNumeroEmprestimos(): Int = numeroEmprestimos
    
    // Métodos públicos para modificar propriedades com validação (setters)
    fun setTitulo(novoTitulo: String) {
        if (novoTitulo.isNotBlank()) {
            titulo = novoTitulo
        } else {
            println("Erro: Título não pode estar vazio!")
        }
    }
    
    fun setAutor(novoAutor: String) {
        if (novoAutor.isNotBlank()) {
            autor = novoAutor
        } else {
            println("Erro: Autor não pode estar vazio!")
        }
    }
    
    fun setAnoPublicacao(novoAno: Int) {
        if (novoAno > 0 && novoAno <= 2024) {
            anoPublicacao = novoAno
        } else {
            println("Erro: Ano de publicação inválido!")
        }
    }
    
    // Métodos de negócio que demonstram encapsulamento
    fun emprestar(): Boolean {
        return if (disponivel) {
            disponivel = false
            numeroEmprestimos++
            println("Livro '$titulo' emprestado com sucesso!")
            true
        } else {
            println("Erro: Livro '$titulo' não está disponível para empréstimo!")
            false
        }
    }
    
    fun devolver(): Boolean {
        return if (!disponivel) {
            disponivel = true
            println("Livro '$titulo' devolvido com sucesso!")
            true
        } else {
            println("Erro: Livro '$titulo' já está disponível!")
            false
        }
    }
    
    // Método para exibir informações do livro
    fun exibirInformacoes() {
        println("=== Informações do Livro ===")
        println("Título: $titulo")
        println("Autor: $autor")
        println("Ano de Publicação: $anoPublicacao")
        println("Status: ${if (disponivel) "Disponível" else "Emprestado"}")
        println("Número de Empréstimos: $numeroEmprestimos")
        println("============================")
    }
    
    // Sobrescrita do método toString para representação em string
    override fun toString(): String {
        return "Livro(titulo='$titulo', autor='$autor', ano=$anoPublicacao, disponível=$disponivel)"
    }
}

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

/**
 * Função principal que demonstra o uso das classes Livro e ContaBancaria
 * Criando múltiplas instâncias e mostrando conceitos de POO e encapsulamento
 */
fun main() {
    println("=== PROJETO DE RECUPERAÇÃO - KOTLIN POO ===")
    println("Demonstração de Encapsulamento e Instâncias de Classes")
    println()
    
    // ========== DEMONSTRAÇÃO DA CLASSE LIVRO ==========
    println("🔸 DEMONSTRAÇÃO DA CLASSE LIVRO 🔸")
    println()
    
    // Criando três instâncias da classe Livro
    val livro1 = Livro("1984", "George Orwell", 1949)
    val livro2 = Livro("Dom Casmurro", "Machado de Assis", 1899)
    val livro3 = Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943)
    
    // Exibindo informações dos livros
    livro1.exibirInformacoes()
    livro2.exibirInformacoes()
    livro3.exibirInformacoes()
    
    // Demonstrando operações de empréstimo e devolução
    println("--- Operações de Empréstimo ---")
    livro1.emprestar()
    livro1.emprestar() // Tentativa de emprestar novamente (deve falhar)
    livro2.emprestar()
    
    println()
    println("--- Operações de Devolução ---")
    livro1.devolver()
    livro3.devolver() // Tentativa de devolver livro não emprestado (deve falhar)
    
    println()
    println("--- Demonstrando Encapsulamento com Setters ---")
    livro3.setTitulo("") // Tentativa de definir título vazio (deve falhar)
    livro3.setTitulo("O Pequeno Príncipe - Edição Especial")
    livro3.setAnoPublicacao(2025) // Ano inválido (deve falhar)
    livro3.exibirInformacoes()
    
    println()
    println("=".repeat(50))
    println()
    
    // ========== DEMONSTRAÇÃO DA CLASSE CONTA BANCÁRIA ==========
    println("🔸 DEMONSTRAÇÃO DA CLASSE CONTA BANCÁRIA 🔸")
    println()
    
    // Criando três instâncias da classe ContaBancaria
    val conta1 = ContaBancaria("12345-6", "João Silva", 1000.0)
    val conta2 = ContaBancaria("78910-1", "Maria Santos", 500.0)
    val conta3 = ContaBancaria("11213-4", "Pedro Oliveira")
    
    // Exibindo informações das contas
    conta1.exibirInformacoes()
    conta2.exibirInformacoes()
    conta3.exibirInformacoes()
    
    println()
    println("--- Operações Bancárias ---")
    
    // Demonstrando depósitos
    conta3.depositar(200.0)
    conta1.depositar(-50.0) // Valor inválido (deve falhar)
    
    println()
    
    // Demonstrando saques
    conta1.sacar(300.0)
    conta2.sacar(600.0) // Saldo insuficiente (deve falhar)
    conta3.sacar(50.0)
    
    println()
    
    // Demonstrando transferências
    conta1.transferir(100.0, conta2)
    conta3.transferir(200.0, conta1) // Saldo insuficiente (deve falhar)
    
    println()
    println("--- Estado Final das Contas ---")
    conta1.exibirInformacoes()
    conta2.exibirInformacoes()
    conta3.exibirInformacoes()
    
    println()
    println("--- Histórico de Transações ---")
    conta1.exibirHistorico()
    conta2.exibirHistorico()
    conta3.exibirHistorico()
    
    println()
    println("=".repeat(50))
    println()
    
    // ========== DEMONSTRAÇÃO DE CONCEITOS DE POO ==========
    println("🔸 CONCEITOS DE POO DEMONSTRADOS 🔸")
    println()
    println("1. ENCAPSULAMENTO:")
    println("   - Propriedades privadas nas classes Livro e ContaBancaria")
    println("   - Acesso controlado através de métodos públicos (getters/setters)")
    println("   - Validações de negócio nos métodos públicos")
    println()
    println("2. INSTÂNCIAS:")
    println("   - Múltiplas instâncias de cada classe criadas")
    println("   - Cada instância mantém seu próprio estado")
    println("   - Demonstração de que objetos são independentes")
    println()
    println("3. MÉTODOS:")
    println("   - Métodos de acesso (getters)")
    println("   - Métodos de modificação com validação (setters)")
    println("   - Métodos de negócio específicos de cada classe")
    println("   - Sobrescrita do método toString()")
    println()
    println("4. VALIDAÇÃO E CONTROLE:")
    println("   - Validações impedem estados inválidos")
    println("   - Controle de acesso protege a integridade dos dados")
    println("   - Mensagens de erro informativas")
    
    println()
    println("=== FIM DA DEMONSTRAÇÃO ===")
}