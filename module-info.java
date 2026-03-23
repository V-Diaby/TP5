module example.tp5jfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens example.tp5jfx to javafx.fxml;
    exports example.tp5jfx;
}