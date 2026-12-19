
package com.example.wealth.domain;

import java.math.BigDecimal;

public record Holding(String securityCode, BigDecimal quantity, BigDecimal price) {

	public Holding {
		if (securityCode == null || securityCode.isBlank()) {
			throw new IllegalArgumentException("Security code must not be blank");
		}

		if (quantity == null || quantity.signum() < 0) {
			throw new IllegalArgumentException("Quantity must not be negative or null");
		}

		if (price == null || price.signum() < 0) {
			throw new IllegalArgumentException("Price must not be negative or null");
		}
	}

	public BigDecimal marketValue() {
		return quantity.multiply(price);
	}
}
