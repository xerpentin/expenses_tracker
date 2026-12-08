module org.example.expenses_tracker {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires static lombok;

    opens org.example.expenses_tracker to javafx.fxml;
    exports org.example.expenses_tracker;
}