# Projeto de Recuperação - Kotlin POO

## 📋 Descrição do Projeto

Este projeto foi desenvolvido como atividade de recuperação para demonstrar conceitos de **Programação Orientada a Objetos (POO)** em Kotlin. O projeto contém duas classes principais que exemplificam o **encapsulamento** e o uso de **múltiplas instâncias**.

## 🎯 Objetivos

- Demonstrar conceitos fundamentais de POO em Kotlin
- Implementar encapsulamento através de propriedades privadas e métodos públicos
- Criar múltiplas instâncias das classes desenvolvidas
- Aplicar validações de negócio e controle de acesso aos dados

## 🏗️ Estrutura do Projeto

```
atv-kotlin-poo/
├── Livro.kt           # Classe que representa um livro de biblioteca
├── ContaBancaria.kt   # Classe que representa uma conta bancária
├── Main.kt            # Arquivo principal com demonstrações
└── README.md          # Este arquivo
```

## 📚 Classes Implementadas

### 1. Classe Livro

**Propriedades Privadas:**
- `titulo`: String - Título do livro
- `autor`: String - Autor do livro
- `anoPublicacao`: Int - Ano de publicação
- `disponivel`: Boolean - Status de disponibilidade
- `numeroEmprestimos`: Int - Contador de empréstimos

**Métodos Públicos:**
- Getters para todas as propriedades
- Setters com validação para título, autor e ano
- `emprestar()`: Empresta o livro se disponível
- `devolver()`: Devolve o livro emprestado
- `exibirInformacoes()`: Mostra dados do livro

### 2. Classe ContaBancaria

**Propriedades Privadas:**
- `numeroConta`: String - Número da conta (imutável)
- `titular`: String - Nome do titular (imutável)
- `saldo`: Double - Saldo da conta
- `historicoTransacoes`: Lista de transações

**Métodos Públicos:**
- Getters para propriedades relevantes
- `depositar(valor)`: Adiciona valor ao saldo
- `sacar(valor)`: Remove valor do saldo com validação
- `transferir(valor, conta)`: Transfere dinheiro entre contas
- `exibirInformacoes()`: Mostra dados da conta
- `exibirHistorico()`: Mostra histórico de transações

## 🔒 Conceitos de POO Demonstrados

### 1. **Encapsulamento**
- **Propriedades privadas**: Todos os atributos são privados, impedindo acesso direto
- **Métodos públicos**: Acesso controlado através de getters e setters
- **Validações**: Métodos públicos incluem validações de negócio
- **Proteção de dados**: Estado interno protegido contra modificações inválidas

### 2. **Instâncias**
- **Múltiplos objetos**: Criação de 3 instâncias de cada classe
- **Estado independente**: Cada objeto mantém seu próprio estado
- **Comportamento individual**: Operações em um objeto não afetam outros

### 3. **Métodos e Comportamentos**
- **Métodos de acesso**: Getters para leitura segura de propriedades
- **Métodos de modificação**: Setters com validação para alteração segura
- **Métodos de negócio**: Operações específicas do domínio (emprestar, sacar, etc.)
- **Sobrescrita de métodos**: Implementação personalizada do `toString()`

## 🚀 Como Executar

### Pré-requisitos
- Kotlin instalado no sistema
- JVM (Java Virtual Machine)

### Opções de Execução

#### Opção 1: Com Kotlin instalado localmente
1. Compile os arquivos Kotlin:
```bash
kotlinc *.kt -include-runtime -d projeto.jar
```

2. Execute o programa:
```bash
java -jar projeto.jar
```

#### Opção 2: Kotlin Playground Online
Se você não tem Kotlin instalado, pode testar o código online:

1. Acesse: https://play.kotlinlang.org/
2. Copie o conteúdo dos arquivos `.kt` para o playground
3. Execute diretamente no navegador

#### Opção 3: IntelliJ IDEA ou Android Studio
1. Abra o projeto em uma IDE que suporte Kotlin
2. Execute o arquivo `Main.kt` diretamente
3. Veja a saída no console da IDE

### Estrutura para Execução Online
Para facilitar a execução no Kotlin Playground, você pode copiar todo o código em um único arquivo:

## 📊 Exemplo de Saída

O programa demonstra:

1. **Criação de instâncias** das classes Livro e ContaBancaria
2. **Operações de empréstimo** e devolução de livros
3. **Operações bancárias** (depósito, saque, transferência)
4. **Validações** e tratamento de erros
5. **Histórico de transações** e informações detalhadas
6. **Resumo dos conceitos** de POO aplicados

## 🎓 Conceitos Acadêmicos Aplicados

### Encapsulamento
- **Definição**: Ocultação dos detalhes internos de implementação
- **Implementação**: Propriedades privadas + métodos públicos
- **Benefícios**: Controle de acesso, validação, manutenibilidade

### Instanciação
- **Definição**: Criação de objetos a partir de uma classe
- **Implementação**: Múltiplos objetos com estados independentes
- **Benefícios**: Reutilização de código, organização, modularidade

### Validação de Dados
- **Definição**: Verificação de integridade dos dados
- **Implementação**: Validações nos setters e métodos de negócio
- **Benefícios**: Consistência, confiabilidade, robustez

## 👨‍💻 Autor

Projeto desenvolvido para atividade de recuperação do curso de Kotlin/POO.

---

**Nota**: Este projeto demonstra conceitos fundamentais de POO em Kotlin de forma prática e educativa, cumprindo todos os requisitos solicitados na atividade de recuperação.