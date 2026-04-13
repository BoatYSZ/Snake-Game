package SnakeCode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
/**
 * @Author Sizhou Yang-modified
 * @since 21
 */
class EntityTest {

    @Test
    void outofBounds() {
        Boolean result = false;
        SingleGame game = new SingleGame();
        game.setMin_x(0);
        game.setMin_y(0);
        game.setMax_x(132);
        game.setMax_y(132);
        for(int i = 1; i<=500; i = i+ 1) {
            Food newFood = new Food(32, 32, 100, 100);
            result = result || Entity.outOfBounds(newFood, game);
        }
        assertEquals(false, result);
    }

    @Test
    void outofBounds2() {
        Boolean result = false;
        SingleGame game = new SingleGame();
        game.setMin_x(0);
        game.setMin_y(0);
        game.setMax_x(132);
        game.setMax_y(132);
        for(int i = 1; i<=500; i = i+ 1) {
            Food newFood = new Food(0, 0, 132, 132);
            result = result || Entity.outOfBounds(newFood, game);
        }
        assertEquals(true, result);
    }

    @Test
    void eaten_Touch() {
        Boolean result;
        Brick brick1 = new Brick(0,0);
        Brick brick2 = new Brick(32,0);
        result = brick1.eaten(brick2);
        assertEquals(false, result);
    }
    @Test
    void eaten() {
        Boolean result;
        Brick brick1 = new Brick(0,0);
        Brick brick2 = new Brick(31,0);
        result = brick1.eaten(brick2);
        assertEquals(true, result);
    }

    @Test
    void overLap_UpDownTouch() {
        Boolean result;
        result = Entity.overLap(100,100,200,200,100,200,200,300);
        assertEquals(false, result);
    }

    @Test
    void overLap_UpDown() {
        Boolean result;
        result = Entity.overLap(100,100,200,200,100,199,200,299);
        assertEquals(true, result);
    }

    @Test
    void overLap_DownUpTouch() {
        Boolean result;
        result = Entity.overLap(100,200,200,300,100,100,200,200);
        assertEquals(false, result);
    }

    @Test
    void overLap_DownUp() {
        Boolean result;
        result = Entity.overLap(100,199,200,299,100,100,200,200);
        assertEquals(true, result);
    }

    @Test
    void overLap_LeftRightTouch() {
        Boolean result;
        result = Entity.overLap(100,100,200,200,200,100,300,200);
        assertEquals(false, result);
    }

    @Test
    void overLap_LeftRight() {
        Boolean result;
        result = Entity.overLap(100,100,200,200,199,100,299,200);
        assertEquals(true, result);
    }

    @Test
    void overLap_RightLeftTouch() {
        Boolean result;
        result = Entity.overLap(200,100,300,200,100,100,200,200);
        assertEquals(false, result);
    }

    @Test
    void overLap_RightLeft() {
        Boolean result;
        result = Entity.overLap(199,100,299,200,100,100,200,200);
        assertEquals(true, result);
    }

}