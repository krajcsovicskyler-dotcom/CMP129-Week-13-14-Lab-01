import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class ShapesMediaApp extends Application{
    @Override
    public void start(Stage PrimaryStage){
        Circle circle = new Circle(60);
        Glow glow = new Glow(0.8);
        circle.setFill(Color.RED);
        circle.setEffect(glow);
        Rectangle rectangle = new Rectangle(140, 80);
        rectangle.setFill(Color.BLUE);
        Polygon triangle = new Polygon(
            0.0, 100.0,
            50.0, 0.0,
            100.0, 100.0
        );
    }

    public static void main(String[] args){
        launch(args);
    }
    
}
