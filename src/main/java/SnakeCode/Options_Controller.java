package SnakeCode;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;

import java.io.IOException;
import java.util.List;

/**
 *Is a JavaFX controller, Control the Option UI.
 *
 * @Author Sizhou Yang
 * @since 21
 */
public class Options_Controller {
    private int selectedColour = 0;
    private int selectedMusic = 0;
    private String[] musicPlayList = new String[]{"Heaven","Let's Go!"};
    private String[] colourList = new String[]{"Default","Dark","Green"};
    private String musicName = musicPlayList[0];
    @FXML
    private Label label1, label2, GameTitle;
    @FXML
    private Button Exit, OK, Music, Colour;

    @FXML
    public void initialize(){

    }
    @FXML
    public void OnOK() throws IOException {
        MusicPlayer.getMusicPlay("src/main/resources/" + musicName + ".mp3");
        GameApp.getScene().setRoot(GameApp.loadFXML("StartMenu.fxml"));
    }
    @FXML
    public void OnExit() throws IOException {
        GameApp.getMainStage().close();
        System.exit(1);
    }

    @FXML
    public void OnMusic() throws IOException {
        selectedMusic = (selectedMusic + 1) % musicPlayList.length;
        musicName = musicPlayList[selectedMusic];
        Music.setText(musicName);
    }

    @FXML
    public void OnColour() throws IOException {
        selectedMusic = (selectedMusic + 1) % colourList.length;
        Colour.setText(colourList[selectedMusic]);
        GameApp.setColorThemeType(selectedColour);
        if(selectedMusic == 0){
            if (GameApp.getScene().getStylesheets().size() != 0) {
                GameApp.getScene().getStylesheets().removeLast();
            }
                GameApp.getScene().getStylesheets().add("StyleDefalt.css");

        } else if (selectedMusic == 1) {
            if (GameApp.getScene().getStylesheets().size() != 0) {
                GameApp.getScene().getStylesheets().removeLast();
            }
            GameApp.getScene().getStylesheets().add("StyleDark.css");
        }
        else if (selectedMusic == 2) {
            if (GameApp.getScene().getStylesheets().size() != 0) {
                GameApp.getScene().getStylesheets().removeLast();
            }
            GameApp.getScene().getStylesheets().add("StyleGreen.css");
        }
    }
}
