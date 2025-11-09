/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package devrental.modelo;

/**
 * Clase que representa una motocicleta.
 */
public class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta() {
        super();
    }

    public Motocicleta(String placa, String marca, String modelo, double precioDia, int cilindrada) {
        super(placa, marca, modelo, precioDia);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() { return cilindrada; }

    public void setCilindrada(int cilindrada) {
        if (cilindrada <= 0) {
            throw new IllegalArgumentException("❌ La cilindrada debe ser mayor a 0.");
        }
        this.cilindrada = cilindrada;
    }

    @Override
    public String toString() {
        return super.toString() + ", Cilindrada: " + cilindrada + "cc";
    }
}
