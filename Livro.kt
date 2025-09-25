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