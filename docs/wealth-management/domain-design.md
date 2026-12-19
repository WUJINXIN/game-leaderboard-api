# GLSP-20 Portfolio Domain Design

## UML Class Diagram

```mermaid
classDiagram
    class Holding {
        +String securityCode
        +BigDecimal quantity
        +BigDecimal price
        +marketValue() BigDecimal
    }

    class PortfolioValuationCalculator {
        +calculateTotalValue(List~Holding~) BigDecimal
    }

    PortfolioValuationCalculator --> Holding : uses
```