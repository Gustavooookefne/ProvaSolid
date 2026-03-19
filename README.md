# Sistema de Gerenciamento de Restaurante 🍽️

Um sistema Java para gerenciar funcionários, cardápio e pedidos de um restaurante, com cálculo de descontos baseado na forma de pagamento.

## 📋 Visão Geral

Este projeto implementa um sistema de gerenciamento de restaurante com as seguintes funcionalidades:

- ✅ **Gestão de Funcionários**: Cadastro e listagem de funcionários
- ✅ **Gerenciamento de Cardápio**: Controle de pratos e estoque
- ✅ **Processamento de Pedidos**: Cálculo de preços com descontos por forma de pagamento
- ✅ **Múltiplas Formas de Pagamento**: Débito, Crédito, PIX e Espécie

## 🏗️ Arquitetura do Projeto

### Estrutura de Pastas

```
org.example/
├── dto/
│   ├── Funcionario/
│   │   ├── FuncionarioRequest
│   │   └── FuncionarioResponse
│   └── Prato/
│       ├── PratoRequest
│       └── PratoResponse
├── model/
│   ├── Funcionario
│   ├── Prato
│   ├── Pedido
│   └── TipoDeDesconto
├── service/
│   ├── CalcularDesconto
│   └── formasDePagamento/
│       ├── Desconto (Interface)
│       ├── DescontoRestaurate
│       ├── Credito
│       ├── Debito
│       ├── Pix
│       ├── Especie
│       └── SemDesconto
├── View/
│   └── Funcionarios
├── Utilts/
│   └── Menu
```

## 📦 Modelos e DTOs

### Funcionario

```java
// Request (para cadastro)
FuncionarioRequest {
  - nome: String
  - cargo: String
  - salario: double
}

// Response (para retorno)
FuncionarioResponse {
  - id: long
  - nome: String
  - cargo: String
  - salario: double
}
```

**Funcionalidades:**
- Getters e setters para todos os atributos
- Construtor completo e construtor sem ID
- Método `toString()` formatado

### Prato

```java
// Request
PratoRequest {
  - nome: String
  - preco: double
  - estoque: int
}

// Response
PratoResponse {
  - id: long
  - nome: String
  - preco: double
  - estoque: int
}
```

**Funcionalidades:**
- Métodos `diminuirEstoque(int)` - reduz quantidade em estoque
- Método `adicionarEstoque(int)` - aumenta quantidade em estoque
- Método `toString()` formatado

### Pedido

```java
Pedido {
  - id: String
  - valorBruto: double
  - valorLimpo: double
  - desconto: TipoDeDesconto
  - quantidade: int
  - isPago: boolean
  - emailCliente: String
}
```

### Tipo de Desconto

Enum com as seguintes opções de pagamento:
- **DEBITO** - Sem taxa (1.0x)
- **CREDITO** - Com taxa de 5% (1.05x)
- **PIX** - Com desconto de 10% (0.90x)
- **ESPECIE** - Com desconto de 8% (0.92x)

## 💰 Sistema de Descontos

### Interface Desconto

Contrato para cálculo de valores com desconto:

```java
public interface Desconto {
    double calcular(double valorBruto);
}
```

### Implementações

| Forma de Pagamento | Taxa/Desconto | Cálculo |
|---|---|---|
| Débito | 0% | valorBruto × 1.0 |
| Crédito | +5% | valorBruto × 1.05 |
| PIX | -10% | valorBruto × 0.90 |
| Espécie | -8% | valorBruto × 0.92 |

### Classe DescontoRestaurate

Factory pattern para criar instâncias de desconto:

```java
SemDesconto desconto = DescontoRestaurate.criarDesconto(TipoDeDesconto.PIX);
double valorFinal = desconto.calcular(100.0); // Resultado: 90.0
```

### Serviço CalcularDesconto

Aplica o desconto apropriado ao pedido:

```java
CalcularDesconto calculadora = new CalcularDesconto();
Pedido pedidoComDesconto = calculadora.calcularDesconto(pedido);
```

## 🖥️ Interface do Usuário

### Menu Principal

Exibe o menu principal do sistema com as opções:
1. Gerenciar Funcionários
2. Gerenciar Cardápio (Pratos)
3. Realizar Pedido (Venda)
0. Sair

### Gerenciamento de Funcionários

Submenu com opções:
1. Cadastrar Funcionário
2. Listar Funcionários

**Fluxo de Cadastro:**
- Entrada de dados (Nome, Cargo, Salário)
- Criação de `FuncionarioRequest`
- Confirmação de sucesso

## 🚀 Como Usar

### 1. Iniciar o Sistema

```java
Menu menu = new Menu();
menu.exibirMenu();
```

### 2. Cadastrar Funcionário

```
-- GESTÃO DE FUNCIONÁRIOS --
1. Cadastrar Funcionário
2. Listar Funcionários
Opção: 1

Nome: João Silva
Cargo: Chef
Salário: 3000.00

Sucesso: Funcionário João Silva pronto para ser salvo!
```

### 3. Processar Pedido com Desconto

```java
Pedido pedido = new Pedido();
pedido.setValorBruto(100.0);
pedido.setDesconto(TipoDeDesconto.PIX);

CalcularDesconto calc = new CalcularDesconto();
Pedido processado = calc.calcularDesconto(pedido);
// valorLimpo = 90.0 (10% desconto PIX)
```

## 🔧 Requisitos Técnicos

- **Linguagem**: Java 17+
- **Paradigmas**: POO, Design Patterns (Factory, Strategy)
- **Records**: Utilizados para DTOs imutáveis

## 📝 Padrões de Design Utilizados

1. **Factory Pattern**: `DescontoRestaurate` para criar descontos
2. **Strategy Pattern**: `Desconto` interface para diferentes estratégias de cálculo
3. **DTO Pattern**: Separação entre requisições e respostas
4. **Enum Pattern**: `TipoDeDesconto` para tipos de pagamento

## ⚠️ Considerações Importantes

### Bugs Identificados

1. **Pedido.java**: Setters vazios (sem implementação)
2. **Prato.diminuirEstoque()**: Lógica incorreta - usa `estoque -= estoque` (resultado sempre zero)
3. **Prato.adicionarEstoque()**: Lógica incorreta - usa `estoque += estoque` (duplica valor)
4. **TipoDeDesconto**: Construtor não atribui o parâmetro ao campo `nome`

### Recomendações

- [ ] Implementar os setters da classe `Pedido`
- [ ] Corrigir métodos de estoque em `Prato`:
  ```java
  // Correto:
  public void diminuirEstoque(int quantidade) {
      if(quantidade > estoque) throw new RuntimeException("Estoque insuficiente");
      estoque -= quantidade; // não -estoque
  }
  
  public void adicionarEstoque(int quantidade) {
      estoque += quantidade; // não += estoque
  }
  ```
- [ ] Corrigir construtor de `TipoDeDesconto`:
  ```java
  TipoDeDesconto(String nome) {
      this.nome = nome;
  }
  ```
- [ ] Completar a implementação do submenu de Pratos
- [ ] Implementar a funcionalidade de Pedidos

## 📌 Próximas Funcionalidades

- [ ] Persistência em banco de dados (JPA/Hibernate)
- [ ] API REST com Spring Boot
- [ ] Validação de dados com Bean Validation
- [ ] Testes unitários (JUnit 5)
- [ ] Tratamento de exceções customizadas

## 👨‍💻 Autor

Gustavo

---

**Status**: Em desenvolvimento 🚧
