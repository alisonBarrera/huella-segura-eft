package cl.huellasegura.model;

import java.time.LocalDate;

public abstract class Animal implements Adoptable {
    private int id;
    private String nombre;
    private int edadMeses;
    private LocalDate fechaIngreso;
    private String estadoSalud;
    private String estadoAdopcion;

    public Animal(int id, String nombre, int edadMeses, LocalDate fechaIngreso,
                  String estadoSalud, String estadoAdopcion) {
        this.id = id;
        this.nombre = nombre;
        this.edadMeses = edadMeses;
        this.fechaIngreso = fechaIngreso;
        this.estadoSalud = estadoSalud;
        this.estadoAdopcion = estadoAdopcion;
    }

    public abstract String getEspecie();
    public abstract String obtenerResumenCuidados();

    @Override
    public boolean esAptoParaAdopcion() {
        return !"En Tratamiento".equalsIgnoreCase(this.estadoSalud);
    }

    public String getResumenCuidados() { return obtenerResumenCuidados(); }
    public String getRequisitosAdopcion() { return obtenerRequisitosAdopcion(); }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdadMeses() { return edadMeses; }
    public void setEdadMeses(int edadMeses) { this.edadMeses = edadMeses; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public String getEstadoSalud() { return estadoSalud; }
    public void setEstadoSalud(String estadoSalud) { this.estadoSalud = estadoSalud; }
    public String getEstadoAdopcion() { return estadoAdopcion; }
    public void setEstadoAdopcion(String estadoAdopcion) { this.estadoAdopcion = estadoAdopcion; }
}
