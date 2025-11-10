package sonet;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HighestSpendDay {

    public record Transaction(String id, LocalDate date, double amount ){}
    public static void main(String[] arg){
        List<Transaction> transactions = List.of(
                new Transaction("T1", LocalDate.of(2024, 2, 13), 150.0),
                new Transaction("T2", LocalDate.of(2024, 1, 1), 200.0),
                new Transaction("T3", LocalDate.of(2024, 7, 20), 300.0),
                new Transaction("T4", LocalDate.of(2024, 11, 2), 100.0),
                new Transaction("T5", LocalDate.of(2024, 5, 3), 250.0)
        );

        Map.Entry<LocalDate, Double> localDateDoubleEntry = transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::date,
                        Collectors.summingDouble(Transaction::amount)
                )).entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();

        System.out.println("Highest spend day: " + localDateDoubleEntry.getKey() +
                " with total amount: " + localDateDoubleEntry.getValue());
    }
}
