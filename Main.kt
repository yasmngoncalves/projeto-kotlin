/**
 * Arquivo principal que demonstra o uso das classes Livro e ContaBancaria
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