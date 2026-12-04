# A5.1 — Refatoração I

**Tópicos Avançados de POO · 2026/27**

Nesta atividade, uma aplicação de **checkout de uma loja** serve para praticar refatorações pequenas que preservam o comportamento. O código inicial funciona, mas mistura etapas do cálculo, repete parte da formatação dos recibos e usa alguns valores sem nomes claros.

As três atividades usam a **mesma aplicação** e estão organizadas em packages independentes. 

## Objetivos

1. Reconhecer os *code smells* **Long Method** e **Duplicated Code**, explicando por que dificultam a manutenção.
2. Aplicar **Extract Method**, **Replace Magic Number with Symbolic Constant** e **Inline Method** com um objetivo concreto.
3. Verificar com testes que os totais, os recibos e a API pública continuam iguais.

> **Refatorar** é mudar a estrutura do código mantendo o seu comportamento observável. Não é necessário acrescentar funcionalidades nem modificar regras da loja.

## Organização do projeto Maven

O código do projeto está organizado assim:

```text
src/main/java/pt/unips/estsetubal/tapoo/refactoring/a51/
├── Main.java
├── model/
│   ├── CustomerType.java
│   ├── Order.java
│   └── OrderLine.java
├── exercise1/CheckoutService.java
├── exercise2/ReceiptFormatter.java
└── exercise3/ReceiptService.java

src/test/java/pt/unips/estsetubal/tapoo/refactoring/a51/
├── exercise1/CheckoutServiceTest.java
├── exercise2/ReceiptFormatterTest.java
└── exercise3/ReceiptServiceTest.java
```

`model` é partilhado. Cada exercício altera apenas o respetivo package; isto permite concluir uma atividade sem depender da solução das outras. O projeto usa Java 21 e testes JUnit 5. O `Main` mostra um exemplo de compra e os dois formatos de recibo.

## Comportamento a preservar

- `Order` contém uma identificação, linhas de compra e um `CustomerType` (`REGULAR` ou `VIP`).
- Uma encomenda tem uma identificação não vazia e pelo menos uma linha; a quantidade de cada linha é positiva e o preço não é negativo.
- Cada `OrderLine` tem `unitPriceInCents` e `quantity`. Todos os valores monetários são inteiros em **cêntimos**.
- O subtotal é a soma de `unitPriceInCents * quantity` para todas as linhas.
- Um cliente `VIP` recebe um desconto de **10% do subtotal**, calculado com divisão inteira; um cliente `REGULAR` não tem desconto.
- Os portes são **300 cêntimos** se o valor **após o desconto** for inferior a **5000 cêntimos**; caso contrário, são zero.
- `calculateTotalInCents(Order)` devolve o valor após o desconto acrescido dos portes.
- Os métodos públicos que formatam os recibos devolvem **exatamente as mesmas strings** antes e depois da refatoração.

Exemplos para conferir o cálculo:

| Subtotal | Cliente | Desconto | Portes | Total |
| ---: | --- | ---: | ---: | ---: |
| 4000 | `REGULAR` | 0 | 300 | **4300** |
| 4000 | `VIP` | 400 | 300 | **3900** |
| 5000 | `REGULAR` | 0 | 0 | **5000** |
| 5000 | `VIP` | 500 | 300 | **4800** |
| 6000 | `VIP` | 600 | 0 | **5400** |

O caso `VIP` com subtotal de 5000 é importante: **a condição dos portes é verificada depois do desconto**.

## Antes de começar

Execute o main e anote os totais e compare os textos dos dois recibos. Em seguida, identifique as classes de cada exercício e responda:

1. Em que método estão concentradas várias etapas do cálculo?
2. Que partes da formatação aparecem nos dois recibos?
3. Que testes cobrem a fronteira dos portes e a diferença entre `VIP` e `REGULAR`?

Se uma regra observada não estiver coberta, acrescente **um teste de caracterização antes de alterar o código**. Depois de cada pequena refatoração, execute novamente os testes.

## Exercício 1 — Método longo e valores literais

