public class Factoriales {
    public static void main(String[] args) {
        int numeros = Integer.parseInt(IO.readln());

        for (int i = 0; i < numeros; i++) {
            int primero = Integer.parseInt(IO.readln());
            int factorial = 1;

            for (int j = primero; j > 0; j--) {
                factorial *= j;
            }
            System.out.println(factorial % 10);
        }

    }
}