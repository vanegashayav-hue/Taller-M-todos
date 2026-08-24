import javax.swing.*;

public class Ejercicio4 {
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {
        int numero = Integer.parseInt(
                JOptionPane.showInputDialog("Número:"));

        JOptionPane.showMessageDialog(null, esPar(numero) ? "Es par" : "Es impar");
    }
}
