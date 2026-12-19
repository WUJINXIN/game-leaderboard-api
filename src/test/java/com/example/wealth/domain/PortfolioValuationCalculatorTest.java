package com.example.wealth.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

class PortfolioValuationCalculatorTest {

	private final PortfolioValuationCalculator calculator = new PortfolioValuationCalculator();

	@Test
	void shouldCalculateSingleHoldingValue() {
		Holding holding = new Holding("STOCK-A", new BigDecimal("100"), new BigDecimal("20"));

		BigDecimal result = calculator.calculateTotalValue(List.of(holding));

		assertEquals(0, new BigDecimal("2000").compareTo(result));
	}

	@Test
	void shouldSumMultipleHoldingValuesWithoutRounding() {
		List<Holding> holdings = List.of(
				new Holding("STOCK-A", new BigDecimal("1.25"), new BigDecimal("10.10")),
				new Holding("STOCK-B", new BigDecimal("2.5"), new BigDecimal("3.33")),
				new Holding("STOCK-C", BigDecimal.ZERO, new BigDecimal("100")));

		BigDecimal result = calculator.calculateTotalValue(holdings);

		assertEquals(0, new BigDecimal("20.9500").compareTo(result));
	}

	@Test
	void shouldReturnZeroForEmptyHoldings() {
		assertEquals(BigDecimal.ZERO, calculator.calculateTotalValue(List.of()));
	}

	@Test
	void shouldRejectNullHoldings() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> calculator.calculateTotalValue(null));

		assertEquals("Holdings must not be null", exception.getMessage());
	}

	@Test
	void shouldRejectNullHolding() {
		Holding holding = new Holding("STOCK-A", BigDecimal.ONE, BigDecimal.TEN);
		List<Holding> holdings = Arrays.asList(holding, null);

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> calculator.calculateTotalValue(holdings));

		assertEquals("Holding must not be null", exception.getMessage());
	}
}