**Package:** `exercise1` · **Classe:** `CheckoutService` · **Método público:** `int calculateTotalInCents(Order order)`.

O método faz o somatório das linhas, aplica o desconto, determina os portes e calcula o total final. Estas etapas aparecem misturadas com os valores literais `10`, `100`, `5000` e `300`.

1. Indique que partes justificam o diagnóstico **Long Method**. Identifique blocos com um objetivo claro.
2. Aplique **Extract Method** em passos pequenos. Dê aos novos métodos nomes que expressem a respetiva regra. Passe como parâmetros apenas os dados de que precisem e devolva os valores que o cálculo seguinte utiliza.
3. Aplique **Replace Magic Number with Symbolic Constant** aos valores que exprimem regras do checkout. Inclua a unidade no nome quando relevante. Decida se o `100` da expressão percentual beneficia de uma constante e justifique.
4. Execute os testes após cada alteração. Confirme que não mudou a assinatura pública, a divisão inteira nem a comparação com o limite dos portes.

**Verificação mínima:** todos os cinco cenários da tabela anterior devem conservar os totais. Confirme também o teste com um caso VIP cujo desconto dê uma fração de cêntimo, verificando que a divisão inteira mantém o resultado inicial.


## Exercício 2 — Código duplicado nos recibos

**Package:** `exercise2` · **Classe:** `ReceiptFormatter`.

```java
String formatForScreen(Order order, int totalInCents);
String formatForEmail(Order order, int totalInCents);
```

Os dois métodos apresentam a identificação da encomenda e o total em cêntimos. Têm cabeçalhos e fechos diferentes. A parte comum foi escrita duas vezes.

1. Assinale as linhas que são efetivamente iguais: este é o **Duplicated Code** a tratar.
2. Aplique **Extract Method** à construção da parte comum. Os métodos públicos devem continuar a acrescentar os seus elementos específicos.
3. Preserve a ordem das linhas, espaços, pontuação e quebras de linha. Compare a string inteira nos testes; verificar apenas que contém o total não chega.

**Pergunta de reflexão:** faria sentido juntar também os dois cabeçalhos no método extraído? Explique o que é comum e o que pertence a cada formato.

## Exercício 3 — Uma indireção desnecessária

**Package:** `exercise3` · **Classe:** `ReceiptService`.

O método público `String totalLabel(int totalInCents)` usa um método **privado**, chamado só nesse ponto, que se limita a converter o inteiro para texto.

1. Verifique se o método privado acrescenta significado ou se apenas obriga a saltar entre métodos para entender uma linha.
2. Se a sua única função for introduzir essa indireção, aplique **Inline Method**: substitua a chamada pelo corpo e remova o método privado.
3. Mantenha `totalLabel(int)` e confirme que a string devolvida não mudou.

**Atenção:** um método curto pode ter um nome útil, evitar duplicação ou fazer parte da API pública. A técnica requer uma justificação, não é uma regra para eliminar todos os métodos pequenos.

## Critérios de conclusão

- Os testes existentes e os testes de caracterização acrescentados passam após cada exercício.
- Os totais e os textos dos recibos coincidem com os valores obtidos antes da refatoração.
- O método principal de cálculo exprime claramente as suas etapas, e o código partilhado dos recibos aparece num só lugar.
- Os nomes das constantes explicam as regras; o método privado eliminado no exercício 3 não fazia parte da API pública.

## Referências

- Macedo, Patrícia (2026). *Tópicos Avançados de Programação Orientada a Objeto: Refactoring*. Sebenta, secções 1, 2.1, 2.3 e 3.1–3.5.
- [Refactoring.Guru — Refactoring](https://refactoring.guru/refactoring) e [catálogo de code smells e técnicas](https://refactoring.guru/refactoring/catalog).
- [Extract Method](https://refactoring.guru/extract-method), [Inline Method](https://refactoring.guru/inline-method) e [Replace Magic Number with Symbolic Constant](https://refactoring.guru/replace-magic-number-with-symbolic-constant).
