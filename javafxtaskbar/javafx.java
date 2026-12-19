import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FakeTaskbar extends Application {
 @Override
 public void start(Stage primaryStage) throws Exception {
 // Load the XAML file
 FXMLLoader loader = new FXMLLoader(getClass().getResource("fakeTaskbar.fx"));
 Scene scene = new Scene(loader.load());
 primaryStage.setTitle("Fake Microsoft Edge");
 primaryStage.show();
 }
}