package pe.edu.upeu.controller;


import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import pe.edu.upeu.enums.EstadoCaso;
import pe.edu.upeu.model.Vehiculo;
import pe.edu.upeu.service.VehiculoService;
import pe.edu.upeu.service.VehiculoServiceImp;

public class VehiculoController {

  @FXML
  Button btnGuardar, btnActualizar, btnLimpiar, btnEliminar;
  @FXML
  TextField txtPlaca, txtMarca, txtModelo, txtDenuncia, txtBuscar;
  @FXML
  ComboBox<EstadoCaso> cbEstado;
  @FXML
    TableView<Vehiculo> tablaVehiculos;
  //columnas declaradas por codigo
    private TableColumn<Vehiculo, String> colPlaca, colMarca, colModelo, colDenuncia;
    private TableColumn<Vehiculo, EstadoCaso> colEstado;
    ObservableList<Vehiculo> vehiculos;
    FilteredList<Vehiculo> vehiculosFiltrados;
    int index =-1;
    VehiculoService vs = VehiculoServiceImp.getInstance();
    private Vehiculo newValue;

    @FXML
   public void initialize() {
       cbEstado.setItems(FXCollections.observableArrayList(EstadoCaso.values()));
       definirColumnas();
       listar();
        agregarEventoSeleccion();
       desacActBotton(true);

       btnEliminar.setOnAction((ActionEvent e) -> {
           if (index != -1) {
               vs.delete(index);
               listar();
               limpiarForm();
               desacActBotton(true);
           }
       });

       btnLimpiar.setOnAction((ActionEvent e) ->{
           limpiarForm();
       });
       btnGuardar.setOnAction((ActionEvent e) ->{
           guardarVehiculo();
       });
       btnActualizar.setOnAction((ActionEvent e) ->{
           if (index != -1){
               guardarVehiculo();
               desacActBotton(true);
           }
       });
   }


    private void guardarVehiculo() {
       Vehiculo V = new Vehiculo(
               txtPlaca.getText(),
               txtMarca.getText(),
               txtModelo.getText(),
               txtDenuncia.getText(),
               cbEstado.getValue()
       );
       if (index == -1){
           vs.save(V);
           limpiarForm();
           index = -1;
       }else {
           vs.update(V, index);
           limpiarForm();
       }
       listar();
    }

    private void limpiarForm() {
       txtPlaca.setText("");
       txtMarca.setText("");
       txtModelo.setText("");
       txtDenuncia.setText("");
       txtBuscar.setText("");
       cbEstado.getSelectionModel().clearSelection();
       index = -1;
       tablaVehiculos.getSelectionModel().clearSelection();
       desacActBotton(true);
       btnGuardar.setDisable(true);
    }

    private void desacActBotton(boolean valor){
       btnActualizar.setDisable(valor);
       btnEliminar.setDisable(valor);
    }

    private void agregarEventoSeleccion() {
        // Cuando haces clic en una fila de la tabla, los datos bajan al formulario
        tablaVehiculos.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        index = tablaVehiculos.getItems().indexOf(newValue);
                        txtPlaca.setText(newValue.getPlaca());
                        txtMarca.setText(newValue.getMarca());
                        txtModelo.setText(newValue.getModelo());
                        txtDenuncia.setText(newValue.getDenuncia());
                        cbEstado.setValue(newValue.getEstado());

                        desacActBotton(false);
                        btnGuardar.setDisable(true);
                    }
                });
    }

    private void listar() {
       colPlaca.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPlaca()));
       colMarca.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMarca()));
       colModelo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getModelo()));
       colDenuncia.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDenuncia()));
        colEstado.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getEstado()));
        vehiculos = FXCollections.observableArrayList(vs.finAll());
        vehiculosFiltrados =new FilteredList<>(vehiculos,p -> true );
        tablaVehiculos.setItems(vehiculosFiltrados);
    }

    private void definirColumnas() {
       colPlaca = new TableColumn<>("Placa");
       colMarca = new TableColumn<>("Marca");
       colModelo = new TableColumn<>("Modelo");
       colDenuncia = new TableColumn<>("Denuncia");
       colEstado = new TableColumn<>("Estado");
       tablaVehiculos.getColumns().addAll(colPlaca, colMarca, colModelo, colDenuncia, colEstado);
    }
    private void configurarBuscador() {

        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> {
            vehiculosFiltrados.setPredicate(vehiculo -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String texto = newValue.toLowerCase();


                if (vehiculo.getPlaca().toLowerCase().contains(texto)) {
                    return true;
                } else if (vehiculo.getDenuncia().toLowerCase().contains(texto)) {
                    return true;
                }

                return false;
            });
        });
    }
}