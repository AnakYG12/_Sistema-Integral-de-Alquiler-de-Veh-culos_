/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package devrental.vista;

import devrental.modelo.*;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase principal de DevRental (por consola).
 */
public class POO_Yanza_Proyecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Iniciando sistema DevRental...\n");

            // Crear algunos vehículos con placas y precios distintos
            Coche coche1 = new Coche("KLM456", "Toyota", "Corolla", 60, 4);
            Coche coche2 = new Coche("QRS321", "Honda", "Civic", 55, 4);
            Motocicleta moto1 = new Motocicleta("MOTO99", "Suzuki", "GSX", 35, 200);

            Vehiculo[] vehiculos = { coche1, coche2, moto1 };

            System.out.println("Vehiculos disponibles:");
            for (Vehiculo v : vehiculos) {
                System.out.println(v);
            }

            // Pedir marca en lugar de placa
            System.out.print("\nIngrese la marca del vehiculo que desea alquilar: ");
            String marca = sc.nextLine();

            Vehiculo elegido = null;
            for (Vehiculo v : vehiculos) {
                if (v.getMarca().equalsIgnoreCase(marca)) {
                    elegido = v;
                    break;
                }
            }

            if (elegido == null) {
                throw new DatosInvalidosException("No existe un vehiculo con esa marca.");
            }

            System.out.print("Ingrese el numero de dias de alquiler: ");
            int dias = sc.nextInt();

            if (dias <= 0) {
                throw new IllegalArgumentException("Los dias deben ser mayores que 0.");
            }

            double total = elegido.getPrecioDia() * dias;
            System.out.println("\nAlquiler exitoso de:");
            System.out.println(elegido);
            System.out.println("Total a pagar: " + total);

        } catch (InputMismatchException e) {
            System.err.println("Error: Ingrese un numero valido.");
        } catch (DatosInvalidosException e) {
            System.err.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("⚠️ " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        } finally {
            System.out.println("\nGracias por usar DevRental.");
            sc.close();
        }
    }
}
