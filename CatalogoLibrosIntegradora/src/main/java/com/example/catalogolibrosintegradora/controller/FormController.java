package com.example.catalogolibrosintegradora.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import javafx.stage.Stage;
import com.example.catalogolibrosintegradora.model.Libro;

public class FormController {

    private Libro libroEditar = null;

    public void setLibro(Libro libro) {
        this.libroEditar = libro;

        txtIsbn.setText(libro.getIsbn());
        txtTitulo.setText(libro.getTitulo());
        txtAutor.setText(libro.getAutor());
        txtAnio.setText(String.valueOf(libro.getAnio()));
        txtGenero.setText(libro.getGenero());
        chkDisponible.setSelected(libro.isDisponible());
    }

    @FXML private TextField txtIsbn;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtAutor;
    @FXML private TextField txtAnio;
    @FXML private TextField txtGenero;
    @FXML private CheckBox chkDisponible;

    private MainController mainController;

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }

    @FXML
    public void guardar() {
        try {
            String isbn = txtIsbn.getText();
            String titulo = txtTitulo.getText();
            String autor = txtAutor.getText();
            int anio = Integer.parseInt(txtAnio.getText());
            String genero = txtGenero.getText();
            boolean disponible = chkDisponible.isSelected();

            if (libroEditar == null) {
                Libro libro = new Libro(isbn, titulo, autor, anio, genero, disponible);
                mainController.agregarLibroATabla(libro);
            } else {
                libroEditar.setIsbn(isbn);
                libroEditar.setTitulo(titulo);
                libroEditar.setAutor(autor);
                libroEditar.setAnio(anio);
                libroEditar.setGenero(genero);
                libroEditar.setDisponible(disponible);

                mainController.refrescarTabla();
            }
            Stage stage = (Stage) txtIsbn.getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void cancelar() {
        Stage stage = (Stage) txtIsbn.getScene().getWindow();
        stage.close();
    }
}