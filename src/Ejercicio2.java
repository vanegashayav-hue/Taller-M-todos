import javax.swing.*;

public class Ejercicio2 {
    public static void saludarEstudiante(String nombre, int edad) {
        JOptionPane.showMessageDialog(null, "Hola " + nombre + ", tienes " + edad + " años");
    }

    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog("Nombre:");
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Edad:"));

        saludarEstudiante(nombre, edad);
    }
}
