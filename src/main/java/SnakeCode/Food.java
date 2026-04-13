package SnakeCode;

import java.util.Random;
/**
 * Extends "Entity", this class use to define a food.
 *
 * @Author Sizhou Yang
 * @since 21
 */
public class Food extends Entity
{
	private static final long serialVersionUID = -3641221053272056036L;
	private int foodNumber;
	public Food(int min_x, int min_y, int max_x, int max_y){
		this.setLiving(true);
		this.getEntityImageView().setId("food");
		foodNumber = new Random().nextInt(17);
		this.setEntityIamge(ImageUtil.getImages().get(String.valueOf(foodNumber)));
		updateSize();

		this.setX(min_x + ((int) (Math.random() * (max_x - getWidth() - min_x))) / getWidth() * getWidth());
		this.setY(min_y + ((int) (Math.random() * (max_y - getWidth() - min_y))) / getWidth() * getWidth());

		UpdateImageViewLocation();
		draw();
	}

	public int getFoodNumber() {
		return foodNumber;
	}

	public void setFoodNumber(int foodNumber) {
		this.foodNumber = foodNumber;
	}
}
