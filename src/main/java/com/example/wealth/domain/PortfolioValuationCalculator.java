
package com.example.wealth.domain;

import java.math.BigDecimal;
import java.util.List;

public class PortfolioValuationCalculator {

	public BigDecimal calculateTotalValue(List<Holding> holdings) {

		if (holdings == null) {
			throw new IllegalArgumentException("Holdings must not be null");
		}

		BigDecimal total = BigDecimal.ZERO;

		for (Holding holding : holdings) {
			if (holding == null) {
				throw new IllegalArgumentException("Holding must not be null");
			}

			total = total.add(holding.marketValue());
		}

		return total;
	}
}
