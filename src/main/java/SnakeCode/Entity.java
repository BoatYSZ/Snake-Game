package SnakeCode;



/**
 * "SnakeObject" was split from its parent class "MyFrame", and renamed as "Entity".
 *
 * @Author Sizhou Yang-modified
 * @since 21
 */
public class Entity
{
    private boolean living = true;
    private javafx.scene.image.Image entityIamge;
    private javafx.scene.image.ImageView entityImageView = new javafx.scene.image.ImageView();
    private int x;
    private int y;
    private int width;
    private int height;
    /**
     *Set the entityIamge to be entityImageView's image.
     * @since 21
     */
    public void draw()
    {
        this.getEntityImageView().setImage(getEntityIamge());
    }
    /**
     *Make the width and height equal to the entityIamge's width and height.
     * @since 21
     */
    public void updateSize(){
        setWidth((int) getEntityIamge().getWidth());
        setHeight((int) getEntityIamge().getHeight());
    }
    /**
     *Make the x and y of entityImageView equal to the x and y of this entity.
     * @since 21
     */
    public void UpdateImageViewLocation(){
        getEntityImageView().setLayoutX(getX());
        getEntityImageView().setLayoutY(getY());
    }
    /**
     *Check if this entity is out of a game's bounds.
     * @since 21
     */
    public static boolean outOfBounds(Entity entity, SingleGame game) {
        boolean xOut = (entity.getX() < game.getMin_x() + 32 || entity.getX() + entity.getWidth() > game.getMax_x() - 32);
        boolean yOut = (entity.getY() < game.getMin_y() + 32|| entity.getY() + entity.getHeight() > game.getMax_y() - 32);
        return (xOut || yOut);
    }
    /**
     *Check if this entity is overlapped with another entity.
     * @since 21
     */
    public boolean eaten(Entity entity){
        int headx1 = entity.getX(),
                heady1 = entity.getY(),
                headx2 = entity.getWidth() + headx1,
                heady2 = entity.getHeight() + heady1;
        if (overLap(getX(), getY(), getX() + getWidth(), getY() + getHeight(), headx1, heady1, headx2, heady2)){
            return true;
        }
        return  false;
    }
    /**Is auxiliary method for eaten().
     * Use 8 integer to express 2 rectangles,
     *ax1 ay1 is postion of upleft peak of first rectangle,
     * ax2 ay2 is postion of bottonright peak of first rectangle,
     * bx1 by1 is postion of upleft peak of second rectangle,
     * bx2 by2 is postion of bottonright peak of second rectangle.
     *
     * @since 21
     */
    public static Boolean overLap(int ax1, int ay1, int ax2, int ay2, int bx1, int by1 , int bx2, int by2){
        if(ax2 <= bx1){
            return false;
        }
        if(bx2 <= ax1){
            return false;
        }
        if(ay2 <= by1){
            return false;
        }
        if(by2 <= ay1){
            return false;
        }
        return true;
    }

    public boolean isLiving() {
        return living;
    }

    public void setLiving(boolean living) {
        this.living = living;
    }
    public javafx.scene.image.Image getEntityIamge() {
        return entityIamge;
    }

    public void setEntityIamge(javafx.scene.image.Image entityIamge) {
        this.entityIamge = entityIamge;
    }

    public javafx.scene.image.ImageView getEntityImageView() {
        return entityImageView;
    }

    public void setEntityImageView(javafx.scene.image.ImageView entityImageView) {
        this.entityImageView = entityImageView;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}