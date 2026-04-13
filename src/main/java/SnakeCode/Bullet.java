package SnakeCode;


/**
 * Extends "Entity", this class use to define a bullet.
 *
 * @Author Sizhou Yang
 * @since 21
 */
public class Bullet extends Entity {
    private int speed = 8;
    private int frameLast =8;
    private static Boolean living = true;
    private static Boolean up = false;
    private static Boolean down =false;
    private static Boolean left =false;
    private static Boolean right =false;

    public Bullet(int x, int y){
        this.getEntityImageView().setId("bullet");
        this.setEntityIamge(ImageUtil.getImages().get("bullet"));
        setWidth((int) getEntityIamge().getWidth());
        setHeight((int) getEntityIamge().getHeight());
        this.setX(x);
        this.setY(y);
        UpdateImageViewLocation();
        draw();
    }

    public void move(){
        if(getUp()){
            setY(getY() - getSpeed());
        }else if (getDown()) {
            setY(getY() + getSpeed());
        }else if (getLeft()) {
            setX(getX() - getSpeed());
        }else if (getRight()) {
            setX(getX() + getSpeed());
        }
        UpdateImageViewLocation();
    }

    public static Boolean getLiving() {
        return living;
    }

    public static void setLiving(Boolean living) {
        Bullet.living = living;
    }

    public static Boolean getUp() {
        return up;
    }

    public static void setUp(Boolean up) {
        Bullet.up = up;
    }

    public static Boolean getDown() {
        return down;
    }

    public static void setDown(Boolean down) {
        Bullet.down = down;
    }

    public static Boolean getLeft() {
        return left;
    }

    public static void setLeft(Boolean left) {
        Bullet.left = left;
    }

    public static Boolean getRight() {
        return right;
    }

    public static void setRight(Boolean right) {
        Bullet.right = right;
    }
    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getFrameLast() {
        return frameLast;
    }

    public void setFrameLast(int frameLast) {
        this.frameLast = frameLast;
    }
}
