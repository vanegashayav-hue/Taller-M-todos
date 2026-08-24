import javax.swing.*;

public class Ejercicio7 {
    static double calcularPromedioClase(double[] notas) {
        return (notas[0] + notas[1] + notas[2]) / 3;
    }

    public static void main(String[] args) {

        double[] notas = {4, 3, 5};

        JOptionPane.showMessageDialog(null, calcularPromedioClase(notas));
    }
}
