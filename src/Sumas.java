public class Sumas {

    public static void main(String[] args) {

        int numeros = Integer.parseInt(IO.readln());
        for (int i = 0; i < numeros; i++) {
            int primero = Integer.parseInt(IO.readln());
            long modulo = 10;
            int sumatoria = primero;

            for (int j = primero; j > 0; j--) {
                while (modulo <= j) {
                    sumatoria += (primero % modulo);
                    modulo *= 10;
                }

            }
            System.out.println(sumatoria);
        }
    }

}
