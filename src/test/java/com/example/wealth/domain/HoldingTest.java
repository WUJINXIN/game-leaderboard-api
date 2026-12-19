
package com.example.wealth.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class HoldingTest {

	@Test
	void shouldCalculateMarketValue() {
		Holding holding = new Holding("STOCK-A", new BigDecimal("100"), new BigDecimal("2000"));

		BigDecimal result = holding.marketValue();

		assertEquals(0, new BigDecimal("200000").compareTo(result));
	}

	@Test
	void shouldRejectNegativeQuantity() {
		assertThrows(IllegalArgumentException.class,
				() -> new Holding("STOCK-A", new BigDecimal("-1"), new BigDecimal("2000")));
	}

	@Test
	void shouldRejectNegativePrice() {
		assertThrows(IllegalArgumentException.class,
				() -> new Holding("STOCK-A", new BigDecimal("100"), new BigDecimal("-2000")));
	}

	@Test
	void shouldRejectBlankSecurityCode() {
		assertThrows(IllegalArgumentException.class,
				() -> new Holding(" ", new BigDecimal("100"), new BigDecimal("2000")));
	}
}
