import javax.swing.*;

public class Ejercicio3 {
    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static void main(String[] args) {
        double base = Double.parseDouble(
                JOptionPane.showInputDialog("Base:"));
        double altura = Double.parseDouble(
                JOptionPane.showInputDialog("Altura:"));

        double area = calcularAreaRectangulo(base, altura);

        JOptionPane.showMessageDialog(null, "Área: " + area);
    }
}
