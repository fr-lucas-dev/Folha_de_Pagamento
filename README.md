# 📄 Relatório do Projeto: Sistema de Folha de Pagamento em Java

### 1. Visão Geral do Projeto
O objetivo do projeto é desenvolver um software utilitário em Java para calcular a folha de pagamento dos colaboradores de uma empresa hipotética. 
O sistema é uma aplicação de console (terminal) interativa que permite cadastrar funcionários de diferentes categorias,
calcular seus salários finais de acordo com regras específicas de negócio e listar os resultados armazenados em memória.

O projeto tem foco educacional, visando aplicar na prática os conceitos fundamentais da **Programação Orientada a Objetos (POO)** 
e estruturas básicas da linguagem Java.


### 2. Conceitos Técnicos Aplicados
Programação Orientada a Objetos (POO):
Classes e Objetos: Criação da estrutura de dados e instanciação dos colaboradores.
Encapsulamento: Uso de atributos privados (`private`) acessados via métodos seletores e modificadores (*getters* e *setters*).
Herança: Criação de subclasses especializadas a partir de uma superclasse comum (`extends`).
Polimorfismo / Sobrescrevimento: Reimplementação do método de cálculo salarial em cada subclasse (`@Override`).

Estrutura de Dados e Lógica:
Coleções: Uso de `ArrayList<Colaborador>` para armazenar os colaboradores em memória dinamicamente.
Interatividade: Uso da classe `Scanner` para entrada de dados via teclado e menus dinâmicos com `do-while` e `switch-case`.
Validação de Dados: Uso de estruturas condicionais (`if/else`) para impedir entradas inválidas (ex.: números negativos).


### 3. Requisitos e Regras de Negócio
#### A. Tipos de Colaboradores e Regras de Cálculo
Salário Base Comum: R$ 2.000,00 para todos os colaboradores (representado por uma constante).

1. Colaborador Padrão:
Atributos: Apenas os atributos básicos (`matricula`, `nome`, `salarioBase`).
Cálculo Salarial: `Salário Final = Salário Base`.

2. Colaborador Comissionado:
Atributos Adicionais: `valorVendas` e `percentualComissao`.
Cálculo Salarial: `Comissão = valorVendas × (percentualComissao ÷ 100)` | `Salário Final = Salário Base + Comissão`.

3. Colaborador Produção:
Atributos Adicionais: `quantidadePecas` e `valorPorPeca`.
Cálculo Salarial: `Produtividade = quantidadePecas × valorPorPeca` | `Salário Final = Salário Base + Produtividade`.


#### B. Funcionalidades do Sistema
1. Menu Interativo: Permitir navegação via opções numéricas no terminal.
2. Cadastro: Permitir ao usuário escolher o tipo de colaborador e informar seus dados.
3. Validação: Impedir o cadastro com valores numéricos negativos.
4. Listagem: Percorrer o `ArrayList` exibindo os dados de todos os colaboradores cadastrados e seus respectivos salários finais.


### 4. Estrutura Mínima de ArquivosEsperada
O projeto deve ser organizado na mesma pasta/pacote (`package`) com exatamente 5 arquivos fonte Java:
1. `Colaborador.java` — Superclasse base contendo atributos comuns, métodos seletores/modificadores e o método base de cálculo salarial.
2. `ColaboradorPadrao.java` — Subclasse derivada de `Colaborador`.
3. `ColaboradorComissionado.java` — Subclasse derivada de `Colaborador` com regras de comissão.
4. `ColaboradorProducao.java` — Subclasse derivada de `Colaborador` com regras de produção.
5. `Principal.java` — Classe executável que contém o método `main`, gerencia o `ArrayList`, trata o menu e lê os inputs do usuário.