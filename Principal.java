import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Locale;

public class Principal {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));
        

        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase("João"));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // Passar na lista para formatar a data de nascimento
        
        NumberFormat numberFormat = NumberFormat.getInstance(new Locale("pt", "BR")); // Passar na lista para formatar o salário

        
        for (Funcionario funcionario : funcionarios) {
            String dataNascimentoFormatada = funcionario.getDataNascimento().format(formatter);
            String salarioFormatado = numberFormat.format(funcionario.getSalario());

            System.out.println(funcionario.getNome() + " - Data de nascimento: " + dataNascimentoFormatada + " - Salario: " + salarioFormatado);
        }
       

        for (Funcionario funcionario : funcionarios) {
            BigDecimal novoSalario = funcionario.getSalario().multiply(new BigDecimal("1.10"));
            novoSalario = novoSalario.setScale(2, RoundingMode.HALF_UP);

            funcionario.setSalario(novoSalario);
        }

        Map<String, List<Funcionario>> funcionariosPorFuncao = new HashMap<>();

        for (Funcionario funcionario : funcionarios) {
            funcionariosPorFuncao.computeIfAbsent(funcionario.getFuncao(), f -> new ArrayList<>()).add(funcionario);
        }

        System.out.println("\n=== Funcionários agrupados por função ===");
        for (Map.Entry<String, List<Funcionario>> entry : funcionariosPorFuncao.entrySet()) {
            System.out.println("Função: " + entry.getKey());
            for (Funcionario funcionario : entry.getValue()) {
                String dataNascimentoFormatada = funcionario.getDataNascimento().format(formatter);
                String salarioFormatado = numberFormat.format(funcionario.getSalario());

                System.out.println("Nome: " + funcionario.getNome() + " - Data de nascimento: " + dataNascimentoFormatada + " - Salário: " + salarioFormatado);
            }
            
        }

        System.out.println("\n=== Funcionários que fazem aniversário em Outubro e Dezembro ===");
        for(Funcionario funcionario : funcionarios) {
            int mes = funcionario.getDataNascimento().getMonthValue();
            if(mes == 10 || mes == 12) {
                String dataNascimentoFormatada = funcionario.getDataNascimento().format(formatter);
                String salarioFormatado = numberFormat.format(funcionario.getSalario());

                System.out.println("Nome: " + funcionario.getNome() +
                " - Data de nascimento: " + dataNascimentoFormatada +
                " - Salário: " + salarioFormatado +
                " - Função: " + funcionario.getFuncao());
            }
            
        }
        
        System.out.println("\n=== Funcionário mais velho ===");
        Funcionario maisVelho = funcionarios.stream()
        .min((funcionario1, funcionario2) -> funcionario1.getDataNascimento().compareTo(funcionario2.getDataNascimento()))
        .get();

        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
        System.out.println("Nome: " + maisVelho.getNome() + " - Idade: " + idade);
        
        System.out.println("\n=== Funcionários por ordem alfabética ===");

        funcionarios.stream()
        .sorted((funcionario1, funcionario2) -> funcionario1.getNome().compareToIgnoreCase(funcionario2.getNome()))
        .forEach(funcionario -> System.out.println(funcionario.getNome()));


        BigDecimal totalSalarios = funcionarios.stream()
        .map(Funcionario::getSalario)
        .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("\n=== Total dos Salarios dos Funcionários ===");
        System.out.println("R$: " + numberFormat.format(totalSalarios));
        
        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        System.out.println("\n=== Salários em múltiplos do mínimo (R$ 1212,00) ===");
        for(Funcionario funcionario : funcionarios) {
            BigDecimal qtd = funcionario.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(funcionario.getNome() + " - Recebe R$: " + numberFormat.format(funcionario.getSalario()) + " - Quantidade: " + qtd);
        }
    }
}