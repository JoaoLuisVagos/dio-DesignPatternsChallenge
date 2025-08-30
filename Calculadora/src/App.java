import strategy.*;

public class App {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        calculator.setStrategy(new Addition());
        System.out.println("10 + 5 = " + calculator.calculate(10, 5));

        calculator.setStrategy(new Subtraction());
        System.out.println("10 - 5 = " + calculator.calculate(10, 5));

        calculator.setStrategy(new Multiplication());
        System.out.println("10 * 5 = " + calculator.calculate(10, 5));

        calculator.setStrategy(new Division());
        System.out.println("10 / 5 = " + calculator.calculate(10, 5));
    }
}
