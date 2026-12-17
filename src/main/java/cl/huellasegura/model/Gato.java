package cl.huellasegura.model;

import java.time.LocalDate;

public class Gato extends Animal {
    private boolean esIndoor;
    private boolean esterilizado;

    public Gato(int id, String nombre, int edadMeses, LocalDate fechaIngreso,
                String estadoSalud, String estadoAdopcion,
                boolean esIndoor, boolean esterilizado) {
        super(id, nombre, edadMeses, fechaIngreso, estadoSalud, estadoAdopcion);
        this.esIndoor = esIndoor;
        this.esterilizado = esterilizado;
    }

    @Override
    public String getEspecie() { return "GATO"; }

    @Override
    public String obtenerResumenCuidados() {
        return (esIndoor ? "Indoor" : "Exterior/Mixto") + " | " +
               (esterilizado ? "Esterilizado" : "Sin esterilizar");
    }

    @Override
    public String obtenerRequisitosAdopcion() {
        String malla = esIndoor ? "Requiere malla de seguridad en ventanas." : "Acceso controlado al exterior.";
        String est = esterilizado ? "Ya esterilizado." : "Compromiso de esterilizaciÃ³n.";
        return malla + " " + est;
    }

    public boolean isEsIndoor() { return esIndoor; }
    public void setEsIndoor(boolean esIndoor) { this.esIndoor = esIndoor; }
    public boolean isEsterilizado() { return esterilizado; }
    public void setEsterilizado(boolean esterilizado) { this.esterilizado = esterilizado; }
}
