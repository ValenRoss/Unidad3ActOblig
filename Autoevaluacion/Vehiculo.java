package Unidad3.Autoevaluacion;
/*Crea una clase base Vehiculo que contenga los atributos marca, modelo, color, consumoCombustible
(litros cada 100km) y velocidadMaxima.

Hereda de ella las clases Camion, Auto y Colectivo, donde cada clase tendrá su propia implementación del
método polimórfico calcularConsumoCombustible() |debe ingresarse la distancia a recorrer|, acelerar() y
frenar().
** La clase Camión tendrá los siguientes atributos:
1 Tara
2 PesoCarga.
3 numeroEjes.
 *** La clase Auto tendrá los siguientes atributos:
1 cantidadPasajero
2 cantidadPuertas.
3 tipoCombustible
 ***  La clase Colectivo tendrá agregados los siguientes atributos:
1 cantidadPasajeros
2 tipoColectivo: Puede ser de corta, media o larga distancia. Utilizar variable enum

1 Agrega constructores sobrecargados y polimorfismo.
2 Implementar constructores sobrecargados, getters, setters, y utiliza atributos y métodos estáticos
para llevar el control de la cantidad de vehículos creados.
3 Crear métodos para cada clase que permita cargar y mostrar los atributos de cada clase heredada.
4 Crear un archivo principal que permita interactuar con cada clase. Principal (padre) y heredadas
(hijas)
1 Generar Diagrama UML
 x 2 Implementar entradas y salidas son la clase JOptionPane */

import javax.swing.JOptionPane;

public class Vehiculo {
    String[] menuCreacion = {"Crear Auto", "Crear Camion", "Crear Colectivo","Salir"};
    private String marca, color;
    private int modelo, consumoCombustible, velocidadMaxima;

    Vehiculo (String marc, String col, int model, int cosumoComb, int velocidadMax){
        this.marca = marc;
        this.color = col;
        this.modelo = model;
        this.velocidadMaxima = velocidadMax;
    }
    public int menu(){
        Auto auto0 = new Auto(modelo, consumoCombustible, null);
        int men = JOptionPane.showOptionDialog(null, "Bienvenido al menu de creacion de vehiculos" +"\n Selecciona la opcion:" , "Menu Creacion", modelo, consumoCombustible, null, menuCreacion, menuCreacion[0]);
        switch (men) {
            case 0: auto0.creacionAuto();
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
            default:
                break;
        }
        return men;
    }
   

    public float calcularConsumoCombustible(int distancia, int aceleraion, float fren){
        float consumo = 0;
        float frenado;
        consumo = distancia / aceleraion * 100;
        frenado = fren * consumo / 100;

        return consumo; 
    }
    


    @Override
    public String toString() {
        return "Vehiculo [marca=" + marca + ", color=" + color + ", modelo=" + modelo + ", consumoCombustible="
                + consumoCombustible + ", velocidadMaxima=" + velocidadMaxima + "]";
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public int getConsumoCombustible() {
        return consumoCombustible;
    }

    public void setConsumoCombustible(int consumoCombustible) {
        this.consumoCombustible = consumoCombustible;
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }
    

}
