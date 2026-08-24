import javax.swing.*;

public class Ejercicio5 {
    static double calcularPromedio(double a, double b) {
        return (a + b) / 2;
    }

    static double calcularPromedio(double[] notas) {
        return (notas[0] + notas[1] + notas[2]) / 3;
    }

    public static void main(String[] args) {

        double[] notas = {4, 3, 5};

        JOptionPane.showMessageDialog(null, calcularPromedio(notas));
    }
}