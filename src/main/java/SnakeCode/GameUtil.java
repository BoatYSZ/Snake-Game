package SnakeCode;

import javafx.scene.image.Image;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * Contains getImage() to access images resources.
 *
 * @Author Sizhou Yang-modified
 * @since 21
 */
public class GameUtil
{
	public static Image getImage(String imagePath)
	{
		FileInputStream inputstream;
		try {
			inputstream = new FileInputStream("src/main/resources/"+imagePath);
		} catch (FileNotFoundException e) {
			throw new RuntimeException(e);
		}
		Image image = new Image(inputstream);
		return image;
	}
}
