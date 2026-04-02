module org.example.lab5_studentmanager {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.lab5_studentmanager to javafx.fxml;
    exports org.example.lab5_studentmanager;
}