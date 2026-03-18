import javax.swing.JOptionPane;

public class validadorDeFechas {
    public static void main(String[] args) {

        int dia;
        int mes;
        int anio;
        String msn = "";
        boolean valida = true;

        dia = Integer.parseInt(JOptionPane.showInputDialog("Dime el dia"));
        mes = Integer.parseInt(JOptionPane.showInputDialog("Dime el mes"));
        anio = Integer.parseInt(JOptionPane.showInputDialog("Dime el año"));

        if (mes < 1 || mes > 12) {
            valida = false;
        } else {

            int diasMes = 31;

            boolean bisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);

            if (mes == 2) {
                if (bisiesto) {
                    diasMes = 29;
                } else {
                    diasMes = 28;
                }
            } else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
                diasMes = 30;
            }

            if (dia < 1 || dia > diasMes) {
                valida = false;
            }
        }

        if (valida) {
            msn = "Fecha valida";
        } else {
            msn = "Fecha NO valida";
        }

        JOptionPane.showMessageDialog(null, msn);
    }
}