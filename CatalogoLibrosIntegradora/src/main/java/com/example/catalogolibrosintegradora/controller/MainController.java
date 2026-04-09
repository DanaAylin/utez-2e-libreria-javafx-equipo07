package com.example.catalogolibrosintegradora.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.example.catalogolibrosintegradora.model.Libro;
import com.example.catalogolibrosintegradora.controller.FormController;

public class MainController {

    public void refrescarTabla() {
        tabla.refresh();
    }

    public void agregarLibroATabla(Libro libro) {
        tabla.getItems().add(libro);
    }

    @FXML
    public void initialize() {

        colIsbn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getIsbn())
        );

        colTitulo.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getTitulo())
        );

        colAutor.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getAutor())
        );

        colAnio.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getAnio())
        );

        colGenero.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getGenero())
        );

        colDisponible.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().isDisponible())
        );
    }

    @FXML
    private TableView<Libro> tabla;

    @FXML
    private TableColumn<Libro, String> colIsbn;

    @FXML
    private TableColumn<Libro, String> colTitulo;

    @FXML
    private TableColumn<Libro, String> colAutor;

    @FXML
    private TableColumn<Libro, Integer> colAnio;

    @FXML
    private TableColumn<Libro, String> colGenero;

    @FXML
    private TableColumn<Libro, Boolean> colDisponible;

    @FXML
    public void nuevoLibro() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/formulario.fxml")
            );

            Scene scene = new Scene(loader.load());

            FormController formController = loader.getController();
            formController.setMainController(this);

            Stage stage = new Stage();
            stage.setTitle("Nuevo Libro");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void editarLibro() {
        try {
            Libro seleccionado = tabla.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                System.out.println("Selecciona un libro primero");
                return;
            }

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/formulario.fxml")
            );

            Scene scene = new Scene(loader.load());

            FormController formController = loader.getController();
            formController.setMainController(this);
            formController.setLibro(seleccionado);

            Stage stage = new Stage();
            stage.setTitle("Editar Libro");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void eliminarLibro() {
        Libro seleccionado = tabla.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {
            tabla.getItems().remove(seleccionado);
            System.out.println("Libro eliminado");
        } else {
            System.out.println("Selecciona un libro primero");
        }
    }

    @FXML
    public void verDetalle() {
        try {
            Libro seleccionado = tabla.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                System.out.println("Selecciona un libro primero");
                return;
            }

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/detalle.fxml")
            );

            Scene scene = new Scene(loader.load());

            DetailController controller = loader.getController();
            controller.setLibro(seleccionado);

            Stage stage = new Stage();
            stage.setTitle("Detalle del Libro");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void exportar() {
        try {
            java.io.FileWriter writer = new java.io.FileWriter("libros.csv");
            writer.write("ISBN,Titulo,Autor,Anio,Genero,Disponible\n");

            for (Libro libro : tabla.getItems()) {
                writer.write(
                        libro.getIsbn() + "," +
                                libro.getTitulo() + "," +
                                libro.getAutor() + "," +
                                libro.getAnio() + "," +
                                libro.getGenero() + "," +
                                libro.isDisponible() + "\n"
                );
            }
            writer.close();

            System.out.println("Exportado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}