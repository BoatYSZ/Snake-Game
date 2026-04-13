package SnakeCode;

import javafx.scene.image.ImageView;

import java.util.LinkedList;
/**Contains data which a single level will use.
 *
 * @Author Sizhou Yang-modified
 * @since 21
 */
public class SingleGame {
    private String player;
    /**The time between each frame, in milliseconds.
     *
     * @Author Sizhou Yang-modified
     */
    private int frameRate = 200;
    private int RateLevel = 1;
    int pauseRate = 1;
    private int min_x;
    private int min_y;
    private int max_x;
    private int max_y;
    private int titleHeight;
    private int score;
    private int nextFoodArea = 0;
    private int frameType = 0;
    private int nextEnemyHome = 0;
    private Boolean CanChangeDirection = true;
    private Boolean isPause = false;
    private Boolean canShoot = true;
    private Boolean shoot = false;
    /**The object that play control.
     *
     * @Author Sizhou Yang-modified
     */
    private Snake mySnake;
    private Enemy enemy;
    private Food food;
    private Bullet bullet;
    /**The area food can be generate.
     *
     * @Author Sizhou Yang-modified
     */
    private LinkedList<ImageView> foodAreaA = new LinkedList<>();
    private LinkedList<ImageView> foodAreaB = new LinkedList<>();
    private LinkedList<Brick> brickList = new LinkedList<>();

    public Boolean eatBrick(Entity entity){
        for (Brick brick : brickList) {
            if (brick.eaten(entity)){
                return true;
            }
        }
        return false;
    }

    public String getPlayer() {
        return player;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public int getFrameRate() {
        return frameRate;
    }

    public void setFrameRate(int frameRate) {
        this.frameRate = frameRate;
    }

    public int getRateLevel() {
        return RateLevel;
    }

    public void setRateLevel(int rateLevel) {
        RateLevel = rateLevel;
    }

    public int getPauseRate() {
        return pauseRate;
    }

    public void setPauseRate(int pauseRate) {
        this.pauseRate = pauseRate;
    }

    public int getMin_x() {
        return min_x;
    }

    public void setMin_x(int min_x) {
        this.min_x = min_x;
    }

    public int getMin_y() {
        return min_y;
    }

    public void setMin_y(int min_y) {
        this.min_y = min_y;
    }

    public int getMax_x() {
        return max_x;
    }

    public void setMax_x(int max_x) {
        this.max_x = max_x;
    }

    public int getMax_y() {
        return max_y;
    }

    public void setMax_y(int max_y) {
        this.max_y = max_y;
    }

    public int getTitleHeight() {
        return titleHeight;
    }

    public void setTitleHeight(int titleHeight) {
        this.titleHeight = titleHeight;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getNextFoodArea() {
        return nextFoodArea;
    }

    public void setNextFoodArea(int nextFoodArea) {
        this.nextFoodArea = nextFoodArea;
    }

    public int getFrameType() {
        return frameType;
    }

    public void setFrameType(int frameType) {
        this.frameType = frameType;
    }

    public Boolean getCanChangeDirection() {
        return CanChangeDirection;
    }

    public void setCanChangeDirection(Boolean canChangeDirection) {
        CanChangeDirection = canChangeDirection;
    }

    public Boolean getPause() {
        return isPause;
    }
    public void setPause(Boolean pause) {
        isPause = pause;
    }

    public Boolean getCanShoot() {
        return canShoot;
    }

    public void setCanShoot(Boolean canShoot) {
        this.canShoot = canShoot;
    }

    public Boolean getShoot() {
        return shoot;
    }

    public void setShoot(Boolean shoot) {
        this.shoot = shoot;
    }

    public Snake getMySnake() {
        return mySnake;
    }

    public void setMySnake(Snake mySnake) {
        this.mySnake = mySnake;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public void setEnemy(Enemy enemy) {
        this.enemy = enemy;
    }

    public Food getFood() {
        return food;
    }

    public void setFood(Food food) {
        this.food = food;
    }

    public Bullet getBullet() {
        return bullet;
    }

    public void setBullet(Bullet bullet) {
        this.bullet = bullet;
    }

    public LinkedList<ImageView> getFoodAreaA() {
        return foodAreaA;
    }

    public void setFoodAreaA(LinkedList<ImageView> foodAreaA) {
        this.foodAreaA = foodAreaA;
    }

    public LinkedList<ImageView> getFoodAreaB() {
        return foodAreaB;
    }

    public void setFoodAreaB(LinkedList<ImageView> foodAreaB) {
        this.foodAreaB = foodAreaB;
    }

    public LinkedList<Brick> getBrickList() {
        return brickList;
    }

    public void setBrickList(LinkedList<Brick> brickList) {
        this.brickList = brickList;
    }


    public int getNextEnemyHome() {
        return nextEnemyHome;
    }

    public void setNextEnemyHome(int nextEnemyHome) {
        this.nextEnemyHome = nextEnemyHome;
    }
}
