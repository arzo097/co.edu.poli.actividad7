package co.poli.edu.modelo;

public class SimuladorMagnetico extends SimuladorGravedad {

    private double intensidadCampo;
    private String tipoBobina;

    public SimuladorMagnetico(String id, String nombre, double capacidad,
                              double nivelGravedad, double intensidadCampo, String tipoBobina) {
        super(id, nombre, capacidad, nivelGravedad, "MAGNÉTICO");
        this.intensidadCampo = intensidadCampo;
        this.tipoBobina = tipoBobina;
    }

    public double getIntensidadCampo() { return intensidadCampo; }
    public void setIntensidadCampo(double intensidadCampo) { this.intensidadCampo = intensidadCampo; }
    public String getTipoBobina() { return tipoBobina; }
    public void setTipoBobina(String tipoBobina) { this.tipoBobina = tipoBobina; }

    @Override
    public String mostrarInfo() {
        return "[SimuladorMagnético] " + getNombre()
             + " | " + nivelGravedad + "G"
             + " | " + intensidadCampo + " T"
             + " | Bobina: " + tipoBobina;
    }

    public void calibrar() {
        System.out.println(getNombre() + ": calibración automática.");
    }

    public void calibrar(double tesla) {
        System.out.println(getNombre() + ": calibrando campo a " + tesla + " T.");
    }

    @Override
    public void activar() {
        System.out.println("Activando magnético '" + getNombre()
                         + "' — campo: " + intensidadCampo + " T");
    }

    @Override
    public double calcularCosto() {
        return intensidadCampo * 500 + nivelGravedad * 150;
    }

    @Override
    public String toString() {
        return "SimuladorMagnetico{nombre='" + getNombre()
             + "', campo=" + intensidadCampo + "T, bobina='" + tipoBobina + "'}";
    }
}