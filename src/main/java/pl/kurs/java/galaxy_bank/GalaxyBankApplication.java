package pl.kurs.java.galaxy_bank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@SpringBootApplication
public class GalaxyBankApplication {

	public static void main(String[] args) {
		SpringApplication.run(GalaxyBankApplication.class, args);

		List<Transaction> transactions = new ArrayList<>();

		transactions.add(Transaction.builder()
				.id("1")
				.amount(new BigDecimal("1999.99"))
				.sender("Andrzej Blachowkręt")
				.timestamp(LocalDateTime.of(2026, 6, 1, 12, 30))
				.build());
		transactions.add(Transaction.builder()
				.id("2")
				.amount(new BigDecimal("67.67"))
				.sender("Aneta Lewoskrętna")
				.timestamp(LocalDateTime.of(2026, 5, 30, 12, 30))
				.build());
		transactions.add(Transaction.builder()
				.id("3")
				.amount(new BigDecimal("690.00"))
				.sender("Roman Łożysko")
				.timestamp(LocalDateTime.of(2026, 1, 2, 13, 52))
				.build());


		TransactionService transService = new TransactionService();
		String report = transService.generateSenderReport(transactions);
		System.out.println(report);

		System.out.println("Sortowanie po dacie: ");
		Collections.sort(transactions);
		transactions.forEach(System.out::println);

		System.out.println("Sortowanie po wartości trasnakcji: ");
		transactions.sort(new TransactionAmountComparator());
		transactions.forEach(System.out::println);
	}

}
