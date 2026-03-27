package co.poli.edu.modelo;

public abstract class Simulador {

    public static final int MAX_TURNOS = 10;

    private String id;
    protected String nombre;
    protected double capacidad;
    private static int totalSimuladores = 0;

    public Simulador(String id, String nombre, double capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        totalSimuladores++;
    }

    public Simulador(String id, String nombre) {
        this(id, nombre, 100.0);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getCapacidad() { return capacidad; }
    public void setCapacidad(double capacidad) { this.capacidad = capacidad; }

    public static int getTotalSimuladores() { return totalSimuladores; }

    public abstract void activar();

    public abstract double calcularCosto();

    public final void bloquearSimulador() {
        System.out.println(">> Simulador '" + nombre + "' BLOQUEADO. No acepta turnos.");
    }

    public String mostrarInfo() {
        return "[Simulador] ID: " + id + " | Nombre: " + nombre + " | Capacidad: " + capacidad;
    }

    @Override
    public String toString() {
        return "Simulador{id='" + id + "', nombre='" + nombre + "', capacidad=" + capacidad + "}";
    }
}