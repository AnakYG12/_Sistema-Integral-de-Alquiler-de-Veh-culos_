package devrental.modelo;

/**
 * Clase base que representa un vehículo del sistema DevRental.
 */
public  class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private double precioDia;
    private static int contadorVehiculos = 0;

    /** Constructor por defecto */
    public Vehiculo() {
        contadorVehiculos++;
    }

    /** Constructor con parámetros */
    public Vehiculo(String placa, String marca, String modelo, double precioDia) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        setPrecioDia(precioDia);
        contadorVehiculos++;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getPrecioDia() { return precioDia; }

    public void setPrecioDia(double precioDia) {
        if (precioDia <= 0) {
            throw new IllegalArgumentException(" El precio por dia debe ser mayor a 0.");
        }
        this.precioDia = precioDia;
    }

    public static int getContadorVehiculos() {
        return contadorVehiculos;
    }

    @Override
    public String toString() {
        return "Placa: " + placa + ", Marca: " + marca + ", Modelo: " + modelo + ", Precio/dia: " + precioDia;
    }
}
