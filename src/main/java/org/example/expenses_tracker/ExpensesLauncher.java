package org.example.expenses_tracker;

import javafx.application.Application;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.expenses_tracker.models.Expenses;

import java.io.IOException;

public class ExpensesLauncher extends Application {

    private final ObservableList<Expenses> tableItems = FXCollections.observableArrayList(Expenses.generateList());

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        Group root = new Group();
        Scene scene = new Scene(root, 600, 600);
        stage.setTitle("Welcome!");
        stage.setScene(scene);

        BorderPane wireframe = new BorderPane();
        TableView<Expenses> table = createTable();

        HBox topMenu = createContent();

        wireframe.setCenter(table);
        wireframe.setTop(topMenu);
        wireframe.setPadding(new Insets(10, 10,10,10));
        root.getChildren().addAll(wireframe);
        stage.show();
    }

    public HBox createContent() {
        HBox hbox = new HBox();
        hbox.getChildren().addAll(createAddTextField() , createRemove());
        hbox.setPadding(new Insets(0, 10, 10, 0));
        return hbox;
    }

    public TableView<Expenses> createTable() {
        TableView<Expenses> table =  new TableView<>();

        TableColumn<Expenses, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getId()));

        TableColumn<Expenses, Double> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getPrice()));

        TableColumn<Expenses, String> categoryCol = new TableColumn<>("Category");
        categoryCol.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getCategory()));

        TableColumn<Expenses, String> descriptionCol = new TableColumn<>("Description");
        descriptionCol.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getDescription()));

        table.setEditable(true);

        table.setItems(tableItems);

        table.getColumns().addAll(idCol, priceCol, categoryCol, descriptionCol);
        return table;
    }

    public Node createAddTextField() {
        TextField fId = new TextField();
        fId.setPromptText("ID");

        TextField fPr = new TextField();
        fPr.setPromptText("Price");

        TextField fCat = new TextField();
        fCat.setPromptText("Category");

        TextField fDesc = new TextField();
        fDesc.setPromptText("Description");

        VBox vAddFields = new VBox(fId, fPr, fCat, fDesc,
                createAddBtn(fId, fPr, fCat, fDesc));
        vAddFields.setSpacing(5);
        vAddFields.setPadding(new Insets(5));

        return vAddFields;
    }

    public Button createAddBtn(TextField fId, TextField fPr, TextField fCat, TextField fDesc) {
        Button addBtn = new Button("Add");

        // Handle add event
        addBtn.setOnAction(e -> {
            String idStr = fId.getText().trim();
            String priceStr = fPr.getText().trim();
            String category = fCat.getText().trim();
            String desc = fDesc.getText().trim();

            if(idStr.isEmpty() || priceStr.isEmpty() || category.isEmpty()) {
                return;
            }

            try {
                int id = Integer.parseInt(idStr);
                double price = Double.parseDouble(priceStr);
                tableItems.add(new Expenses(id, price, category, desc));

                fId.clear();
                fPr.clear();
                fCat.clear();
                fDesc.clear();
            } catch (NumberFormatException ex) {
                System.out.printf("Invalid values: %s", ex.getMessage());
            }

        });

        return addBtn;
    }

    public Node createRemove() {
        TextField tRId = new TextField();
        tRId.setPromptText("ID");

        VBox vRemove = new VBox(tRId,createRemoveBtn(tRId));
        vRemove.setPadding(new Insets(5));
        vRemove.setSpacing(5);

        return vRemove;
    }

    public Button createRemoveBtn(TextField tRId) {
        Button removeBtn = new Button("Remove");

        removeBtn.setOnAction(e -> {
            String idStr = tRId.getText().trim();

            if (idStr.isEmpty()) {
                return;
            }

            try {
                int id = Integer.parseInt(idStr);
                tableItems.remove(id);
            } catch (NumberFormatException ex) {
                System.out.printf("Invalid id value: %s", ex.getMessage());
            }
        });

        return removeBtn;
    }
}
