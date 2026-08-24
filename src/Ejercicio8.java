import javax.swing.*;

public class Ejercicio8 {
    static int[] generarTablaMultiplicar(int n) {
        int[] tabla = new int[10];

        for (int i = 0; i < 10; i++)
            tabla[i] = n * (i + 1);

        return tabla;
    }

    public static void main(String[] args) {

        int[] tabla = generarTablaMultiplicar(5);

        JOptionPane.showMessageDialog(null, tabla[0] + "\n" + tabla[1] + "\n" + tabla[2]);
    }
}
