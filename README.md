# Simulação de Manutenção: Cálculo de Frete

Este projeto contém a simulação prática mencionada no relatório de **Estudo Dirigido 02 — Processo de Manutenção, considerando RUP vs XP**.

## Cenário
A simulação implementa uma nova regra de cálculo de frete baseada no peso cubado do produto. O código utiliza o padrão de projeto **Strategy** para permitir a troca de regras de cálculo sem afetar a estrutura principal do sistema. 

- **Antes da Manutenção:** O sistema calculava o frete baseado apenas no peso real (`FreteNormal.java`).
- **Após a Manutenção:** O cliente (no XP) ou o analista (no RUP) solicitou a inserção da cobrança por peso cubado (`FretePesoCubado.java`). O sistema agora verifica se o peso cubado é maior que o peso real, e usa o maior valor para calcular o frete final.

## Arquivos
- `CalculoFrete.java`: Interface base do Strategy.
- `FreteNormal.java`: Implementação do cálculo normal.
- `FretePesoCubado.java`: Implementação da nova regra de negócio de manutenção evolutiva.
- `Pedido.java`: O contexto que utiliza o Strategy.
- `Main.java`: Ponto de entrada que simula as chamadas de antes e depois da manutenção.
- `diagrama.puml` e `diagrama.png`: Diagramas de classes que representam os artefatos visuais que o RUP exige (atualização do modelo UML) ou que servem de documentação para o projeto.

## Diagrama de Classes

![Diagrama de Classes](diagrama.png)
