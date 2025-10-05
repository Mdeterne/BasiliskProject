module com.mateo.basiliskServer{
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
    exports com.mateo.basiliskServer;
    
    // Ouvre les packages contenant des contrôleurs FXML
    opens com.mateo.basiliskServer to javafx.fxml;
}