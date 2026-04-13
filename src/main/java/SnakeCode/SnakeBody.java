package SnakeCode;

/**
 * Extends "Entity", this class use to define a snake body node,
 * each instance of "Snake" class has a linkedlist to store a list of its body node.
 *
 * @Author Sizhou Yang
 * @since 21
 */
public class SnakeBody extends Entity {
    public SnakeBody(){
        this.setEntityIamge(ImageUtil.getImages().get("head_right"));
        setWidth((int) getEntityIamge().getWidth());
        setHeight((int) getEntityIamge().getHeight());
        UpdateImageViewLocation();
        draw();
    }
    public SnakeBody(int x, int y){
        this.setEntityIamge(ImageUtil.getImages().get("head_right"));
        setWidth((int) getEntityIamge().getWidth());
        setHeight((int) getEntityIamge().getHeight());
        this.setX(x);
        this.setY(y);
        UpdateImageViewLocation();
        draw();
    }
}