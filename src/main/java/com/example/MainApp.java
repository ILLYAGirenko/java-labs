package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX window for adding phones, viewing the short list and searching by UUID.
 */
public class MainApp extends Application {
    private static final String FILE_NAME = "input.txt";

    private Store store = new Store("Phone Store");
    private ComboBox<String> typeBox = new ComboBox<>();
    private TextField brandField = new TextField();
    private TextField modelField = new TextField();
    private TextField memoryField = new TextField();
    private TextField priceField = new TextField();
    private ComboBox<Color> colorBox = new ComboBox<>();
    private TextField yearField = new TextField();
    private TextField osField = new TextField();
    private TextField buttonsField = new TextField();
    private TextField refreshField = new TextField();
    private TextField ipField = new TextField();
    private TextField quantityField = new TextField();
    private Label addMessage = new Label();
    private ListView<String> listView = new ListView<>();
    private TextField uuidField = new TextField();
    private Label searchMessage = new Label();
    private TextArea resultArea = new TextArea();

    /** Starts the JavaFX application. */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Builds the window and shows it. Phones are loaded from the file,
     * but the window does not save them back.
     *
     * @param stage main window
     */
    @Override
    public void start(Stage stage) {
        PhoneFileManager.load(store, FILE_NAME);

        typeBox.getItems().addAll("Basic phone", "Smartphone", "Keypad phone", "Gaming phone", "Rugged phone");
        typeBox.setValue("Basic phone");
        colorBox.getItems().addAll(Color.values());
        colorBox.setValue(Color.BLACK);
        quantityField.setText("1");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        addRow(form, 0, "Type", typeBox);
        addRow(form, 1, "Brand", brandField);
        addRow(form, 2, "Model", modelField);
        addRow(form, 3, "Memory (GB)", memoryField);
        addRow(form, 4, "Price", priceField);
        addRow(form, 5, "Color", colorBox);
        addRow(form, 6, "Year", yearField);
        addRow(form, 7, "OS (smartphone, gaming)", osField);
        addRow(form, 8, "Buttons (keypad, rugged)", buttonsField);
        addRow(form, 9, "Refresh rate (gaming)", refreshField);
        addRow(form, 10, "IP rating (rugged)", ipField);
        addRow(form, 11, "Quantity", quantityField);

        Button addButton = new Button("Add");
        addButton.setOnAction(e -> addPhone());
        Button findButton = new Button("Find");
        findButton.setOnAction(e -> findByUuid());

        listView.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null) {
                uuidField.setText(newValue.substring(newValue.indexOf("UUID: ") + 6));
            }
        });
        listView.setPrefWidth(560);
        listView.setPrefHeight(260);
        resultArea.setEditable(false);
        resultArea.setWrapText(true);
        resultArea.setPrefRowCount(6);

        VBox left = new VBox(10, new Label("Add phone"), form, addButton, addMessage);
        VBox right = new VBox(10, new Label("All phones"), listView, new Label("Search by UUID"),
                uuidField, findButton, searchMessage, new Label("Full information"), resultArea);
        HBox root = new HBox(20, left, right);
        root.setPadding(new Insets(15));

        refreshList();
        stage.setTitle("Phone Manager - Practical work 16");
        stage.setScene(new Scene(root, 1000, 680));
        stage.show();
    }

    /** Adds a label and a control to one row of the form. */
    private void addRow(GridPane grid, int row, String text, Node control) {
        grid.add(new Label(text), 0, row);
        grid.add(control, 1, row);
    }

    /** Returns the text of the field without spaces at the ends. */
    private String read(TextField field) {
        return field.getText().trim();
    }

    /** Creates a phone from the form fields and adds it to the store. */
    private void addPhone() {
        try {
            String type = typeBox.getValue();
            String brand = read(brandField);
            String model = read(modelField);
            int memory = Integer.parseInt(read(memoryField));
            double price = Double.parseDouble(read(priceField));
            Color color = colorBox.getValue();
            int year = Integer.parseInt(read(yearField));

            Phone phone;
            if (type.equals("Smartphone")) {
                phone = new SmartPhone(brand, model, memory, price, color, year, read(osField));
            } else if (type.equals("Keypad phone")) {
                int buttons = Integer.parseInt(read(buttonsField));
                phone = new KeypadPhone(brand, model, memory, price, color, year, buttons);
            } else if (type.equals("Gaming phone")) {
                int refresh = Integer.parseInt(read(refreshField));
                phone = new GamingPhone(brand, model, memory, price, color, year, read(osField), refresh);
            } else if (type.equals("Rugged phone")) {
                int buttons = Integer.parseInt(read(buttonsField));
                phone = new RuggedPhone(brand, model, memory, price, color, year, buttons, read(ipField));
            } else {
                phone = new BasicPhone(brand, model, memory, price, color, year);
            }

            int quantity = Integer.parseInt(read(quantityField));
            if (store.addNewPhone(phone, quantity)) {
                addMessage.setText("Phone added, UUID: " + phone.getUuid());
            } else {
                addMessage.setText("Phone already exists, quantity updated");
            }
            refreshList();
        } catch (NumberFormatException e) {
            addMessage.setText("Error: a number was expected");
        } catch (IllegalArgumentException e) {
            addMessage.setText("Error: " + e.getMessage());
        }
    }

    /** Shows all phones in the short format: type, brand, model and UUID. */
    private void refreshList() {
        listView.getItems().clear();
        for (StoreItem item : store.getItems()) {
            Phone phone = item.getPhone();
            listView.getItems().add(phone.getClass().getSimpleName() + ": " + phone.getBrand() + " "
                    + phone.getModel() + " | UUID: " + phone.getUuid());
        }
    }

    /** Finds a phone by the UUID from the field and shows its full information. */
    private void findByUuid() {
        resultArea.clear();
        searchMessage.setText("");
        try {
            StoreItem item = store.findByUuid(read(uuidField));
            if (item == null) {
                searchMessage.setText("Not found");
            } else {
                resultArea.setText(item.toString());
            }
        } catch (IllegalArgumentException e) {
            searchMessage.setText("Error: " + e.getMessage());
        }
    }
}