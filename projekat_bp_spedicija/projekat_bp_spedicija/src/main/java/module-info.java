module com.example.projekat_bp_spedicija {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.projekat_bp_spedicija to javafx.fxml;
    exports com.example.projekat_bp_spedicija;
    opens com.example.model to javafx.base;
}