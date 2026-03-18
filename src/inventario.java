import javax.swing.JOptionPane;

public class inventario {
    public static void main(String[] args) {

        double peso;
        double distancia;
        String fragil;
        String msn = "";


        peso = Double.parseDouble(JOptionPane.showInputDialog("Dime el peso"));
        distancia = Double.parseDouble(JOptionPane.showInputDialog("Dime la distancia"));
        fragil = JOptionPane.showInputDialog("Es fragil? (si/no)");

        if (peso > 50 && distancia > 100) {
            msn = "Metodo: Transporte pesado";
        } else if (peso < 50 && fragil.equalsIgnoreCase("si")) {
            msn = "Metodo: Envio Premium";
        } else if (peso < 10 && distancia < 20) {
            msn = "Metodo: Dron";
        } else {
            msn = "Metodo: Envio estandar";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}