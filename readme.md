# Atividade-10 — Programação Funcional em Java

## Integrantes do Grupo

- Igor Santos Chediack Pimenta Bueno
- Igor Nascimento Balduino

## Respostas

### 1. Na versão imperativa, onde aparecem as mudanças de estado?

Dentro dos laços `for`. A cada passagem do laço alteramos o valor de alguma variável: somamos no acumulador (`total += v.getTotal()`), adicionamos em uma lista auxiliar (`resultado.add(v)`), atualizamos uma chave do `Map` em `totalPorVendedorImperativo`, trocamos a referência guardada em `maior` no `maiorVendaImperativo` ou reordenamos a cópia da lista em `ordenarPorTotalImperativo`. Esse estado mutável é justamente o que caracteriza o estilo imperativo.

### 2. Quais variáveis acumuladoras foram usadas?

- `double total` em `calcularFaturamentoImperativo` — soma o faturamento da semana;
- `List<Venda> resultado` em `filtrarRoupasImperativo` e em `vendasAcimaDe200Imperativo` — guarda as vendas que passam no filtro;
- `List<String> nomes` em `nomesProdutosImperativo` — coleta os nomes dos produtos;
- `Map<String, Double> totais` em `totalPorVendedorImperativo` — acumula o total vendido por cada vendedor;
- `Venda maior` em `maiorVendaImperativo` — guarda a maior venda encontrada até o momento.

### 3. Na versão funcional, quais operações substituíram os laços?

Cada `for` virou uma operação de Stream: o que filtrava virou `filter`, o que transformava cada elemento virou `map` (ou `mapToDouble`), o que somava virou `sum`, o `for + Map.put` do agrupamento virou `collect(groupingBy(...))`, o que procurava o maior virou `max`, o `Collections.sort` virou `sorted` e o `add` em uma `ArrayList` auxiliar virou `toList()`.

### 4. Qual foi o papel do `filter`?

Manter no fluxo apenas os elementos que passam na condição. Usamos para pegar as vendas de "Roupas" e, depois, as vendas com total acima de R$ 200,00.

### 5. Qual foi o papel do `map`?

Transformar cada elemento em outra coisa. Usamos para converter cada `Venda` no nome do produto e, com `mapToDouble`, para converter cada `Venda` no seu total — assim dava pra somar tudo em seguida.

### 6. Qual foi o papel do `reduce` ou `sum`?

Juntar todos os valores do fluxo em um único número. No faturamento, `mapToDouble(Venda::getTotal).sum()` pega o total de cada venda e soma tudo de uma vez, sem precisar de variável acumuladora declarada à parte.

### 7. Qual foi o papel do `collect`?

Pegar o que sobrou no fluxo e organizar em uma estrutura final. No total por vendedor combinamos `groupingBy` com `summingDouble` para já sair um `Map<String, Double>` com o nome do vendedor e o total acumulado por ele.

### 8. Qual versão ficou mais curta?

A funcional, de longe. Na imperativa cada método precisa declarar variável auxiliar, percorrer a lista na mão e ainda tratar casos como lista vazia ou chave nova no `Map`. Na funcional dá pra resolver cada operação em duas ou três linhas, só encadeando o `stream` com a operação que faz o trabalho.

### 9. Qual versão ficou mais fácil de entender? Justifique.

Depende de quem está lendo. Pra quem já conhece Streams, a funcional é mais clara — os próprios nomes (`filter`, `map`, `sorted`, `groupingBy`) já dizem o que está acontecendo. Pra quem ainda não pegou a API, a imperativa parece mais simples porque mostra o passo a passo. No nosso grupo, achamos a funcional mais legível e com menos chance de erro: não tem índice fora do lugar, nem acumulador iniciado no valor errado, nem chave esquecida no `Map`.

### 10. Em qual versão o programador descreve mais "como fazer"?

Na imperativa. Ela conta o passo a passo: "crie a lista vazia, percorra a coleção, teste a condição, se passar adiciona na lista, no final retorna a lista".

### 11. Em qual versão o programador descreve mais "o que deseja obter"?

Na funcional. Ela só descreve o resultado: "do fluxo de vendas, filtre as de Roupas e devolva como lista" — sem dizer como iterar nem onde guardar resultado intermediário. É exatamente a diferença entre o estilo imperativo (foco no *como*) e o funcional/declarativo (foco no *o quê*).
