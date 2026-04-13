package SnakeCode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
/**
 * @Author Sizhou Yang-modified
 * @since 21
 */

class Level1_ControllerTest {
    @Test
    void test(){
        Level1_Controller Level = new Level1_Controller();
        assertEquals(true, Level.game != null);
    }
}