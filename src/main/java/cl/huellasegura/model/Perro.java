package cl.huellasegura.model;

import java.time.LocalDate;

public class Perro extends Animal {
    private String tamano;
    private boolean requierePaseoDiario;

    public Perro(int id, String nombre, int edadMeses, LocalDate fechaIngreso,
                 String estadoSalud, String estadoAdopcion,
                 String tamano, boolean requierePaseoDiario) {
        super(id, nombre, edadMeses, fechaIngreso, estadoSalud, estadoAdopcion);
        this.tamano = tamano;
        this.requierePaseoDiario = requierePaseoDiario;
    }

    @Override
    public String getEspecie() { return "PERRO"; }

    @Override
    public String obtenerResumenCuidados() {
        String paseo = requierePaseoDiario ? "Paseo diario obligatorio" : "Paseos moderados";
        return "TamaÃ±o " + tamano + " | " + paseo;
    }

    @Override
    public String obtenerRequisitosAdopcion() {
        if ("Grande".equalsIgnoreCase(tamano)) return "Requiere patio amplio y paseos diarios.";
        if ("Mediano".equalsIgnoreCase(tamano)) return "Requiere espacio moderado y rutina de paseos.";
        return "Apto para departamento; " + (requierePaseoDiario ? "requiere paseo diario." : "actividad baja.");
    }

    public String getTamano() { return tamano; }
    public void setTamano(String tamano) { this.tamano = tamano; }
    public boolean isRequierePaseoDiario() { return requierePaseoDiario; }
    public void setRequierePaseoDiario(boolean requierePaseoDiario) { this.requierePaseoDiario = requierePaseoDiario; }
}
