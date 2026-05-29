import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Análise de vendas semanal em duas abordagens:
 * Parte 1 — programação imperativa (laços, acumuladores e estruturas auxiliares);
 * Parte 2 — programação funcional com a API de Streams do Java.
 */
public class Main {

    public static void main(String[] args) {
        List<Venda> vendas = List.of(
            new Venda("Camiseta Infantil", "Roupas", 10, 29.90, "Ana"),
            new Venda("Short Infantil", "Roupas", 5, 34.90, "Bruno"),
            new Venda("Tênis Infantil", "Calçados", 3, 119.90, "Ana"),
            new Venda("Sandália Infantil", "Calçados", 4, 79.90, "Carlos"),
            new Venda("Boneca", "Brinquedos", 7, 49.90, "Bruno"),
            new Venda("Carrinho", "Brinquedos", 6, 39.90, "Ana"),
            new Venda("Mochila Escolar", "Acessórios", 2, 89.90, "Carlos"),
            new Venda("Boné Infantil", "Acessórios", 8, 24.90, "Ana"),
            new Venda("Vestido Infantil", "Roupas", 4, 69.90, "Bruno"),
            new Venda("Chinelo Infantil", "Calçados", 9, 29.90, "Carlos")
        );

        exibirResultados("PARTE 1 — SOLUÇÃO IMPERATIVA",
            filtrarRoupasImperativo(vendas),
            calcularFaturamentoImperativo(vendas),
            vendasAcimaDe200Imperativo(vendas),
            nomesProdutosImperativo(vendas),
            totalPorVendedorImperativo(vendas),
            maiorVendaImperativo(vendas),
            ordenarPorTotalImperativo(vendas));

        exibirResultados("PARTE 2 — SOLUÇÃO FUNCIONAL",
            filtrarRoupasFuncional(vendas),
            calcularFaturamentoFuncional(vendas),
            vendasAcimaDe200Funcional(vendas),
            nomesProdutosFuncional(vendas),
            totalPorVendedorFuncional(vendas),
            maiorVendaFuncional(vendas),
            ordenarPorTotalFuncional(vendas));
    }

    /** Imprime no console o resultado das sete operações solicitadas. */
    private static void exibirResultados(String titulo,
                                         List<Venda> roupas,
                                         double faturamento,
                                         List<Venda> acimaDe200,
                                         List<String> nomes,
                                         Map<String, Double> totaisPorVendedor,
                                         Venda maiorVenda,
                                         List<Venda> ordenadas) {
        System.out.println("\n========== " + titulo + " ==========\n");

        System.out.println("1) Vendas da categoria \"Roupas\":");
        roupas.forEach(v -> System.out.println("   - " + v));

        System.out.printf("%n2) Faturamento total da semana: R$ %.2f%n", faturamento);

        System.out.println("\n3) Vendas com total acima de R$ 200,00:");
        acimaDe200.forEach(v -> System.out.println("   - " + v));

        System.out.println("\n4) Nomes dos produtos vendidos:");
        nomes.forEach(n -> System.out.println("   - " + n));

        System.out.println("\n5) Total vendido por vendedor:");
        totaisPorVendedor.forEach((vendedor, total) ->
            System.out.printf("   %s -> R$ %.2f%n", vendedor, total));

        System.out.println("\n6) Venda de maior valor total:");
        System.out.println("   " + maiorVenda);

        System.out.println("\n7) Vendas ordenadas (maior -> menor valor total):");
        ordenadas.forEach(v -> System.out.println("   - " + v));
    }

    // =============================================================
    //  Parte 1 — Implementação imperativa
    // =============================================================

