package com.example.registro_app.controllers;

import com.example.registro_app.dao.EstudianteDao;
import com.example.registro_app.modelos.Estudiante;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.LocalDate;

public class EstudianteController {
    EstudianteDao listado = new EstudianteDao();

    @FXML
    private TextField txtNombres;
    @FXML
    private TextField txtApellidos;
    @FXML
    private TextField txtCarrera;
    @FXML
    private DatePicker dpFechaNac;
    @FXML
    private CheckBox chkTieneBeca;
    @FXML
    private Label lblRegistros;
    @FXML
    protected void guardarOnClick(){
        leerDatos();
        contarRegistros();
    }

    private void leerDatos(){
        String nombre = txtNombres.getText();
        String apellidos = txtApellidos.getText();
        String carrera = txtCarrera.getText();
        LocalDate fechaNac = dpFechaNac.getValue();
        Boolean tieneBeca = chkTieneBeca.isSelected();
        agregarDatos(new Estudiante(nombre, apellidos, carrera, fechaNac, tieneBeca));
    }

    private void agregarDatos(Estudiante estudiante){
        listado.agregar(estudiante);
    }

    private void contarRegistros(){
        lblRegistros.setText("Cantidad de registros: " + listado.obtenerRegistros().size());
    }
}
