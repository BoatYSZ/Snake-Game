package SnakeCode;

import javafx.scene.image.Image;

import java.util.LinkedList;

/**
 * Extends "Entity", this class use to define a snake.
 *
 * @Author Sizhou Yang
 * @since 21
 */
public class Snake extends Entity {
    private int speed_XY = 8;
    private int length;
    private LinkedList<SnakeBody> BodyList = new LinkedList<>();

    private boolean up = false;
    private boolean down =false;
    private boolean left = false;
    private boolean right = true;
    public Snake(int x, int y) {
        this.setX(x);
        this.setY(y);
        this.setLiving(true);
        SnakeBody newBody = new SnakeBody();
        newBody.setEntityIamge(ImageUtil.getImages().get("head_right"));
        newBody.updateSize();
        newBody.setX(x);
        newBody.setY(y);
        newBody.getEntityImageView().setLayoutX(x);
        newBody.getEntityImageView().setLayoutY(y);
        newBody.getEntityImageView().setId("mySnake1");
        newBody.getEntityImageView().setImage(newBody.getEntityIamge());
        this.setSpeed_XY(32);
        this.getBodyList().add(newBody);
        this.setLength(getBodyList().size());
        /*
         * Attention : ?
         */
        UpdateImageViewLocation();
        draw();
    }

    public Snake() {
    }



    public int getLength() {
        return length;
    }
    public int tailDirection(){
        setLength(getBodyList().size());
        if(getLength() == 1){
            if(isUp()){
                return 0; //0 means down
            } else if (isDown()) {
                return 1; //0 means up
            } else if (isLeft()) {
                return 2; //0 means right
            } else if (isRight()) {
                return 3; //0 means left
            }
        } else{
            int x_offset =  getBodyList().get(getLength() - 2).getX() - getBodyList().get(getLength() - 1).getX();
            int y_offset =  getBodyList().get(getLength() - 2).getY() - getBodyList().get(getLength() - 1).getY();
            if(y_offset < 0){
                return 0; //0 means down
            } else if (y_offset > 0) {
                return 1; //0 means up
            } else if (x_offset < 0) {
                return 2; //0 means right
            } else if (x_offset > 0) {
                return 3; //0 means left
            }
        }
        return 0;
    }

