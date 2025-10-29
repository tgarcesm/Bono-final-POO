import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Abuelas {
    public static void main(String[] args) {
        int n = Integer.parseInt(IO.readln());

        for (int caso = 0; caso < n; caso++) {
            String nombres = IO.readln();
            String[] partes = nombres.split(" ");
            ArrayList<String> anombres = new ArrayList<>(Arrays.asList(partes));

            int cantidad = Integer.parseInt(anombres.get(1));
            String nombreReal = anombres.get(0);
            String ultimo = anombres.get(cantidad + 1);

            if (nombreReal.equals(ultimo) && cantidad > 1) {
                IO.println("VERDADERO");
            } else {
                IO.println("FALSO");
            }
        }
    }
}