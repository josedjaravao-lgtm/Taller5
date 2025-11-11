package com.example.taller5.Controller;

import com.example.taller5.Model.Client;
import com.example.taller5.Model.Venta;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class ViewSaleController implements Initializable {

    @FXML
    private TableView<Venta> salesTable;
    @FXML
    private TableColumn<Venta, String> clientColumn;
    @FXML
    private TableColumn<Venta, String> productColumn;
    @FXML
    private TableColumn<Venta, Integer> quantityColumn;
    @FXML
    private TableColumn<Venta, Double> totalColumn;
    @FXML
    private TableColumn<Venta, String> timeColumn; // Columna para la hora

    private static ObservableList<Venta> salesListStatic = FXCollections.observableArrayList();

    public static void addVenta(Venta newSale) {
        salesListStatic.add(newSale);
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        // Mapping de los Getters en el modelo Venta.java
        clientColumn.setCellValueFactory(new PropertyValueFactory<>("nombreCliente")); // Usa getNombreCliente()
        productColumn.setCellValueFactory(new PropertyValueFactory<>("nombreProducto")); // Usa getNombreProducto()
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        totalColumn.setCellValueFactory(new PropertyValueFactory<>("totalVenta"));
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("horaFormatted")); // Usa getHoraFormatted()

        salesTable.setItems(salesListStatic);
    }

    @FXML
    private void onEliminar() {
        Venta selectedSale = salesTable.getSelectionModel().getSelectedItem();

        if (selectedSale == null) {
            showAlert(Alert.AlertType.WARNING, "Selección Requerida",
                    "Por favor, selecciona una venta del historial para eliminarla.");
            return;
        }

        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Confirmación de Eliminación");
        confirmationAlert.setHeaderText("¿Estás seguro de que quieres eliminar esta venta?");

        confirmationAlert.setContentText("Venta a eliminar:\n" +
                "Cliente: " + selectedSale.getCliente().getName() +
                "\nProducto: " + selectedSale.getProducto().getName() +
                "\nTotal: $" + String.format("%.2f", selectedSale.getTotalVenta()));

        Optional<ButtonType> result = confirmationAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {

            performDeletion(selectedSale);
        }
    }

    private void performDeletion(Venta saleToDelete) {

        boolean removed = salesListStatic.remove(saleToDelete);

        if (removed) {

            showAlert(Alert.AlertType.INFORMATION, "Eliminación Exitosa",
                    "La venta del producto " + saleToDelete.getProducto().getName() +
                            " ha sido eliminada correctamente.");
        } else {

            showAlert(Alert.AlertType.ERROR, "Error de Eliminación",
                    "No se pudo encontrar la venta en la lista para eliminarla.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

}