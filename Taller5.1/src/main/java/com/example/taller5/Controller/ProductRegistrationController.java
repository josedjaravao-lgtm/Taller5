package com.example.taller5.Controller;


import com.example.taller5.Model.Producto;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ProductRegistrationController {
    @FXML
    private TextField nameField;
    @FXML
    private TextField codeField;
    @FXML
    private TextField descriptionField;
    @FXML
    private TextField priceField;
    @FXML
    private Label welcomeText;


    private void showAlert(String title, String content) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
        errorAlert.setTitle(title);
        errorAlert.setHeaderText(null);
        errorAlert.setContentText(content);
        errorAlert.showAndWait();
    }

    @FXML
    protected void onRegisterButtonClick() {
        String name = nameField.getText().trim();
        String code = codeField.getText().trim();
        String description = descriptionField.getText().trim();
        String price = priceField.getText().trim();



        if (name.isEmpty() || code.isEmpty() || description.isEmpty()
                || price.isEmpty() ) {
            showAlert("Error de Validación", "Por favor, complete todos los campos para registrar el producto.");
            return;
        }


        if (!name.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ\\s]+")) {
            showAlert("Error de Formato", "El campo Nombre solo debe contener letras.");
            return;
        }


        double priceValue;
        try {

            priceValue = Double.parseDouble(price);
            if (priceValue <= 0) { // Se incluye cero como valor inválido para precio
                showAlert("Error de Formato", "El valor del Precio debe ser un número positivo.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert("Error de Formato", "El campo Precio debe ser un número decimal o entero válido.");
            return;
        }


        if (!code.matches("[a-zA-Z0-9\\s]+")) {
            showAlert("Error de Formato", "El campo Código solo debe contener letras y números.");
            return;
        }


        if (description.length() < 10) {
            showAlert("Error de Validación", "La descripción es demasiado corta.");
            return;
        }


        Producto newProduct = new Producto(name, code, description, priceValue);


        ViewProductController.addProducto(newProduct);

        System.out.println("Nuevo Producto Registrado:");
        System.out.println(newProduct.toString());

        Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
        successAlert.setTitle("Registro Exitoso");
        successAlert.setHeaderText(null);
        successAlert.setContentText("El producto " + name + " ha sido registrado correctamente.");
        successAlert.showAndWait();


        nameField.clear();
        codeField.clear();
        descriptionField.clear();
        priceField.clear();
    }
}