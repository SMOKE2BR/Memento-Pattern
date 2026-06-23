# Memento Pattern - Java

Este projeto demonstra o uso do **padrão de projeto Memento** em Java, aplicado ao gerenciamento de estados de um produto.

## 📌 Estrutura


  ***DIAGRAMA DE CLASSES***

  <img width="3664" height="1750" alt="592255910-5d96fc0c-d8a1-4a7d-b41f-2361e0da450c" src="https://github.com/user-attachments/assets/f4a78833-40d9-47e1-b054-ea33cb8e7dbe" />


- **Interface**
  - `ProdutoEstado` → define o contrato para os diferentes estados de um produto.

- **Estados concretos (Singletons)**
  - `ProdutoEstadoNormal` → estado padrão do produto.
  - `ProdutoEstadoPromocional` → estado de promoção.
  - `ProdutoEstadoAumentado` → estado com preço aumentado.
  - `ProdutoEstadoLiquidacao` → estado de liquidação.

- **Originator**
  - `Produto` → mantém o estado atual e uma lista de estados anteriores (mementos).  
    Permite salvar e restaurar estados.

- **Classe de execução**
  - `Main` → instancia um produto, altera seus estados e demonstra a restauração.

## 🚀 Como executar

1. Abra o projeto no **IntelliJ IDEA**.
2. Certifique-se de que os arquivos estão em `src/memento`.
3. Execute a classe `Main`.

## 💻 Saída esperada

Estado atual: Normal
Estado atual: Promocional
Estado atual: Preço Aumentado
Estado atual: Liquidação
Estado restaurado: Normal


## 🎯 Objetivo

O padrão **Memento** permite capturar e restaurar o estado interno de um objeto sem violar o encapsulamento.  
Neste exemplo, o `Produto` armazena seus estados em uma lista e pode restaurar qualquer estado anterior, simulando um histórico de mudanças.
