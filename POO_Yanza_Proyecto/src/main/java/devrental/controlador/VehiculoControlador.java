/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package devrental.controlador;

import java.util.ArrayList;
import devrental.modelo.Vehiculo;

public class VehiculoControlador {
    private ArrayList<Vehiculo> listaVehiculos = new ArrayList<>();

    public void agregarVehiculo(Vehiculo v) {
        listaVehiculos.add(v);
    }

    public ArrayList<Vehiculo> getVehiculos() {
        return listaVehiculos;
    }
}

