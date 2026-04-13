package SnakeCode;

import javafx.scene.image.ImageView;



/**
 * Extends "Entity", this class use to define a brick.
 *
 * @Author Sizhou Yang
 * @since 21
 */
public class Brick extends Entity {
    private static int leastSize = 32;
    public Brick()	{
    }

    public Brick(int x, int y, ImageView newWall){
        this.setEntityImageView(newWall);
        this.setEntityIamge(newWall.getImage());
        setWidth((int) getEntityIamge().getWidth());
        setHeight((int) getEntityIamge().getHeight());
        this.setX(x);
        this.setY(y);
        UpdateImageViewLocation();
        draw();
    }
    public Brick(int x, int y, int number){
        this.getEntityImageView().setId("brick"+number);
        this.setEntityIamge(ImageUtil.getImages().get("brick"));
        setWidth((int) getEntityIamge().getWidth());
        setHeight((int) getEntityIamge().getHeight());
        this.setX(x);
        this.setY(y);
        UpdateImageViewLocation();
        draw();
    }
    public Brick(int x, int y){
        this.setEntityIamge(ImageUtil.getImages().get("brick"));
        setWidth((int) getEntityIamge().getWidth());
        setHeight((int) getEntityIamge().getHeight());
        this.setX(x);
        this.setY(y);
        UpdateImageViewLocation();
        draw();
    }

    public static int getLeastSize() {
        return leastSize;
    }
}
