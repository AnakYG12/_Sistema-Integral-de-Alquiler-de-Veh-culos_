/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package devrental.modelo;



/**
 * Clase que representa un coche.
 */
public class Coche extends Vehiculo {
    private int numPuertas;

    public Coche() {
        super();
    }

    public Coche(String placa, String marca, String modelo, double precioDia, int numPuertas) {
        super(placa, marca, modelo, precioDia);
        this.numPuertas = numPuertas;
    }

    public int getNumPuertas() { return numPuertas; }

    public void setNumPuertas(int numPuertas) {
        if (numPuertas <= 0) {
            throw new IllegalArgumentException("❌ El número de puertas debe ser mayor a 0.");
        }
        this.numPuertas = numPuertas;
    }

    @Override
    public String toString() {
        return super.toString() + ", Puertas: " + numPuertas;
    }
}
