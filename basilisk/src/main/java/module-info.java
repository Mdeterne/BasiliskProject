module com.mateo.projectBasilisk{
    // Modules JavaFX requis
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    
    // Modules Java standards (si nécessaire)
    //requires java.sql;
    //requires java.logging;
    
    // Bibliothèques externes (si vous en avez)
    // requires org.json;
    
    // Expose vos packages principaux
    exports com.mateo.projectBasilisk;
    exports com.mateo.projectBasilisk.model;
    exports com.mateo.projectBasilisk.controller;
    
    // Ouvre les packages contenant des contrôleurs FXML
    opens com.mateo.projectBasilisk.controller to javafx.fxml;
    opens com.mateo.projectBasilisk to javafx.fxml;
}