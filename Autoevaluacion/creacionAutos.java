package Unidad3.Autoevaluacion;

import javax.swing.JOptionPane;

public class creacionAutos {
    public static void main(String[] args) {
        int men = 0;
        Auto auto0 = new Auto(0, 0, null);
        String[] menuCreacion = {"Crear Auto", "Crear Camion", "Crear Colectivo","Salir"};
        do {
            men = JOptionPane.showOptionDialog(null, auto0, "Bienvenido al menu de creacion", 0, 0, null, menuCreacion, menuCreacion[0]);
            switch (men) {
                case 0: auto0.creacionAuto();
                    System.out.println(auto0.toString());
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3: 
                default:
                    break;
            } 
        } while (men == 3);
    }
    // menu

}
