package SnakeCode;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.application.Platform;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

import java.io.IOException;

import static java.lang.Thread.sleep;
/**Is a JavaFX controller. Replaces the function of previous "MyFrame" class.
 *Has 3 main parts: object "game", a thread(has while loop) to update data of "game", and a number of methods to modularize the control logic.
 *
 * @Author Sizhou Yang-modified
 * @since 21
 */
public class Level1_Controller{

    /**This instance of "SingleGame" class contains data of a game, include "mySnake", "enemy", "food", "brickList"...
     *
     * @Author Sizhou Yang
     */
    SingleGame game = new SingleGame();

    public void KeyToAP(KeyEvent event){
        if(game.getCanChangeDirection()) {
            switch (event.getCode()) {
                case KeyCode.UP:
                    if (!game.getMySnake().isDown()) {
                        game.getMySnake().setUp(true);
                        game.getMySnake().setDown(false);
                        game.getMySnake().setLeft(false);
                        game.getMySnake().setRight(false);
                        game.setCanChangeDirection(false);
                    }
                    break;

                case KeyCode.DOWN:
                    if (!game.getMySnake().isUp()) {
                        game.getMySnake().setUp(false);
                        game.getMySnake().setDown(true);
                        game.getMySnake().setLeft(false);
                        game.getMySnake().setRight(false);
                        game.setCanChangeDirection(false);
                    }
                    break;

                case KeyCode.LEFT:
                    if (!game.getMySnake().isRight()) {
                        game.getMySnake().setUp(false);
                        game.getMySnake().setDown(false);
                        game.getMySnake().setLeft(true);
                        game.getMySnake().setRight(false);
                        game.setCanChangeDirection(false);
                    }
                    break;

                case KeyCode.RIGHT:
                    if (!game.getMySnake().isLeft()) {
                        game.getMySnake().setUp(false);
                        game.getMySnake().setDown(false);
                        game.getMySnake().setLeft(false);
                        game.getMySnake().setRight(true);
                        game.setCanChangeDirection(false);
                    }
                    break;
                default:
                    break;
            }
        }
        if(event.getCode() == KeyCode.SPACE){
            changeRate();
        }
        if(event.getCode() == KeyCode.S && game.getCanShoot()){
            game.setShoot(true);
        }
    }
    @FXML
    private AnchorPane AP1;
    @FXML
    private AnchorPane AP2;
    @FXML
    private AnchorPane AP3;
    @FXML
    private Button Back;
    @FXML
    private Button Menu;
    @FXML
    private Button Pause;
    @FXML
    private StackPane SP;
    @FXML
    private Label ScoreBoard;
    @FXML
    private Label Failed;
    @FXML
    private Label SpeedHalf;
    @FXML
    private ImageView TitleBar;
    @FXML
    private ImageView BackGround;


    @FXML
    private ImageView vertical1x6_1;
    @FXML
    private ImageView vertical1x6_2;
    @FXML
    private ImageView WallRound_1;
    @FXML
    private ImageView Wall1x6_1;
    @FXML
    private ImageView Wall1x6_2;
    @FXML
    private ImageView FoodArea_A1;
    @FXML
    private ImageView FoodArea_A2;
    @FXML
    private ImageView FoodArea_A3;
    @FXML
    private ImageView FoodArea_B1;
    @FXML
    private ImageView FoodArea_B2;
    @FXML
    private ImageView FoodArea_B3;
    @FXML
    private ImageView BirthPlace;
    @FXML
    private ImageView EnemyHome1;
    @FXML
    private ImageView EnemyHome2;
    @FXML
    private ImageView EnemyHome3;

    @FXML
    private Rectangle FailCurtain;

    @FXML
    public void initialize(){
        Gaming.start();
    }

    Boolean Go = true;

