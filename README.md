# Sistema de Pedido de Venda

Este projeto foi desenvolvido como exemplo prático para demonstrar o uso de **interfaces** na linguagem Java.

Demonstrar como uma interface permite o desacoplamento entre componentes, possibilitando o uso de diferentes implementações sem alterar o código principal
O sistema é composto por:
- `Pagamento` → define o contrato para realização de pagamentos para os pedidos de vendas 
- `PagamentoPix` → pagamento via PIX
- `PagamentoCartao` → pagamento via cartão
- `Pedido` → utiliza a interface `Pagamento` sem depender da implementação
 `Programa` → executa o sistema
O pedido recebe uma forma de pagamento e executa o método de pagamento sem precisar saber qual implementação está sendo utilizada.
Exemplo:
```java
Pagamento pagamento = new PagamentoPix();
Pedido pedido = new Pedido(pagamento);
pedido.finalizar(100.0);
