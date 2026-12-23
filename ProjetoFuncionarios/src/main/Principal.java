package main;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Principal {
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DecimalFormat VALOR = new DecimalFormat("#,##0.00", DecimalFormatSymbols.getInstance(new Locale("pt", "BR")));
    private static final BigDecimal AUMENTO = new BigDecimal("1.10");
    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");
    private static final Set<Integer> MESES_DE_ANIVERSARIO = Set.of(10, 12);

    public static void main(String[] args) {
        // 3.1 Inserir todos os funcionários
        List<Funcionario> funcionarios = criarFuncionarios();

        // 3.2 Remover o funcionário "João"
        funcionarios.removeIf(f -> f.getNome().equals("João"));

        // 3.3 Imprimir todos, com data e valores no formato brasileiro
        imprimir("Todos os funcionários", funcionarios);

        // 3.4 Aumento de 10%
        funcionarios.forEach(f -> f.setSalario(f.getSalario().multiply(AUMENTO).setScale(2, RoundingMode.HALF_UP)));
        imprimir("Após aumento de 10%", funcionarios);

        // 3.5 e 3.6 Agrupar por função e imprimir
        Map<String, List<Funcionario>> porFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao, TreeMap::new, Collectors.toList()));
        titulo("Funcionários por função");
        porFuncao.forEach((funcao, lista) -> {
            System.out.println(funcao + ":");
            lista.forEach(f -> System.out.println("  " + descrever(f)));
        });

        // 3.8 Aniversariantes de outubro e dezembro
        imprimir("Aniversariantes de outubro e dezembro", funcionarios.stream()
                .filter(f -> MESES_DE_ANIVERSARIO.contains(f.getDataNascimento().getMonthValue()))
                .toList());

        // 3.9 Funcionário com maior idade
        titulo("Funcionário mais velho");
        funcionarios.stream()
                .min(Comparator.comparing(Pessoa::getDataNascimento))
                .ifPresent(f -> System.out.printf("%s, %d anos%n", f.getNome(), idade(f, LocalDate.now())));

        // 3.10 Ordem alfabética
        imprimir("Funcionários em ordem alfabética", funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .toList());

        // 3.11 Total dos salários
        titulo("Total dos salários");
        System.out.println("R$ " + VALOR.format(funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add)));

        // 3.12 Quantos salários mínimos cada um ganha
        titulo("Salários mínimos por funcionário");
        funcionarios.forEach(f -> System.out.printf("%s: %s%n", f.getNome(),
                VALOR.format(f.getSalario().divide(SALARIO_MINIMO, 2, RoundingMode.HALF_UP))));
    }

    private static List<Funcionario> criarFuncionarios() {
        return new ArrayList<>(List.of(
                new Funcionario("Maria", LocalDate.of(2000, 10, 10), new BigDecimal("2009.44"), "Operador"),
                new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"),
                new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"),
                new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"),
                new Funcionario("Alice", LocalDate.of(1995, 1, 3), new BigDecimal("2234.68"), "Recepcionista"),
                new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1562.72"), "Operador"),
                new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"),
                new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3011.45"), "Gerente"),
                new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"),
                new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2789.93"), "Gerente")));
    }

    /** Anos completos: quem ainda não fez aniversário no ano não ganha um ano a mais. */
    static int idade(Pessoa pessoa, LocalDate hoje) {
        return Period.between(pessoa.getDataNascimento(), hoje).getYears();
    }

    private static String descrever(Funcionario f) {
        return String.format("%s | %s | R$ %s | %s", f.getNome(), f.getDataNascimento().format(DATA), VALOR.format(f.getSalario()), f.getFuncao());
    }

    private static void titulo(String texto) {
        System.out.println("\n=== " + texto + " ===");
    }

    private static void imprimir(String texto, List<Funcionario> funcionarios) {
        titulo(texto);
        funcionarios.forEach(f -> System.out.println(descrever(f)));
    }
}