    private Task StartGame = new Task<Void>() {
        @Override
        public Void call() {
//↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓Load Initial Resources↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓//
                                            //These are for single level to use.
            Platform.runLater(() -> {
                AP2.setVisible(false);
                AP3.setVisible(false);
                SpeedHalf.setVisible(false);
                /*Failed.setVisible(false);
                FailCurtain.setVisible(false);
                Menu.setVisible(false);*/
                game.setPlayer(GameApp.getCurrentPlayer());
                game.setTitleHeight((int) TitleBar.getFitHeight());
                game.setFrameRate(150);
                game.setMySnake(new Snake(64, 64 + game.getTitleHeight()));
                game.setMin_x((int) BackGround.getLayoutX());
                game.setMin_y((int) BackGround.getLayoutY());
                game.setMax_x(game.getMin_x() + (int) BackGround.getFitWidth());
                game.setMax_y(game.getMin_y() + (int) BackGround.getFitHeight());
                game.getFoodAreaA().add(FoodArea_A1);
                game.getFoodAreaA().add(FoodArea_A2);
                game.getFoodAreaA().add(FoodArea_A3);
                game.getFoodAreaB().add(FoodArea_A1);
                game.getFoodAreaB().add(FoodArea_B2);
                game.getFoodAreaB().add(FoodArea_B3);
                AP1.requestFocus();
            });
            addWall(vertical1x6_1);
            addWall(vertical1x6_2);
            addWall(WallRound_1);
            addWall(Wall1x6_1);
            addWall(Wall1x6_2);
            setWall();
            addFood();
            addMysnake();
            addEnemy();
//↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑Load Initial Resources↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑//

//↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓Main LOOP↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓//
            while (Go) {

                try {
                    Platform.runLater(() -> {
                        AP1.requestFocus();
                    });

                    sleep(game.getFrameRate() * game.getPauseRate() / 8);
                } catch (InterruptedException e) {
                    //throw new RuntimeException(e);
                }

                if(game.getFrameType() == 0) {

                    game.getMySnake().move();
                    enemyMove();
                    checkMySnakeEatEnemy();
                    checkHitWall();
                    checkBodyBeEaten();

                    tryGenerateBullet();
                    checkBulletCondition();

                    checkFoodBeEaten();

                    drawSnake();
                    game.setCanChangeDirection(true);
                    game.setFrameType((game.getFrameType() + 1) % 8);

                }else {
                    tryGenerateBullet();
                    checkBulletCondition();

                    game.setFrameType((game.getFrameType() + 1) % 8);
                }
            }
//↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑Main LOOP↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑//
            return null;
        }
    };

    private Thread Gaming = new Thread(StartGame);


//↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓Method↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓//
    public void addFood(){
        Platform.runLater(() -> {
            ImageView area;
            if(game.getNextFoodArea() == 0){
                area = game.getFoodAreaA().get((int)(game.getFoodAreaA().size() * Math.random()));
                game.setNextFoodArea(game.getNextFoodArea() * (-1) + 1);
            }else {
                area = game.getFoodAreaB().get((int)(game.getFoodAreaB().size() * Math.random()));
                game.setNextFoodArea(game.getNextFoodArea() * (-1) + 1);
            }
            game.setFood(new Food(
                    (int) area.getLayoutX(),
                    (int) area.getLayoutY(),
                    (int) (area.getLayoutX() + area.getFitWidth()),
                    (int) (area.getLayoutY() + area.getFitHeight())
            ));
            AP1.getChildren().add(game.getFood().getEntityImageView());
        });
    }
    public void deleteFood(){
        Platform.runLater(() -> AP1.getChildren().remove(game.getFood().getEntityImageView()));
    }
    public void deleteBullet(){
        Platform.runLater(() -> {
            AP1.getChildren().remove(game.getBullet().getEntityImageView());
            game.setBullet(null);
            game.setCanShoot(true);
        });
    }
    public void extend(){
        Platform.runLater(() -> {
            game.getMySnake().extend();
            addSnakeBody();
        });
    }
    public void enemyMove(){
        if (game.getEnemy() != null) {
            game.getEnemy().ChangeDirection(game.getEnemy().MakeDirection(game));
            if (game.getEnemy().isLiving()) {
                game.getEnemy().move();
                if (game.getEnemy().getCanExtend() >= 1) {
                    game.getEnemy().extend();
                    addEnemyBody();
                    game.getEnemy().setCanExtend(game.getEnemy().getCanExtend() - 1);
                }
            }
        } else {
            addEnemy();
        }
    }
    public void checkMySnakeEatEnemy(){
        if (game.getEnemy().eaten(game.getMySnake().getBodyList().getFirst(), 0)>=0) {
            updateScore(100);
            game.getMySnake().extend();
            addSnakeBody();
            deleteEnemy();
        }
    }
    public void checkBodyBeEaten(){
        int EatenIndex = game.getMySnake().eaten(game.getMySnake().getBodyList().getFirst(), 1);
        if (EatenIndex >= 0) {
            cutBody(EatenIndex, game.getMySnake());
        }

        int EatenIndexByEnemy = game.getMySnake().eaten(game.getEnemy().getBodyList().getFirst(), 1);
        if(EatenIndexByEnemy >= 0 ){
            cutBody(EatenIndexByEnemy, game.getMySnake());
        }
    }
    public void checkHitWall(){
        if (game.getMySnake().outOfBounds(game.getMySnake().getBodyList().getFirst(), game)) {
            game.getMySnake().setLiving(false);
            Go = false;
            fail("Hit the bound !");
        }

        if (game.eatBrick(game.getMySnake().getBodyList().getFirst())) {
            game.getMySnake().setLiving(false);
            Go = false;
            fail("Try to eat brick !");
        }
    }
    public void tryGenerateBullet(){
        if(game.getShoot()){
            addBullet();
            for(int i = 1; i<= 4;i=i+1){
                game.getBullet().move();
            }
            game.setShoot(false);
            game.setCanShoot(false);
        }
    }
    public void checkBulletCondition(){
        if(game.getBullet() !=null){
            game.getBullet().move();

            if (Entity.outOfBounds(game.getBullet(), game)) {
                deleteBullet();
            }

            if (game.eatBrick(game.getBullet())) {
                deleteBullet();
            }

            int EatenIndex = game.getMySnake().eaten(game.getBullet(), 1);
            if (EatenIndex >= 0) {
                cutBody(EatenIndex, game.getMySnake());
                deleteBullet();
                drawMySnake();
            }

            if(game.getEnemy() != null) {
                if (game.getEnemy().eaten(game.getBullet(), 0)>=0) {

                    deleteEnemy();
                    deleteBullet();
                    drawEnemy();
                }
            }
        }
    }
    public void checkFoodBeEaten(){
        if (game.getFood().eaten(game.getMySnake().getBodyList().getFirst())) {
            deleteFood();
            addFood();
            updateScore(100);
            extend();
        }
        if (game.getFood().eaten(game.getEnemy().getBodyList().getFirst())){
            deleteFood();
            addFood();
        }
    }
    public void addSnakeBody(){
        Platform.runLater(() -> AP1.getChildren().add(game.getMySnake().getBodyList().get(game.getMySnake().getLength() - 1).getEntityImageView()));
    }
    public void addEnemyBody(){
        Platform.runLater(() -> AP1.getChildren().add(game.getEnemy().getBodyList().get(game.getEnemy().getLength() - 1).getEntityImageView()));
    }