    /** Retorna apenas as vendas da categoria "Roupas". */
    public static List<Venda> filtrarRoupasImperativo(List<Venda> vendas) {
        List<Venda> resultado = new ArrayList<>();
        for (Venda v : vendas) {
            if (v.getCategoria().equals("Roupas")) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    /** Soma o total de cada venda em uma variável acumuladora. */
    public static double calcularFaturamentoImperativo(List<Venda> vendas) {
        double total = 0.0;
        for (Venda v : vendas) {
            total += v.getTotal();
        }
        return total;
    }

    /** Seleciona as vendas cujo total é maior que R$ 200,00. */
    public static List<Venda> vendasAcimaDe200Imperativo(List<Venda> vendas) {
        List<Venda> resultado = new ArrayList<>();
        for (Venda v : vendas) {
            if (v.getTotal() > 200.0) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    /** Coleta o nome do produto de cada venda em uma nova lista. */
    public static List<String> nomesProdutosImperativo(List<Venda> vendas) {
        List<String> nomes = new ArrayList<>();
        for (Venda v : vendas) {
            nomes.add(v.getProduto());
        }
        return nomes;
    }

    /** Acumula em um mapa o total vendido por cada vendedor. */
    public static Map<String, Double> totalPorVendedorImperativo(List<Venda> vendas) {
        Map<String, Double> totais = new HashMap<>();
        for (Venda v : vendas) {
            double acumulado = 0.0;
            if (totais.containsKey(v.getVendedor())) {
                acumulado = totais.get(v.getVendedor());
            }
            totais.put(v.getVendedor(), acumulado + v.getTotal());
        }
        return totais;
    }

    /** Encontra a venda de maior valor total percorrendo a lista uma única vez. */
    public static Venda maiorVendaImperativo(List<Venda> vendas) {
        Venda maior = null;
        for (Venda v : vendas) {
            if (maior == null || v.getTotal() > maior.getTotal()) {
                maior = v;
            }
        }
        return maior;
    }

    /** Ordena uma cópia da lista do maior para o menor total usando Comparator. */
    public static List<Venda> ordenarPorTotalImperativo(List<Venda> vendas) {
        List<Venda> copia = new ArrayList<>(vendas);
        Collections.sort(copia, new Comparator<Venda>() {
            @Override
            public int compare(Venda a, Venda b) {
                return Double.compare(b.getTotal(), a.getTotal());
            }
        });
        return copia;
    }

    // =============================================================
    //  Parte 2 — Implementação funcional (Streams)
    // =============================================================

    /** Mantém no fluxo apenas as vendas da categoria "Roupas". */
    public static List<Venda> filtrarRoupasFuncional(List<Venda> vendas) {
        return vendas.stream()
                     .filter(v -> v.getCategoria().equals("Roupas"))
                     .toList();
    }

    /** Soma o total de cada venda com mapToDouble + sum. */
    public static double calcularFaturamentoFuncional(List<Venda> vendas) {
        return vendas.stream()
                     .mapToDouble(Venda::getTotal)
                     .sum();
    }

    /** Mantém no fluxo apenas as vendas cujo total ultrapassa R$ 200,00. */
    public static List<Venda> vendasAcimaDe200Funcional(List<Venda> vendas) {
        return vendas.stream()
                     .filter(v -> v.getTotal() > 200.0)
                     .toList();
    }

    /** Projeta cada venda no nome do produto correspondente. */
    public static List<String> nomesProdutosFuncional(List<Venda> vendas) {
        return vendas.stream()
                     .map(Venda::getProduto)
                     .toList();
    }

    /** Agrupa por vendedor e soma o total vendido por cada um. */
    public static Map<String, Double> totalPorVendedorFuncional(List<Venda> vendas) {
        return vendas.stream()
                     .collect(Collectors.groupingBy(
                         Venda::getVendedor,
                         Collectors.summingDouble(Venda::getTotal)));
    }

    /** Encontra a venda de maior valor total com max + Comparator. */
    public static Venda maiorVendaFuncional(List<Venda> vendas) {
        return vendas.stream()
                     .max(Comparator.comparing(Venda::getTotal))
                     .orElse(null);
    }

    /** Ordena as vendas do maior para o menor total. */
    public static List<Venda> ordenarPorTotalFuncional(List<Venda> vendas) {
        return vendas.stream()
                     .sorted(Comparator.comparing(Venda::getTotal).reversed())
                     .toList();
    }
}
