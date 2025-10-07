package Unidad3.Autoevaluacion;
/*La clase Auto tendrá los siguientes atributos:
1 cantidadPasajero
2 cantidadPuertas.
3 tipoCombustible */

import javax.swing.JOptionPane;

public class Auto {
    int cantidadPasajeros = 0, cantidadPuertas = 0;
    tipoCombustible tipoCom;

    Auto(int cantPasajero, int cantPuerta, tipoCombustible tipoCom){
        this.cantidadPasajeros = cantPasajero;
        this.cantidadPuertas = cantPuerta;
        this.tipoCom = tipoCombustible.Gasolina;
    }
    public void creacionAuto() {
        String[] menuCreacion = {"Seleccionar N de pasajeros", "Seleccionar N de puertas", "Seleccionar tipo de combustible","Salir"};
        tipoCombustible [] tipoComb = tipoCombustible.values();
        int menu = 0;
        while (menu == 3 ) {
            menu = JOptionPane.showOptionDialog(null, menuCreacion, null, menu, menu, null, menuCreacion, menuCreacion[0]);
            switch (menu) {
                case 0: this.cantidadPasajeros = Integer.parseInt(JOptionPane.showInputDialog(null,"Ingresa el N de pasajeros","Numero de Pasajeros",1));
                    break;
                case 1: this.cantidadPuertas = Integer.parseInt(JOptionPane.showInputDialog(null,"Ingresa el N de pasajeros","Numero de Pasajeros",1));
                    break;
                case 2: int opcion = JOptionPane.showOptionDialog(null,"Selecciona el tipo de Combustible:", "Tipo de Combustible", menu, menu, null, tipoComb, tipoComb);
                    //tipoCombustible combSelecc = tipoComb[opcion];
                    this.tipoCom = tipoComb[opcion];
                break;
                default:
                    break;
            }
            
        }
        
    }

    @Override
    public String toString() {
        return "Auto [cantidadPasajeros=" + cantidadPasajeros + ", cantidadPuertas=" + cantidadPuertas + ", tipoCom="
                + tipoCom + "]";
    }
    


}