    public void updateScore(int offset){
        Platform.runLater(() -> {
            game.setScore(game.getScore() + offset);
            ScoreBoard.setText("Score: " + String.valueOf(game.getScore()));
            if(game.getScore()>GameApp.getHighestScore()){
                GameApp.setHighestScore(game.getScore());
            }
        });
    }

    public void addMysnake(){
        Platform.runLater(() -> AP1.getChildren().add(game.getMySnake().getBodyList().get(0).getEntityImageView()));
    }
    public void cutBody(int bodyIndex, Snake mySnake){
        Platform.runLater(() -> {
            for(int i = mySnake.getBodyList().size()-1 - bodyIndex; i>=0 ; i = i -1){
                AP1.getChildren().remove(game.getMySnake().getBodyList().getLast().getEntityImageView());
                game.getMySnake().getBodyList().removeLast();
                updateScore(-100);
            }
        });
    }
    public void addBullet(){
        Bullet bullet = new Bullet(game.getMySnake().getBodyList().getFirst().getX(), game.getMySnake().getBodyList().getFirst().getY());
        bullet.setUp(game.getMySnake().isUp());
        bullet.setDown(game.getMySnake().isDown());
        bullet.setLeft(game.getMySnake().isLeft());
        bullet.setRight(game.getMySnake().isRight());
        bullet.setX(game.getMySnake().getBodyList().getFirst().getX());
        bullet.setY(game.getMySnake().getBodyList().getFirst().getY());
        game.setBullet(bullet);
        Platform.runLater(() -> {
            AP1.getChildren().add(game.getBullet().getEntityImageView());
        });
    }
    public void addEnemy(){
        int x = 0, y = 0;
        if (game.getNextEnemyHome() == 0){
            x = (int) EnemyHome1.getLayoutX();
            y = (int) EnemyHome1.getLayoutY();
        } else if (game.getNextEnemyHome() == 1){
            x = (int) EnemyHome2.getLayoutX();
            y = (int) EnemyHome2.getLayoutY();
        }else if (game.getNextEnemyHome() == 2) {
            x = (int) EnemyHome3.getLayoutX();
            y = (int) EnemyHome3.getLayoutY();
        }
        Enemy enemy = new Enemy(x, y);
        game.setEnemy(enemy);
        Platform.runLater(() -> {
            AP1.getChildren().add(game.getEnemy().getBodyList().get(0).getEntityImageView());
        });
        game.setNextEnemyHome((game.getNextEnemyHome() + 1) % 3);
    }
    public void deleteEnemy(){
        Platform.runLater(() -> {
            game.getEnemy().setLiving(false);
            for(SnakeBody enemyBody : game.getEnemy().getBodyList()){
                AP1.getChildren().remove(enemyBody.getEntityImageView());
            }
            game.setEnemy(null);
        });
    }

