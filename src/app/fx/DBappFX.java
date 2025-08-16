package app.fx;

import javafx.application.Application;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class DBappFX extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        // create a Table View
        TableView<Guest> tableView = new TableView<>();
        tableView.setEditable(true);

        // layout
        BorderPane borderPane = new BorderPane();
        VBox vBox = new VBox(tableView);

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        borderPane.setCenter(vBox);
        borderPane.setTop(gridPane);

        Label guestIdLabel = new Label("Guest ID");
        TextField guestIdTF = new TextField();

        Label nameLabel = new Label("Name");
        TextField nameTF = new TextField();

        Label phoneLabel = new Label("Phone");
        TextField phoneTF = new TextField();

        Label emailLabel = new Label("Email");
        TextField emailTF = new TextField();

        Button addBtn = new Button("Add");

        gridPane.add(guestIdLabel, 0, 0);
        gridPane.add(guestIdTF, 0, 1);

        gridPane.add(nameLabel, 1, 0);
        gridPane.add(nameTF, 1, 1);

        gridPane.add(phoneLabel, 2, 0);
        gridPane.add(phoneTF, 2, 1);

        gridPane.add(emailLabel, 3, 0);
        gridPane.add(emailTF, 3, 1);

        HBox hBox = new HBox();
        hBox.getChildren().add(addBtn);
        hBox.setPadding(new Insets(10, 0, 15, 0));
        hBox.setAlignment(Pos.TOP_RIGHT);
        gridPane.add(hBox, 0, 2, 4, 1);

        // columns (guest_id, name, phone, email)
        TableColumn<Guest, Integer> guest_id = new TableColumn<>("Guest ID");
        TableColumn<Guest, String> name = new TableColumn<>("Name");
        TableColumn<Guest, String> phone = new TableColumn<>("Phone");
        TableColumn<Guest, String> email = new TableColumn<>("Email");

        guest_id.setMinWidth(100);
        name.setMinWidth(160);
        phone.setMinWidth(160);
        email.setMinWidth(200);

        guest_id.setCellValueFactory(new PropertyValueFactory<>("guest_id"));
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        phone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        email.setCellValueFactory(new PropertyValueFactory<>("email"));

        tableView.getColumns().addAll(guest_id, name, phone, email);

        // default test rows
        tableView.getItems().add(new Guest(12, "Salim", "098238172", "email.com"));
        tableView.getItems().add(new Guest(13, "Marc", "2398468137", "me@email.com"));
        tableView.getItems().add(new Guest(14, "Vanda", "017621120810", "sasasasaz@gmail.com"));

        // add button action
        addBtn.setOnAction(event -> {
            try {
                int id = Integer.parseInt(guestIdTF.getText());
                String n = nameTF.getText();
                String p = phoneTF.getText();
                String e = emailTF.getText();

                tableView.getItems().add(new Guest(id, n, p, e));

                guestIdTF.clear();
                nameTF.clear();
                phoneTF.clear();
                emailTF.clear();
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Guest ID must be a number!", ButtonType.OK);
                alert.showAndWait();
            }
        });

        Scene scene = new Scene(borderPane, 800, 600);

        stage.setScene(scene);
        stage.setTitle("Database FX!");
        stage.show();
    }

    // Guest class
    public static class Guest {
        private final SimpleIntegerProperty guest_id;
        private final SimpleStringProperty name;
        private final SimpleStringProperty phone;
        private final SimpleStringProperty email;

        public Guest(int guest_id, String name, String phone, String email) {
            this.guest_id = new SimpleIntegerProperty(guest_id);
            this.name = new SimpleStringProperty(name);
            this.phone = new SimpleStringProperty(phone);
            this.email = new SimpleStringProperty(email);
        }

        public int getGuest_id() {
            return guest_id.get();
        }

        public String getName() {
            return name.get();
        }

        public String getPhone() {
            return phone.get();
        }

        public String getEmail() {
            return email.get();
        }
    }
}
