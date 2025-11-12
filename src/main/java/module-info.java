module com.universidad.tetris {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires com.almasb.fxgl.all;

    opens com.universidad.tetris to javafx.fxml;
    exports com.universidad.tetris;
}