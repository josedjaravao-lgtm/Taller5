package com.example.taller5.Controller;

import com.example.taller5.Model.Client;
import com.example.taller5.Model.Producto;
import com.example.taller5.Model.Venta;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.net.URL;
import java.util.ResourceBundle;

public class SaleRegistrationController implements Initializable {

    @FXML
    private ComboBox<Client> clientComboBox;
    @FXML
    private ComboBox<Producto> productComboBox;
    @FXML
    private TextField quantityField;
    @FXML
    private Label totalLabel;

    private void showAlert(String title, String content) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
        errorAlert.setTitle(title);
        errorAlert.setHeaderText(null);
        errorAlert.setContentText(content);
        errorAlert.showAndWait();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        clientComboBox.setItems(ViewClientsControler.getClientListStatic());
        productComboBox.setItems(ViewProductController.getProductListStatic());

        // Asegura que los ComboBox muestren el nombre del objeto (requiere un buen toString en Client y Producto)
        clientComboBox.setCellFactory(lv -> new ListCell<Client>() {
            @Override
            protected void updateItem(Client item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item.getName() + " (ID: " + item.getId() + ")");
            }
        });
        clientComboBox.setButtonCell(clientComboBox.getCellFactory().call(null));

        productComboBox.setCellFactory(lv -> new ListCell<Producto>() {
            @Override
            protected void updateItem(Producto item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item.getName() + " ($" + item.getPrecio() + ")");
            }
        });
        productComboBox.setButtonCell(productComboBox.getCellFactory().call(null));

        // Listener para actualizar el total al cambiar la cantidad
        quantityField.textProperty().addListener((obs, oldVal, newVal) -> calculateTotal());
        productComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> calculateTotal());
    }

    private void calculateTotal() {
        Producto selectedProduct = productComboBox.getSelectionModel().getSelectedItem();
        String quantityStr = quantityField.getText().trim();

        if (selectedProduct == null || quantityStr.isEmpty()) {
            totalLabel.setText("$0.00");
            return;
        }

        try {
            int quantity = Integer.parseInt(quantityStr);
            if (quantity <= 0) {
                totalLabel.setText("$0.00");
                return;
            }
            double total = quantity * selectedProduct.getPrecio();
            totalLabel.setText(String.format("$%.2f", total));
        } catch (NumberFormatException e) {
            totalLabel.setText("Error");
        }
    }


    @FXML
    protected void onRegisterSaleButtonClick(ActionEvent event) {
        Client selectedClient = clientComboBox.getSelectionModel().getSelectedItem();
        Producto selectedProduct = productComboBox.getSelectionModel().getSelectedItem();
        String quantityStr = quantityField.getText().trim();

        if (selectedClient == null || selectedProduct == null || quantityStr.isEmpty()) {
            showAlert("Error de Validación", "Por favor, seleccione un cliente, un producto y la cantidad.");
            return;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr);
            if (quantity <= 0) {
                showAlert("Error de Formato", "La cantidad debe ser un número entero positivo.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert("Error de Formato", "La cantidad debe ser un número entero válido.");
            return;
        }

        double total = quantity * selectedProduct.getPrecio();

        Venta newSale = new Venta(selectedClient, selectedProduct, quantity, total);


        ViewSaleController.addVenta(newSale);

        Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
        successAlert.setTitle("Venta Exitosa");
        successAlert.setHeaderText(null);
        successAlert.setContentText(String.format("Venta registrada para %s. Total: $%.2f",
                selectedClient.getName(), total));
        successAlert.showAndWait();


        clientComboBox.getSelectionModel().clearSelection();
        productComboBox.getSelectionModel().clearSelection();
        quantityField.clear();
        totalLabel.setText("$0.00");
    }
}
