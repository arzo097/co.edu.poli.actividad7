package co.poli.edu.modelo;

public class SimuladorGravedad extends Simulador {

    protected double nivelGravedad;
    protected String modoCalibracion;

    public SimuladorGravedad(String id, String nombre, double capacidad,
                             double nivelGravedad, String modoCalibracion) {
        super(id, nombre, capacidad);
        this.nivelGravedad = nivelGravedad;
        this.modoCalibracion = modoCalibracion;
    }

    public SimuladorGravedad(String id, String nombre, double nivelGravedad) {
        super(id, nombre);
        this.nivelGravedad = nivelGravedad;
        this.modoCalibracion = "ESTÁNDAR";
    }

    public double getNivelGravedad() { return nivelGravedad; }
    public void setNivelGravedad(double nivelGravedad) { this.nivelGravedad = nivelGravedad; }
    public String getModoCalibracion() { return modoCalibracion; }
    public void setModoCalibracion(String modoCalibracion) { this.modoCalibracion = modoCalibracion; }

    @Override
    public String mostrarInfo() {
        return "[SimuladorGravedad] " + getNombre()
             + " | Gravedad: " + nivelGravedad + "G"
             + " | Calibración: " + modoCalibracion;
    }

    @Override
    public void activar() {
        System.out.println("Activando SimuladorGravedad: " + getNombre()
                         + " a " + nivelGravedad + "G");
    }

    @Override
    public double calcularCosto() {
        return nivelGravedad * 100;
    }

    @Override
    public String toString() {
        return "SimuladorGravedad{nombre='" + getNombre()
             + "', gravedad=" + nivelGravedad
             + ", calibración='" + modoCalibracion + "'}";
    }
}