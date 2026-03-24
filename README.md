# Sistema de Biblioteca em Java

Este projeto é uma implementação simples de um sistema de biblioteca utilizando Programação Orientada a Objetos (POO) em Java.

## Conceitos aplicados

* Encapsulamento (uso de atributos `private` e getters)
* Abstração
* Associação entre classes
* Separação de responsabilidades entre classes

## Estrutura do sistema

O sistema é composto por três classes principais:

### Livro

Representa um livro da biblioteca.

**Atributos:**

* título
* autor
* ano
* disponibilidade

**Métodos:**

* `emprestar()` – marca o livro como indisponível
* `devolver()` – marca o livro como disponível
* getters para acesso aos atributos

O próprio objeto Livro é responsável por controlar seu estado, evitando alterações diretas externas.

---

### Usuario

Representa um usuário da biblioteca.

**Atributos:**

* nome
* id
* lista de livros emprestados

**Métodos:**

* `emprestarLivro(Livro livro)` – realiza o empréstimo de um livro
* `devolverLivro(Livro livro)` – devolve um livro

O usuário gerencia apenas sua lista de livros, enquanto o controle de disponibilidade é feito pelo livro.

---

### Biblioteca

Responsável por gerenciar os dados do sistema.

**Atributos:**

* lista de livros
* lista de usuários

**Métodos:**

* `adicionarLivro(...)` – adiciona novos livros
* `cadastrarUsuarios(...)` – cadastra usuários
* `procurarLivros(String titulo)` – verifica o status de um livro
* `listarDisponiveis()` – lista os livros disponíveis

## Funcionamento

* Um usuário pode emprestar um livro apenas se ele estiver disponível
* Um livro emprestado não pode ser emprestado novamente até ser devolvido
* O controle de disponibilidade é feito pela classe Livro
* A biblioteca atua como gerenciadora dos objetos

## Possíveis melhorias

* Implementar herança (ex: tipos diferentes de usuários)
* Definir limite de empréstimos por usuário
* Criar interface para itens emprestáveis
* Adicionar interação via console
* Persistência de dados

## Objetivo

Este projeto foi desenvolvido com o objetivo de praticar conceitos fundamentais de Programação Orientada a Objetos em Java.
