module example{
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires jlayer;


    opens SnakeCode to javafx.fxml;
    exports SnakeCode;
}