    public void changeRate() {
        game.setRateLevel((-1) * game.getRateLevel() + 1);
        if(game.getRateLevel() == 1){
            game.setFrameRate(game.getFrameRate()/2);
            SpeedHalf.setVisible(false);
        }
        if(game.getRateLevel() == 0){
            SpeedHalf.setVisible(true);
            game.setFrameRate(game.getFrameRate()*2);
        }
    }

    public void addWall(ImageView newWall){
            game.getBrickList().add(new Brick((int) newWall.getLayoutX(), (int) newWall.getLayoutY(), newWall));
    }
    public void setWall(){
        Platform.runLater(() -> {
            int i;
            for (i = game.getMin_x(); i + Brick.getLeastSize() <= game.getMax_x(); i = i + Brick.getLeastSize()){
                Brick NewBrick = new Brick(i, game.getMin_y());
                AP1.getChildren().add(NewBrick.getEntityImageView());
            }
            for (i = game.getMin_x(); i + Brick.getLeastSize() <= game.getMax_x(); i = i + Brick.getLeastSize()){
                Brick NewBrick = new Brick(i, game.getMax_y() - Brick.getLeastSize());
                AP1.getChildren().add(NewBrick.getEntityImageView());
            }
            for (i = game.getMin_y(); i + Brick.getLeastSize() <= game.getMax_y(); i = i + Brick.getLeastSize()){
                Brick NewBrick = new Brick(game.getMin_x(), i);
                AP1.getChildren().add(NewBrick.getEntityImageView());
            }
            for (i = game.getMin_y(); i + Brick.getLeastSize() <= game.getMax_y(); i = i + Brick.getLeastSize()){
                Brick NewBrick = new Brick(game.getMax_x() - Brick.getLeastSize(), i);
                AP1.getChildren().add(NewBrick.getEntityImageView());
            }
        });
    }

    public void drawSnake(){
        Platform.runLater(() -> {
            game.getMySnake().drawBody();
            if(game.getEnemy() !=null) {
                game.getEnemy().drawBody();
            }
        });
    }
    public void drawMySnake(){
        Platform.runLater(() -> {
            game.getMySnake().drawBody();
        });
    }
    public void drawEnemy(){
        Platform.runLater(() -> {
            if(game.getEnemy() !=null) {
                game.getEnemy().drawBody();
            }
        });
    }
    public void fail(String reason){
        Platform.runLater(() -> {
            Failed.setText(reason);
            AP2.setVisible(true);
            AP2.toFront();
        });
    }
    @FXML
    private void OnBack() throws IOException {
        GameApp.GFsetRoot("StartMenu.fxml");
    }

    @FXML
    private void OnPause() throws IOException {
        if(game.getPause()){
            game.pauseRate = 1;
            game.setPause(!game.getPause());
            AP3.setVisible(false);
            Pause.setText("Pause");
            Thread WakeUp = new Thread(new Task<Void>() {
                @Override
                public Void call() {
                    Gaming.interrupt();
                    return null;
                }
            });
            WakeUp.start();
        }else {
            game.pauseRate = 10000;
            AP3.setVisible(true);
            AP2.toFront();
            Pause.toFront();
            Back.toFront();
            game.setPause(!game.getPause());
            Pause.setText("Continue");
        }
    }
    @FXML
    private void OnMenu() throws IOException {
        if(game.getScore() > GameApp.getHighestScore()){
            GameApp.setHighestScore(game.getScore());
            GameApp.setHighestPlayer(GameApp.getCurrentPlayer());
        }
        GameApp.GFsetRoot("StartMenu.fxml");
    }

    public SingleGame getGame() {
        return game;
    }

    public void setGame(SingleGame game) {
        this.game = game;
    }

    public AnchorPane getAP1() {
        return AP1;
    }

    public void setAP1(AnchorPane AP1) {
        this.AP1 = AP1;
    }

    public AnchorPane getAP2() {
        return AP2;
    }

    public void setAP2(AnchorPane AP2) {
        this.AP2 = AP2;
    }

    public AnchorPane getAP3() {
        return AP3;
    }

    public void setAP3(AnchorPane AP3) {
        this.AP3 = AP3;
    }

    public Button getBack() {
        return Back;
    }

    public void setBack(Button back) {
        Back = back;
    }

