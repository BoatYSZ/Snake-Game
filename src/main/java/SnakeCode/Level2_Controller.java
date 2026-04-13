package SnakeCode;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

import java.io.IOException;

import static java.lang.Thread.sleep;

/**Extends "Level1_Controller". No functional differece with "Level1_Controller", only some value changed.
 *
 * @Author Sizhou Yang
 * @since 21
 */
public class Level2_Controller extends Level1_Controller{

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
                        //newImgSnakeHead = (BufferedImage) GameUtil.rotateImage(IMG_SNAKE_HEAD, -90);
                    }
                    break;

                case KeyCode.DOWN:
                    if (!game.getMySnake().isUp()) {
                        game.getMySnake().setUp(false);
                        game.getMySnake().setDown(true);
                        game.getMySnake().setLeft(false);
                        game.getMySnake().setRight(false);
                        game.setCanChangeDirection(false);
                        //newImgSnakeHead = (BufferedImage) GameUtil.rotateImage(IMG_SNAKE_HEAD, 90);
                    }
                    break;

                case KeyCode.LEFT:
                    if (!game.getMySnake().isRight()) {
                        game.getMySnake().setUp(false);
                        game.getMySnake().setDown(false);
                        game.getMySnake().setLeft(true);
                        game.getMySnake().setRight(false);
                        game.setCanChangeDirection(false);
                        //newImgSnakeHead = (BufferedImage) GameUtil.rotateImage(IMG_SNAKE_HEAD, -180);
                    }
                    break;

                case KeyCode.RIGHT:
                    if (!game.getMySnake().isLeft()) {
                        game.getMySnake().setUp(false);
                        game.getMySnake().setDown(false);
                        game.getMySnake().setLeft(false);
                        game.getMySnake().setRight(true);
                        game.setCanChangeDirection(false);
                        //newImgSnakeHead = IMG_SNAKE_HEAD;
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
    private ImageView Wall1;
    @FXML
    private ImageView Wall2;
    @FXML
    private ImageView Wall3;
    @FXML
    private ImageView Wall4;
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
                //food = new Food2(0, TitleHeight, GameRange_x, TitleHeight + GameRange_y);
                AP1.requestFocus();
            });
            addWall(Wall1);
            addWall(Wall2);
            addWall(Wall3);
            addWall(Wall4);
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
}
