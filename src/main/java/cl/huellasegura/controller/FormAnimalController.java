package cl.huellasegura.controller;

import cl.huellasegura.dao.AnimalDAO;
import cl.huellasegura.model.Animal;
import cl.huellasegura.model.Gato;
import cl.huellasegura.model.Perro;
import cl.huellasegura.util.ValidadorAnimal;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.time.LocalDate;

public class FormAnimalController {
    @FXML private Label lblTitulo;
    @FXML private ComboBox<String> cbEspecie;
    @FXML private TextField txtNombre;
    @FXML private TextField txtEdad;
    @FXML private DatePicker dpFechaIngreso;
    @FXML private ComboBox<String> cbSalud;
    @FXML private ComboBox<String> cbAdopcion;
    @FXML private VBox panelPerro;
    @FXML private ComboBox<String> cbTamano;
    @FXML private CheckBox chkPaseoDiario;
    @FXML private VBox panelGato;
    @FXML private CheckBox chkIndoor;
    @FXML private CheckBox chkEsterilizado;

    private AnimalDAO animalDAO;
    private Animal animalActual;
    private boolean guardado = false;

    @FXML
    public void initialize() {
        cbEspecie.getItems().addAll("PERRO", "GATO");
        cbSalud.getItems().addAll("Sano", "En Tratamiento", "Recuperado");
        cbAdopcion.getItems().addAll("Disponible", "Reservado", "Adoptado");
        cbTamano.getItems().addAll("PequeÃ±o", "Mediano", "Grande");

        cbEspecie.valueProperty().addListener((obs, oldVal, newVal) -> actualizarPanelEspecie(newVal));
        cbEspecie.setValue("PERRO");
        cbSalud.setValue("Sano");
        cbAdopcion.setValue("Disponible");
        cbTamano.setValue("Mediano");
        dpFechaIngreso.setValue(LocalDate.now());
    }

    private void actualizarPanelEspecie(String especie) {
        boolean esPerro = "PERRO".equalsIgnoreCase(especie);
        panelPerro.setVisible(esPerro);
        panelPerro.setManaged(esPerro);
        panelGato.setVisible(!esPerro);
        panelGato.setManaged(!esPerro);
    }

    public void setAnimalDAO(AnimalDAO animalDAO) { this.animalDAO = animalDAO; }

    public void cargarAnimal(Animal animal) {
        this.animalActual = animal;
        lblTitulo.setText("Editar Mascota (ID: " + animal.getId() + ")");
        cbEspecie.setValue(animal.getEspecie());
        txtNombre.setText(animal.getNombre());
        txtEdad.setText(String.valueOf(animal.getEdadMeses()));
        dpFechaIngreso.setValue(animal.getFechaIngreso());
        cbSalud.setValue(animal.getEstadoSalud());
        cbAdopcion.setValue(animal.getEstadoAdopcion());

        if (animal instanceof Perro perro) {
            cbTamano.setValue(perro.getTamano());
            chkPaseoDiario.setSelected(perro.isRequierePaseoDiario());
        } else if (animal instanceof Gato gato) {
            chkIndoor.setSelected(gato.isEsIndoor());
            chkEsterilizado.setSelected(gato.isEsterilizado());
        }
    }

    public boolean isGuardado() { return guardado; }

    @FXML
    private void onGuardar() {
        try {
            String especie = cbEspecie.getValue();
            String nombre = txtNombre.getText();
            String edadTexto = txtEdad.getText();
            LocalDate fecha = dpFechaIngreso.getValue();
            String salud = cbSalud.getValue();
            String adopcion = cbAdopcion.getValue();

            ValidadorAnimal.validar(nombre, edadTexto, fecha, salud, adopcion, especie, cbTamano.getValue());

            int id = (animalActual == null) ? 0 : animalActual.getId();
            int edad = Integer.parseInt(edadTexto.trim());

            Animal animal = "PERRO".equalsIgnoreCase(especie)
                    ? new Perro(id, nombre.trim(), edad, fecha, salud, adopcion, cbTamano.getValue(), chkPaseoDiario.isSelected())
                    : new Gato(id, nombre.trim(), edad, fecha, salud, adopcion, chkIndoor.isSelected(), chkEsterilizado.isSelected());

            if (animalActual == null) animalDAO.insertar(animal);
            else animalDAO.actualizar(animal);

            guardado = true;
            cerrarVentana();
        } catch (IllegalArgumentException e) {
            mostrarError("ValidaciÃ³n", e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error de Base de Datos", "No se pudo guardar el registro: " + e.getMessage());
        }
    }

    @FXML private void onCancelar() { cerrarVentana(); }
    private void cerrarVentana() { ((Stage) txtNombre.getScene().getWindow()).close(); }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
