import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.concurrent.Flow;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        FlowPane mainWindow = new FlowPane(Orientation.VERTICAL);

        //Configuring our horizontal layout with t3 horizontal boxes
        HBox row1 = new HBox();
        HBox row2 = new HBox();
        HBox row3 = new HBox();
        mainWindow.getChildren().addAll(row1, row2, row3);

        //These go inside row1
        VBox col1 = new VBox();
        VBox col2 = new VBox();
        row1.getChildren().addAll(col1, col2);

        //Inside of col1, our input information
        HBox nameRow = new HBox();
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField();
        nameRow.getChildren().addAll(nameLabel, nameField);
        HBox addressRow = new HBox();
        Label addressLbabel = new Label("Address:");
        TextField addressField = new TextField();
        addressRow.getChildren().addAll(addressLbabel, addressField);
        HBox provinceRow = new HBox();
        Label provinceLabel = new Label("Province:");
        TextField provinceField = new TextField();
        provinceRow.getChildren().addAll(provinceLabel, provinceField);
        HBox cityRow = new HBox();
        Label cityLabel = new Label("City:");
        TextField cityfield = new TextField();
        cityRow.getChildren().addAll(cityLabel, cityfield);
        HBox postalRow = new HBox();
        Label postalLabel = new Label("Postal Code:");
        TextField postalField = new TextField();
        postalRow.getChildren().addAll(postalLabel, postalField);
        HBox phoneRow = new HBox();
        Label phoneLabel = new Label("Phone Number:");
        TextField phoneField = new TextField();
        phoneRow.getChildren().addAll(phoneLabel, phoneField);
        HBox emailRow = new HBox();
        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailRow.getChildren().addAll(emailLabel, emailField);
        col1.getChildren().addAll(nameRow,addressRow,provinceRow,cityRow,postalRow,phoneRow,emailRow);

        //this goes in col2
        HBox majorRow = new HBox();
        ToggleGroup majorToggle = new ToggleGroup();
        RadioButton  csButton = new RadioButton("Computer Science");
        RadioButton bizButton = new RadioButton("Business");
        csButton.setToggleGroup(majorToggle);
        bizButton.setToggleGroup(majorToggle);
        csButton.setSelected(true);
        majorRow.getChildren().addAll(csButton, bizButton);

        HBox councilRow = new HBox();
        CheckBox councilCheck = new CheckBox("Student Council");
        HBox volunteerRow = new HBox();
        councilRow.getChildren().addAll(councilCheck);
        CheckBox volunteerCheck = new CheckBox("Volunteer Work");
        volunteerRow.getChildren().addAll(volunteerCheck);

        HBox comboRow = new HBox();
        Label boxDescription = new Label("Select Courses");
        String courses[] = {"Java Programming", "C# Programming", "Web Development" };
        ComboBox course_combo = new ComboBox(FXCollections.observableArrayList(courses));
        comboRow.getChildren().addAll(boxDescription, course_combo);

        //selection logic for the combo box
        ObservableList<String> selectedCourses = FXCollections.observableArrayList();
        course_combo.setOnAction((event -> {
            String selectedValue = course_combo.getValue().toString();
            if (!selectedCourses.contains(selectedValue)) {
                selectedCourses.add(selectedValue);
            }
        }));

        HBox listRow = new HBox();
        ListView<String> listView = new ListView<>(selectedCourses);
        listRow.getChildren().addAll(listView);

        //building our right column
        col2.getChildren().addAll(majorRow, councilRow, volunteerRow, comboRow, listRow);

        //Our middle row just contains a display button
        Button displayButton = new Button("Display");
        row2.getChildren().addAll(displayButton);

        TextArea displayArea = new TextArea();
        row3.getChildren().addAll(displayArea);

        //display button logic
        displayButton.setOnAction(e -> {
            displayArea.setText(
                    nameField.getText() + ", "
                            + addressField.getText() + " "
                            + cityfield.getText() + " "
                            + provinceField.getText() + " "
                            + postalField.getText() + ", #"
                            + phoneField.getText() + ", "
                            + emailField.getText() + "\n "
            );
            for (int i = 0; i < selectedCourses.size(); i++) {
                displayArea.appendText(selectedCourses.get(i) + "\n ");
            }
        });

        Scene scene = new Scene(mainWindow,0, 0);

        stage.setTitle("My javafx app");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
