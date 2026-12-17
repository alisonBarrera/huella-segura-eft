package cl.huellasegura.controller;

import cl.huellasegura.dao.AnimalDAO;
import cl.huellasegura.dao.AnimalDAOImpl;
import cl.huellasegura.model.Animal;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

public class MainController {
    @FXML private TextField txtBuscar;
    @FXML private TableView<Animal> tablaMascotas;
    @FXML private TableColumn<Animal, Integer> colId;
    @FXML private TableColumn<Animal, String> colNombre;
    @FXML private TableColumn<Animal, String> colEspecie;
    @FXML private TableColumn<Animal, Integer> colEdad;
    @FXML private TableColumn<Animal, LocalDate> colFecha;
    @FXML private TableColumn<Animal, String> colSalud;
    @FXML private TableColumn<Animal, String> colAdopcion;
    @FXML private TableColumn<Animal, String> colCuidados;
    @FXML private TableColumn<Animal, String> colRequisitos;

    private final AnimalDAO animalDAO = new AnimalDAOImpl();
    private final ObservableList<Animal> listaAnimales = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edadMeses"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
        colSalud.setCellValueFactory(new PropertyValueFactory<>("estadoSalud"));
        colAdopcion.setCellValueFactory(new PropertyValueFactory<>("estadoAdopcion"));
        colCuidados.setCellValueFactory(new PropertyValueFactory<>("resumenCuidados"));
        colRequisitos.setCellValueFactory(new PropertyValueFactory<>("requisitosAdopcion"));

        FilteredList<Animal> filtrados = new FilteredList<>(listaAnimales, p -> true);
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> {
            String filtro = (newVal == null) ? "" : newVal.toLowerCase().trim();
            filtrados.setPredicate(animal ->
                    filtro.isEmpty() ||
                    animal.getNombre().toLowerCase().contains(filtro) ||
                    animal.getEspecie().toLowerCase().contains(filtro) ||
                    animal.getEstadoSalud().toLowerCase().contains(filtro) ||
                    animal.getEstadoAdopcion().toLowerCase().contains(filtro));
        });

        tablaMascotas.setItems(filtrados);
        cargarDatos();
    }

    private void cargarDatos() {
        try {
            listaAnimales.setAll(animalDAO.listarTodos());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar las mascotas: " + e.getMessage());
        }
    }

    @FXML private void onRegistrar() { abrirFormulario(null); }

    @FXML
    private void onEditar() {
        Animal seleccionado = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selecciÃ³n", "Seleccione una mascota para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void onEliminar() {
        Animal seleccionado = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selecciÃ³n", "Seleccione una mascota para eliminar.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminaciÃ³n");
        confirmacion.setHeaderText("Â¿Eliminar a " + seleccionado.getNombre() + "?");
        confirmacion.setContentText("Esta acciÃ³n eliminarÃ¡ el registro de la base de datos.");
        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                animalDAO.eliminar(seleccionado.getId());
                cargarDatos();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado", "Registro eliminado correctamente.");
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    @FXML private void onRefrescar() { cargarDatos(); }

    private void abrirFormulario(Animal animalEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/huellasegura/view/animal-form.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(animalEditar == null ? "Registrar Mascota" : "Editar Mascota");

            FormAnimalController controller = loader.getController();
            controller.setAnimalDAO(animalDAO);
            if (animalEditar != null) controller.cargarAnimal(animalEditar);

            stage.showAndWait();
            if (controller.isGuardado()) cargarDatos();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Vista", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
