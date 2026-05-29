# Atividade-10 — Programação Funcional em Java

## Integrantes do Grupo

- Igor Santos Chediack Pimenta Bueno
- Igor Nascimento Balduino

## Sobre a Atividade

Esta atividade compara a implementação de uma mesma análise de vendas em dois estilos: imperativo, usando laços, variáveis acumuladoras e estruturas auxiliares; e funcional, usando a API de Streams do Java. As sete operações solicitadas pelo enunciado foram implementadas duas vezes, uma em cada estilo, permitindo confrontar os dois paradigmas no mesmo problema.

## Respostas

### 1. Na versão imperativa, onde aparecem as mudanças de estado?

As mudanças de estado aparecem em praticamente todos os métodos imperativos, sobretudo no interior dos laços `for`. A cada iteração alteramos o valor de alguma variável: inserimos elementos em listas auxiliares (`resultado.add(v)`), somamos em um acumulador (`total += v.getTotal()`), atualizamos entradas do `Map` em `totalPorVendedorImperativo`, trocamos a referência guardada em `maior` dentro de `maiorVendaImperativo` e reordenamos uma cópia da lista em `ordenarPorTotalImperativo`. Esse uso intensivo de estado mutável é a marca registrada do estilo imperativo.

### 2. Quais variáveis acumuladoras foram usadas?

- `double total` em `calcularFaturamentoImperativo`, para somar o faturamento da semana;
- `List<Venda> resultado` em `filtrarRoupasImperativo` e em `vendasAcimaDe200Imperativo`, para guardar as vendas que passam no filtro;
- `List<String> nomes` em `nomesProdutosImperativo`, para coletar os nomes dos produtos;
- `Map<String, Double> totais` em `totalPorVendedorImperativo`, para acumular o total vendido por cada vendedor;
- `Venda maior` em `maiorVendaImperativo`, para armazenar a maior venda encontrada até o momento.

### 3. Na versão funcional, quais operações substituíram os laços?

Cada `for` foi substituído por uma operação de Stream. O laço que filtrava virou `filter`; o que transformava cada elemento virou `map` (ou `mapToDouble`); o que somava virou `sum`; o `for` combinado com `Map.put` para agrupamento virou `collect(Collectors.groupingBy(...))`; o que buscava o maior virou `max(Comparator)`; o `Collections.sort` virou `sorted(Comparator)`; e o `add` em uma `ArrayList` auxiliar virou a operação terminal `toList()`.

### 4. Qual foi o papel do `filter`?

`filter` mantém no fluxo apenas os elementos que satisfazem uma condição. No nosso código ele apareceu em duas situações: selecionar as vendas da categoria "Roupas" e selecionar as vendas com total superior a R$ 200,00.

### 5. Qual foi o papel do `map`?

`map` transforma cada elemento do fluxo em outro valor. Utilizamos esse recurso para converter cada `Venda` no nome do produto correspondente e, por meio de `mapToDouble`, para converter cada `Venda` no seu total, preparando o fluxo para a soma do faturamento.

### 6. Qual foi o papel do `reduce` ou `sum`?

Ambos combinam os valores do fluxo em um único resultado. No cálculo do faturamento utilizamos `mapToDouble(Venda::getTotal).sum()`, que é a forma especializada do `reduce` para somar valores `double`: parte de 0.0 e acumula o total de cada venda em uma única expressão.

### 7. Qual foi o papel do `collect`?

`collect` é a operação terminal que reúne os elementos do fluxo em uma estrutura concreta. No agrupamento por vendedor, combinamos `Collectors.groupingBy` com `Collectors.summingDouble` para obter diretamente um `Map<String, Double>` contendo o total vendido por cada vendedor.

### 8. Qual versão ficou mais curta?

A funcional, com larga vantagem. Cada método imperativo precisa declarar variáveis auxiliares, iterar manualmente e tratar casos especiais como lista vazia, primeira iteração ou chave inexistente no `Map`. A versão funcional resolve cada operação em duas a quatro linhas, encadeando `stream → operação intermediária → operação terminal`.

### 9. Qual versão ficou mais fácil de entender? Justifique.

A resposta depende do leitor. Para quem já domina a API de Streams, a versão funcional é nitidamente mais clara: os próprios nomes (`filter`, `map`, `sorted`, `groupingBy`, `max`) já comunicam a intenção, sem que seja necessário interpretar o laço. Para iniciantes, a versão imperativa pode parecer mais simples, pois descreve o passo a passo. No nosso grupo, consideramos a versão funcional mais legível e menos propensa a erros — não há índice fora do lugar, acumulador iniciado no valor errado nem chave esquecida no `Map`.

### 10. Em qual versão o programador descreve mais "como fazer"?

Na imperativa. O código relata o passo a passo: "crie uma lista vazia, percorra a coleção, teste a condição, se passar adicione na lista e, no final, retorne a lista".

### 11. Em qual versão o programador descreve mais "o que deseja obter"?

Na funcional. O código apenas declara a intenção — "do fluxo de vendas, mantenha as da categoria Roupas e devolva como lista" — sem explicitar como iterar, onde armazenar resultados intermediários ou em que ordem realizar as operações. Esse é exatamente o contraste entre o estilo imperativo, focado no *como*, e o estilo declarativo/funcional, focado no *o quê*.
