package strategy;

public class Calculator {
    private OperationStrategy strategy;

    public void setStrategy(OperationStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(double num1, double num2) {
        if (strategy == null) {
            throw new IllegalStateException("Nenhuma estratégia definida!");
        }
        return strategy.execute(num1, num2);
    }
}