    public void extend(){
        setLength(getBodyList().size());
        SnakeBody newBody = new SnakeBody();
        int tailDirection = tailDirection();
        int x = getBodyList().get(getLength() - 1).getX();
        int y = getBodyList().get(getLength() - 1).getY();
        int width = getBodyList().get(getLength() - 1).getWidth();
        int height = getBodyList().get(getLength() - 1).getHeight();
        if(tailDirection == 0){
            newBody.setEntityIamge(ImageUtil.getImages().get("head_right"));
            newBody.updateSize();
            newBody.setX(x);
            newBody.setY(y + height);
        } else if (tailDirection == 1) {
            newBody.setEntityIamge(ImageUtil.getImages().get("head_right"));
            newBody.updateSize();
            newBody.setX(x);
            newBody.setY(y - newBody.getHeight());
        } else if (tailDirection == 2) {
            newBody.setEntityIamge(ImageUtil.getImages().get("head_right"));
            newBody.updateSize();
            newBody.setX(x + width);
            newBody.setY(y);
        } else if (tailDirection == 3) {
            newBody.setEntityIamge(ImageUtil.getImages().get("head_right"));
            newBody.updateSize();
            newBody.setX(x - newBody.getWidth());
            newBody.setY(y);
        }
        newBody.getEntityImageView().setId("Body"+ getLength());
        getBodyList().add(newBody);
        setLength(getBodyList().size());
    }
    /**Move all the snake bodies in bodyList.
     *
     * @Author Sizhou Yang-modified
     */
    public void move() {
        setLength(getBodyList().size());
        int i = getLength() - 1;
        for(;i >= 1; i = i - 1){
            getBodyList().get(i).setX(getBodyList().get(i - 1).getX());
            getBodyList().get(i).setY(getBodyList().get(i - 1).getY());
        }
        if (isUp()) {
            getBodyList().get(0).setY(getBodyList().get(0).getY() - getSpeed_XY());
        } else if (isDown()) {
            getBodyList().get(0).setY(getBodyList().get(0).getY() + getSpeed_XY());
        } else if (isLeft()) {
            getBodyList().get(0).setX(getBodyList().get(0).getX() - getSpeed_XY());
        } else if (isRight()) {
            getBodyList().get(0).setX(getBodyList().get(0).getX() + getSpeed_XY());
        }
    }
    /**Draw the whole body according to position distributions of each snake bodies.
     *
     * @Author Sizhou Yang-modified
     */
    public void drawBody() {
        setLength(getBodyList().size());
        if(getLength() >= 3) {
            for (int i = getLength() - 2; i >= 1 ; i = i - 1) {
                int prev_offset_x, prev_offset_y, next_offset_x, next_offset_y;
                Boolean up = false, down = false, left = false, right = false;
                SnakeBody previous = getBodyList().get(i-1), next = getBodyList().get(i+1), current = getBodyList().get(i);
                prev_offset_x = previous.getX() - current.getX();
                prev_offset_y = previous.getY() - current.getY();
                next_offset_x = next.getX() - current.getX();
                next_offset_y = next.getY() - current.getY();
                if(prev_offset_x > 0 || next_offset_x > 0){
                    right = true;
                }
                if(prev_offset_x < 0 || next_offset_x < 0){
                    left = true;
                }
                if(prev_offset_y > 0 || next_offset_y > 0){
                    down = true;
                }
                if(prev_offset_y < 0 || next_offset_y < 0){
                    up = true;
                }
                getBodyList().get(i).getEntityImageView().setLayoutX(getBodyList().get(i).getX());
                getBodyList().get(i).getEntityImageView().setLayoutY(getBodyList().get(i).getY());
                if(right && up){
                    getBodyList().get(i).getEntityImageView().setImage(ImageUtil.getImages().get("body_right_up"));
                } else if (right && down) {
                    getBodyList().get(i).getEntityImageView().setImage(ImageUtil.getImages().get("body_right_down"));
                } else if (left && up) {
                    getBodyList().get(i).getEntityImageView().setImage(ImageUtil.getImages().get("body_left_up"));
                } else if (left && down) {
                    getBodyList().get(i).getEntityImageView().setImage(ImageUtil.getImages().get("body_left_down"));
                } else if (left && right) {
                    getBodyList().get(i).getEntityImageView().setImage(ImageUtil.getImages().get("body_left_right"));
                } else if (up && down) {
                    getBodyList().get(i).getEntityImageView().setImage(ImageUtil.getImages().get("body_up_down"));
                }
            }
        }
        if(getLength() >= 2) {
            getBodyList().get(getLength() - 1).getEntityImageView().setLayoutX(getBodyList().get(getLength() - 1).getX());
            getBodyList().get(getLength() - 1).getEntityImageView().setLayoutY(getBodyList().get(getLength() - 1).getY());
            if (tailDirection() == 0) {
                getBodyList().get(getLength() - 1).getEntityImageView().setImage(ImageUtil.getImages().get("tail_up"));
            } else if (tailDirection() == 1) {
                getBodyList().get(getLength() - 1).getEntityImageView().setImage(ImageUtil.getImages().get("tail_down"));
            } else if (tailDirection() == 2) {
                getBodyList().get(getLength() - 1).getEntityImageView().setImage(ImageUtil.getImages().get("tail_left"));
            } else if (tailDirection() == 3) {
                getBodyList().get(getLength() - 1).getEntityImageView().setImage(ImageUtil.getImages().get("tail_right"));
            }
        }
        getBodyList().get(0).getEntityImageView().setLayoutX(getBodyList().get(0).getX());
        getBodyList().get(0).getEntityImageView().setLayoutY(getBodyList().get(0).getY());
        if(isUp()){
            getBodyList().get(0).getEntityImageView().setImage(ImageUtil.getImages().get("head_up"));
        } else if (isDown()) {
            getBodyList().get(0).getEntityImageView().setImage(ImageUtil.getImages().get("head_down"));
        } else if (isRight()) {
            getBodyList().get(0).getEntityImageView().setImage(ImageUtil.getImages().get("head_right"));
        } else if (isLeft()) {
            getBodyList().get(0).getEntityImageView().setImage(ImageUtil.getImages().get("head_left"));
        }
    }
    /**Check if any body was hurt by another entity from the "from"th position, and return the index.
     *
     * @Author Sizhou Yang-modified
     */
    public int eaten(Entity entity, int from){
        for (int i = 0 + from; i <= getBodyList().size() - 1; i = i + 1) {
            SnakeBody body = getBodyList().get(i);
            if(body.eaten(entity)){
                return i;
            }
        }
        return -1;
    }

    public int getSpeed_XY() {
        return speed_XY;
    }

    public void setSpeed_XY(int speed_XY) {
        this.speed_XY = speed_XY;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public LinkedList<SnakeBody> getBodyList() {
        return BodyList;
    }

    public void setBodyList(LinkedList<SnakeBody> bodyList) {
        BodyList = bodyList;
    }

    public boolean isUp() {
        return up;
    }

    public void setUp(boolean up) {
        this.up = up;
    }

    public boolean isDown() {
        return down;
    }

    public void setDown(boolean down) {
        this.down = down;
    }

    public boolean isLeft() {
        return left;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public boolean isRight() {
        return right;
    }

    public void setRight(boolean right) {
        this.right = right;
    }
}
