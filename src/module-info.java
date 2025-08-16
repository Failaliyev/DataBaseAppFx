module DataBaseFX {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.logging;

    // JavaFX runtime üçün lazımdır
    exports app.fx;
    opens app.fx to javafx.base, javafx.controls, javafx.fxml;
}
