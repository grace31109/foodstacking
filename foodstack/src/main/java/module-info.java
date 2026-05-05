module foodstacking {
    requires transitive javafx.controls;
    requires javafx.media;
    requires javafx.fxml;

    opens foodstacking to javafx.graphics, javafx.fxml;
    
    exports foodstacking;
}