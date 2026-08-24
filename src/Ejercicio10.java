import javax.swing.*;
import java.util.ArrayList;

public class Ejercicio10 {
    static class Producto {
        String nombre;
        double precio;

        Producto(String n, double p) {
            nombre = n;
            precio = p;
        }
    }

    static double total(ArrayList<Producto> lista) {
        return lista.get(0).precio;
    }

    public static void main(String arg[]) {

        ArrayList<Producto> lista = new ArrayList<>();

        lista.add(new Producto("Pan", 2000));

        JOptionPane.showMessageDialog(null,  "Producto: " + lista.get(0).nombre +
                        "\nTotal: $" + total(lista));
    }
}
