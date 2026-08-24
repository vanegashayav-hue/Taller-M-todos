import javax.swing.*;

public class Ejercicio9 {
    static String clasificarNota(double nota) {

        if (nota < 3)
            return "Reprobado";
        if (nota < 4)
            return "Aprobado";

        return "Excelente";
    }

    public static void main(String[] args) {

        double nota = 4.5;

        JOptionPane.showMessageDialog(null, clasificarNota(nota));
    }
}
