module com.example.tip {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.tip to javafx.fxml;
    exports com.example.tip;
}
