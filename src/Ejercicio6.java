import javax.swing.*;

public class Ejercicio6 {
    static class Estudiante {
        double nota;

        void mostrarBoletin() {
            JOptionPane.showMessageDialog(null, nota);
        }

        static double compararNotas(double a, double b) {
            return a > b ? a : b;
        }
    }

    public static void main(String[] args) {

        Estudiante e = new Estudiante();
        e.nota = 4.5;

        e.mostrarBoletin();

        JOptionPane.showMessageDialog(null, Estudiante.compararNotas(3, 4));
    }
}

