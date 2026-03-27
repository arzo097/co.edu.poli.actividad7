package co.poli.edu.modelo;

public class SimuladorCentrifugo extends SimuladorGravedad {

    private double rpm;
    private int numeroBrazos;

    public SimuladorCentrifugo(String id, String nombre, double capacidad,
                               double nivelGravedad, double rpm, int numeroBrazos) {
        super(id, nombre, capacidad, nivelGravedad, "CENTRÍFUGO");
        this.rpm = rpm;
        this.numeroBrazos = numeroBrazos;
    }

    public double getRpm() { return rpm; }
    public void setRpm(double rpm) { this.rpm = rpm; }
    public int getNumeroBrazos() { return numeroBrazos; }
    public void setNumeroBrazos(int numeroBrazos) { this.numeroBrazos = numeroBrazos; }

    @Override
    public String mostrarInfo() {
        return "[SimuladorCentrífugo] " + getNombre()
             + " | " + nivelGravedad + "G"
             + " | " + rpm + " RPM"
             + " | Brazos: " + numeroBrazos;
    }

    public void iniciarGiro() {
        System.out.println(getNombre() + ": iniciando giro libre.");
    }

    public void iniciarGiro(double velocidadObjetivo) {
        System.out.println(getNombre() + ": acelerando hasta " + velocidadObjetivo + " RPM.");
    }

    @Override
    public void activar() {
        System.out.println("Activando centrífuga '" + getNombre()
                         + "' a " + rpm + " RPM — gravedad simulada: " + nivelGravedad + "G");
    }

    @Override
    public double calcularCosto() {
        return rpm * 0.15 + nivelGravedad * 200;
    }

    @Override
    public String toString() {
        return "SimuladorCentrifugo{nombre='" + getNombre()
             + "', rpm=" + rpm + ", brazos=" + numeroBrazos + "}";
    }
}