package SnakeCode;

import javafx.scene.image.Image;
import java.util.HashMap;
import java.util.Map;
/**Contains a map, which able programmer use a short and meanful name as a key,
 * to get its corresponding resources.
 *
 * @Author Sizhou Yang-modified
 * @since 21
 */
public class ImageUtil
{
	private static Map<String, Image> images = new HashMap<>();

	static
	{
		// snake bodies.
		images.put("body_left_down", GameUtil.getImage("Body/body_left_down.png"));
		images.put("body_left_right", GameUtil.getImage("Body/body_left_right.png"));
		images.put("body_left_up", GameUtil.getImage("Body/body_left_up.png"));
		images.put("body_right_down", GameUtil.getImage("Body/body_right_down.png"));
		images.put("body_right_up", GameUtil.getImage("Body/body_right_up.png"));
		images.put("body_up_down", GameUtil.getImage("Body/body_up_down.png"));
		images.put("head_down", GameUtil.getImage("Body/head_down.png"));
		images.put("head_left", GameUtil.getImage("Body/head_left.png"));
		images.put("head_right", GameUtil.getImage("Body/head_right.png"));
		images.put("head_up", GameUtil.getImage("Body/head_up.png"));
		images.put("tail_down", GameUtil.getImage("Body/tail_down.png"));
		images.put("tail_left", GameUtil.getImage("Body/tail_left.png"));
		images.put("tail_right", GameUtil.getImage("Body/tail_right.png"));
		images.put("tail_up", GameUtil.getImage("Body/tail_up.png"));
		// Food, brick, and bullet.
		images.put("0", GameUtil.getImage("food/food-kiwi.png"));
		images.put("1", GameUtil.getImage("food/food-lemon.png"));
		images.put("2", GameUtil.getImage("food/food-litchi.png"));
		images.put("3", GameUtil.getImage("food/food-mango.png"));
		images.put("4", GameUtil.getImage("food/food-apple.png"));
		images.put("5", GameUtil.getImage("food/food-banana.png"));
		images.put("6", GameUtil.getImage("food/food-blueberry.png"));
		images.put("7", GameUtil.getImage("food/food-cherry.png"));
		images.put("8", GameUtil.getImage("food/food-durian.png"));
		images.put("9", GameUtil.getImage("food/food-grape.png"));
		images.put("10", GameUtil.getImage("food/food-grapefruit.png"));
		images.put("11", GameUtil.getImage("food/food-peach.png"));
		images.put("12", GameUtil.getImage("food/food-pear.png"));
		images.put("13", GameUtil.getImage("food/food-orange.png"));
		images.put("14", GameUtil.getImage("food/food-pineapple.png"));
		images.put("15", GameUtil.getImage("food/food-strawberry.png"));
		images.put("16", GameUtil.getImage("food/food-watermelon.png"));
		images.put("17", GameUtil.getImage("food/food-pitaya.png"));
		images.put("brick", GameUtil.getImage("Body/brick.png"));
		images.put("bullet", GameUtil.getImage("Body/bullet.png"));

		//UI images.
		images.put("small-background1", GameUtil.getImage("small-background1.png"));
		images.put("small-background2", GameUtil.getImage("small-background2.png"));
		images.put("small-background3", GameUtil.getImage("small-background3.png"));
		images.put("icon", GameUtil.getImage("snake-logo.png"));
	}

	public static Map<String, Image> getImages() {
		return images;
	}
}
