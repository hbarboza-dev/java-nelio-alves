# Seção 06 - Construtores, palavras this, sobrecarga, encapsulamento
## O que aprendi
- Construtores 
- Palavra this
- Sobrecarga
- Encapsulamento
- Modificadores de acesso
## Conceitos-chave
Explicações curtas com trechos de código:
```java
public Product(String name, double price, int quantity) {
    this.name = name;
    this.price = price;
    this.quantity = quantity;
```
Sintaxe de um construtor, veja como funciona:
[exemplo01](exemplo/application/Program.java)
## Exercícios
- [exercicio01](exercicio01): Criar um programa de conta bancária com:
  - Número da conta (imutável).
  - Nome do titular (alterável).
  - Saldo inicial opcional (padrão: R$ 0).
  - Depósitos aumentam o saldo.
  - Saques diminuem o saldo, com taxa de R$ 5,00.
  - O saldo pode ficar negativo.
    Exibir os dados da conta após o cadastro, depósito e saque.
- [Program.java](exercicio01/application/Program.java) 
- [Account.java](exercicio01/entities/Account.java)

- [exercicio02](exercicio02): Criar um programa de cartão da cantina com:
  - Número do cartão (imutável).
  - Nome do aluno (alterável).
  - Saldo inicial opcional (padrão: R$ 0).
  - Recargas aumentam o saldo.
  - Compras diminuem o saldo, com taxa de R$ 1,50.
  - Saldo nunca pode ficar negativo. Se insuficiente, exibir Insufficient balance! e cancelar a compra.
    Exibir os dados após o cadastro, a recarga e a compra.
  - [Program.java](exercicio02/application/Program.java)
  - [Card.java](exercicio02/entities/Card.java)
  
  - [exercicio03](exercicio03): Uma biblioteca quer controlar os exemplares de seus livros. Para cadastrar um livro, é necessário
    informar o código e o título. A quantidade de exemplares é opcional: se não for informada, o livro
    é cadastrado com 1 exemplar. Ao cadastrar, todos os exemplares começam disponíveis.
  - [Program.java](exercicio03/application/Program.java)
  - [Book.java](exercicio03/entities/Book.java)