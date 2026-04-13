package SnakeCode;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;

import java.io.IOException;
/**
 *Is a JavaFX controller, Control the StartMenu.
 *
 * @Author Sizhou Yang
 * @since 21
 */
public class StartMenu_Controller {
    private int selectedLevel = 0;
    @FXML
    private TextArea Name;
    @FXML
    private Label Score_Record, Player, GameTitle;
    @FXML
    private Button Exit;
    @FXML
    private ImageView LevelImage;
    @FXML
    public void initialize(){
        Name.setText(GameApp.getCurrentPlayer());
        Score_Record.setText(String.valueOf("Score Record: " + GameApp.getHighestScore()));
        Player.setText("Best Player: " + GameApp.getCurrentPlayer());
    }
    @FXML
    public void OnStart() throws IOException {
        GameApp.setCurrentPlayer(Name.getText());
        GameApp.getScene().setRoot(GameApp.loadFXML("Level"+ (selectedLevel + 1) + ".fxml"));
    }
    @FXML
    public void OnExit() throws IOException {
        GameApp.getMainStage().close();
        System.exit(1);
    }

    @FXML
    public void OnLastLevel() throws IOException {
        selectedLevel = (selectedLevel + 2) % 3;
        LevelImage.setImage(ImageUtil.getImages().get("small-background" + (selectedLevel + 1)));
    }

    @FXML
    public void OnNextLevel() throws IOException {
        selectedLevel = (selectedLevel + 1) % 3;
        LevelImage.setImage(ImageUtil.getImages().get("small-background" + (selectedLevel + 1)));
    }
}
