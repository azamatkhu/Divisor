//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Divisor divisor = new Divisor();

        try {
            divisor.dividir(10, 5);
            divisor.dividir(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
}