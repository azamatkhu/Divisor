public class Divisor {
    public void dividir(int a, int b){
        if (b == 0){
            throw new ArithmeticException("No se puede dividir por zero");
        }

        System.out.println("El resultado es: " + (double) a / b);
    }
}