    public Button getMenu() {
        return Menu;
    }

    public void setMenu(Button menu) {
        Menu = menu;
    }

    public Button getPause() {
        return Pause;
    }

    public void setPause(Button pause) {
        Pause = pause;
    }

    public StackPane getSP() {
        return SP;
    }

    public void setSP(StackPane SP) {
        this.SP = SP;
    }

    public Label getScoreBoard() {
        return ScoreBoard;
    }

    public void setScoreBoard(Label scoreBoard) {
        ScoreBoard = scoreBoard;
    }

    public Label getFailed() {
        return Failed;
    }

    public void setFailed(Label failed) {
        Failed = failed;
    }

    public ImageView getTitleBar() {
        return TitleBar;
    }

    public void setTitleBar(ImageView titleBar) {
        TitleBar = titleBar;
    }

    public ImageView getBackGround() {
        return BackGround;
    }

    public void setBackGround(ImageView backGround) {
        BackGround = backGround;
    }

    public ImageView getVertical1x6_1() {
        return vertical1x6_1;
    }

    public void setVertical1x6_1(ImageView vertical1x6_1) {
        this.vertical1x6_1 = vertical1x6_1;
    }

    public ImageView getVertical1x6_2() {
        return vertical1x6_2;
    }

    public void setVertical1x6_2(ImageView vertical1x6_2) {
        this.vertical1x6_2 = vertical1x6_2;
    }

    public ImageView getWallRound_1() {
        return WallRound_1;
    }

    public void setWallRound_1(ImageView wallRound_1) {
        WallRound_1 = wallRound_1;
    }

    public ImageView getWall1x6_1() {
        return Wall1x6_1;
    }

    public void setWall1x6_1(ImageView wall1x6_1) {
        Wall1x6_1 = wall1x6_1;
    }

    public ImageView getWall1x6_2() {
        return Wall1x6_2;
    }

    public void setWall1x6_2(ImageView wall1x6_2) {
        Wall1x6_2 = wall1x6_2;
    }

    public ImageView getFoodArea_A1() {
        return FoodArea_A1;
    }

    public void setFoodArea_A1(ImageView foodArea_A1) {
        FoodArea_A1 = foodArea_A1;
    }

    public ImageView getFoodArea_A2() {
        return FoodArea_A2;
    }

    public void setFoodArea_A2(ImageView foodArea_A2) {
        FoodArea_A2 = foodArea_A2;
    }

    public ImageView getFoodArea_A3() {
        return FoodArea_A3;
    }

    public void setFoodArea_A3(ImageView foodArea_A3) {
        FoodArea_A3 = foodArea_A3;
    }

    public ImageView getFoodArea_B1() {
        return FoodArea_B1;
    }

    public void setFoodArea_B1(ImageView foodArea_B1) {
        FoodArea_B1 = foodArea_B1;
    }

    public ImageView getFoodArea_B2() {
        return FoodArea_B2;
    }

    public void setFoodArea_B2(ImageView foodArea_B2) {
        FoodArea_B2 = foodArea_B2;
    }

    public ImageView getFoodArea_B3() {
        return FoodArea_B3;
    }

    public void setFoodArea_B3(ImageView foodArea_B3) {
        FoodArea_B3 = foodArea_B3;
    }

    public Rectangle getFailCurtain() {
        return FailCurtain;
    }

    public void setFailCurtain(Rectangle failCurtain) {
        FailCurtain = failCurtain;
    }

    public Boolean getGo() {
        return Go;
    }

    public void setGo(Boolean go) {
        Go = go;
    }

    public Task getStartGame() {
        return StartGame;
    }

    public void setStartGame(Task startGame) {
        StartGame = startGame;
    }

    public Thread getGaming() {
        return Gaming;
    }

    public void setGaming(Thread gaming) {
        Gaming = gaming;
    }

    public ImageView getBirthPlace() {
        return BirthPlace;
    }

    public void setBirthPlace(ImageView birthPlace) {
        BirthPlace = birthPlace;
    }

    public ImageView getEnemyHome1() {
        return EnemyHome1;
    }

    public void setEnemyHome1(ImageView enemyHome1) {
        EnemyHome1 = enemyHome1;
    }

    public ImageView getEnemyHome2() {
        return EnemyHome2;
    }

    public void setEnemyHome2(ImageView enemyHome2) {
        EnemyHome2 = enemyHome2;
    }

    public ImageView getEnemyHome3() {
        return EnemyHome3;
    }

    public void setEnemyHome3(ImageView enemyHome3) {
        EnemyHome3 = enemyHome3;
    }
}
