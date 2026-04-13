package SnakeCode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
/**
 * @Author Sizhou Yang-modified
 * @since 21
 */

class FoodTest {

    @Test
    void ScaleTest1() {
        Boolean result = true;
        for(int i = 1; i<=100; i = i+ 1) {
            Food newFood = new Food(100, 100, 200, 200);
            Boolean x = false, y = false;
            x = (newFood.getX() >= 100 && newFood.getX() + newFood.getWidth() <= 200);
            y = (newFood.getY() >= 100 && newFood.getY() + newFood.getHeight() <= 200);
            result = result && (x && y);
        }
        assertEquals(true, result);
    }

    @Test
    void ScaleTest2() {
        Boolean result = true;
        for(int i = 1; i<=100; i = i+ 1) {
            Food newFood = new Food(100, 100, 131, 131);
            Boolean x = false, y = false;
            x = (newFood.getX() == 100);
            y = (newFood.getY() == 100);
            result = result && (x && y);
        }
        assertEquals(true, result);
    }


}
