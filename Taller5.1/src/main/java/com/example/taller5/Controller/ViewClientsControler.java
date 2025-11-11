package com.example.taller5.Controller;

import com.example.taller5.Model.Client;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class ViewClientsControler implements Initializable {

    @FXML
    private TableView<Client> clientTable;
    @FXML
    private TableColumn<Client, String> nameColumn;
    @FXML
    private TableColumn<Client, String> idColumn;
    @FXML
    private TableColumn<Client, String> ageColumn;
    @FXML
    private TableColumn<Client, String> mailColumn;
    @FXML
    private TableColumn<Client, String> phoneColumn;
    @FXML
    private TableColumn<Client, String> accountColumn;
    @FXML
    private Label welcomeText;

    private static ObservableList<Client> clientListStatic = FXCollections.observableArrayList();
    private ObservableList<Client> clientList = clientListStatic;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (clientListStatic.isEmpty()) {
            loadDummyData();
        }

        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        mailColumn.setCellValueFactory(new PropertyValueFactory<>("mail"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));



        clientTable.setItems(clientListStatic);
    }

    public static void addClient(Client newClient) {
        clientListStatic.add(newClient);
    }

    private void loadDummyData() {

        Client client1 = new Client("Ana Perez", 21, "1032988652", "ana.perez@mail.com", "3204387063");
        Client client2 = new Client("Juan Lopez", 22, "1032688787", "juan.lopez@mail.com", "3218917298");


        clientListStatic.add(client1);
        clientListStatic.add(client2);

    }
    @FXML
    private void onEliminar() {

        Client selectedClient = clientTable.getSelectionModel().getSelectedItem();


        if (selectedClient == null) {
            showAlert(Alert.AlertType.WARNING, "Selección Requerida",
                    "Por favor, selecciona un cliente de la tabla para eliminarlo.");
            return;
        }


        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Confirmación de Eliminación");
        confirmationAlert.setHeaderText("¿Estás seguro de que quieres eliminar a este cliente?");
        confirmationAlert.setContentText("Cliente a eliminar: " + selectedClient.getName() +
                " (ID: " + selectedClient.getId() + ")");


        Optional<ButtonType> result = confirmationAlert.showAndWait();


        if (result.isPresent() && result.get() == ButtonType.OK) {

            performDeletion(selectedClient);
        }

    }


    private void performDeletion(Client clientToDelete) {

        boolean removed = clientListStatic.remove(clientToDelete);

        if (removed) {
            // La ObservableList notifica a la TableView automáticamente (REFRESCO)
            showAlert(Alert.AlertType.INFORMATION, "Eliminación Exitosa",
                    "El cliente " + clientToDelete.getName() + " ha sido eliminado correctamente.");
        } else {
            showAlert(Alert.AlertType.ERROR, "Error de Eliminación",
                    "No se pudo encontrar al cliente en la lista para eliminarlo.");
        }
    }


    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
    public static ObservableList<Client> getClientListStatic() {
        return clientListStatic;
    }
}
