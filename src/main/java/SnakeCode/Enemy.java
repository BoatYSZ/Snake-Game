package SnakeCode;

import java.util.LinkedList;

/**
 * Extends "Snake", this class use to define an enemy.
 *
 * @Author Sizhou Yang
 * @since 21
 */
public class Enemy extends Snake {
    private int canExtend = 3;

    public Enemy(int x, int y) {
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
        newBody.getEntityImageView().setId("enemy");
        newBody.getEntityImageView().setImage(newBody.getEntityIamge());

        setSpeed_XY(32);
        getBodyList().add(newBody);
        setLength(getBodyList().size());
        /*
         * Attention : ?
         */
        UpdateImageViewLocation();
        draw();
    }

    public void ChangeDirection(String direction){
        if(direction == ""){
            return;
        } else if (direction == "up") {
            this.setUp(true);
            this.setDown(false);
            this.setLeft(false);
            this.setRight(false);
        } else if (direction == "down") {
            this.setUp(false);
            this.setDown(true);
            this.setLeft(false);
            this.setRight(false);
        } else if (direction == "left") {
            this.setUp(false);
            this.setDown(false);
            this.setLeft(true);
            this.setRight(false);
        } else if (direction == "right") {
            this.setUp(false);
            this.setDown(false);
            this.setLeft(false);
            this.setRight(true);
        }
    }

    public String MakeDirection(SingleGame game) {
        SnakeBody Head = getBodyList().getFirst();
        int up = 1, down = 1, left = 1, right = 1;
        LinkedList<String> prefer = new LinkedList<>();
        LinkedList<String> later = new LinkedList<>();

        if (this.isDown()) {
            up = 0;
        } else {
            SnakeBody FakeHeadUp = new SnakeBody(Head.getX(), Head.getY() - Head.getHeight());
            if (!Entity.outOfBounds(FakeHeadUp, game)) {
                for (Brick brick : game.getBrickList()) {
                    if (brick.eaten(FakeHeadUp)) {
                        up = 0;
                        break;
                    }
                }
            }else{
                up = 0;
            }
        }

        if (this.isUp()) {
            down = 0;
        } else {
            SnakeBody FakeHeadDown = new SnakeBody(Head.getX(), Head.getY() + Head.getHeight());
            if (!Entity.outOfBounds(FakeHeadDown, game)) {
                for (Brick brick : game.getBrickList()) {
                    if (brick.eaten(FakeHeadDown)) {
                        down = 0;
                        break;
                    }
                }
            }else{
                down = 0;
            }
        }

        if (this.isRight()) {
            left = 0;
        } else {
            SnakeBody FakeHeadLeft = new SnakeBody(Head.getX() - Head.getWidth(), Head.getY());
            if (!Entity.outOfBounds(FakeHeadLeft, game)) {
                for (Brick brick : game.getBrickList()) {
                    if (brick.eaten(FakeHeadLeft)) {
                       left = 0;
                       break;
                    }
                }
            }else{
                left = 0;
            }
        }

        if (this.isLeft()) {
            right = 0;
        } else {
            SnakeBody FakeHeadRight = new SnakeBody(Head.getX() + Head.getWidth(), Head.getY());
            if (!Entity.outOfBounds(FakeHeadRight, game)) {
                for (Brick brick : game.getBrickList()) {
                    if (brick.eaten(FakeHeadRight)) {
                        right = 0;
                        break;
                    }
                }
            }
            else{
                right = 0;
            }
        }
        if(right == 1) {
            if (Head.getX() < game.getFood().getX()) {
                prefer.add("right");
            } else {
                later.add("right");
            }
        }

        if(left == 1){
            if(game.getFood().getX() < Head.getX()){
                prefer.add("left");
            }else{
                later.add("left");
            }
        }

        if(up == 1) {
            if(game.getFood().getY() < Head.getY()) {
                prefer.add("up");
            }else{
                later.add("up");
            }
        }

        if(down == 1){
            if(game.getFood().getY() > Head.getY()){
                prefer.add("down");
            }else {
                later.add("down");
            }
        }

        if(prefer.size()==2){
            double i = Math.random();
            if (i >= 0.1){
                return prefer.get((int)(Math.random() * prefer.size()));
            }else {
                return "";
            }
        }else if (prefer.size()==1){
            return prefer.getFirst();
        }
        else if (!later.isEmpty()){
            return later.get((int)(Math.random() * later.size()));
        }

        return "";
    }

    public int getCanExtend() {
        return canExtend;
    }

    public void setCanExtend(int canExtend) {
        this.canExtend = canExtend;
    }
}
