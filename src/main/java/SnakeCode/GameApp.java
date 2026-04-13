package SnakeCode;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**The entrance of the game, run this class to play.
 * 
 * @Project Snake
 * @Description Spilaðu leikinn
 * @Author Sigurður Sigurðardóttir, Sizhou Yang-modified
 * @since 21
 */

public class GameApp extends Application
{
	private static Stage mainStage;
	private static String currentPlayer = "";
	private static Scene scene;
	private static int highestScore = 0;
	private static String highestPlayer = "";
	private static int colorThemeType = 0;

	public static void main(String[] args) {
		launch();
	}

	@Override
	public void start(Stage stage) throws IOException {
		setMainStage(stage);
		FXMLLoader fxmlLoader=new FXMLLoader();
		fxmlLoader.setLocation(GameApp.class.getResource("Options.fxml"));
		Parent root=fxmlLoader.load();
		setScene(new Scene(root));
		mainStage.getIcons().add(ImageUtil.getImages().get("icon"));
		getMainStage().setScene(getScene());
		getMainStage().setTitle("Snake");
		getMainStage().show();
	}

	static void GFsetRoot(String fxml) throws IOException {
		getScene().setRoot(loadFXML(fxml));
	}

	static Parent loadFXML(String fxml) throws IOException {
		FXMLLoader fxmlLoader = new FXMLLoader(GameApp.class.getResource(fxml));
		return fxmlLoader.load();
	}
	public static Stage getMainStage() {
		return mainStage;
	}

	public static void setMainStage(Stage mainStage) {
		GameApp.mainStage = mainStage;
	}

	public static String getCurrentPlayer() {
		return currentPlayer;
	}

	public static void setCurrentPlayer(String currentPlayer) {
		GameApp.currentPlayer = currentPlayer;
	}

	public static Scene getScene() {
		return scene;
	}

	public static void setScene(Scene scene) {
		GameApp.scene = scene;
	}

	public static int getHighestScore() {
		return highestScore;
	}

	public static void setHighestScore(int highestScore) {
		GameApp.highestScore = highestScore;
	}

	public static String getHighestPlayer() {
		return highestPlayer;
	}

	public static void setHighestPlayer(String highestPlayer) {
		GameApp.highestPlayer = highestPlayer;
	}

	public int getColorThemeType() {
		return colorThemeType;
	}

	public static void setColorThemeType(int colorThemeType) {
		GameApp.colorThemeType = colorThemeType;
	}
}
