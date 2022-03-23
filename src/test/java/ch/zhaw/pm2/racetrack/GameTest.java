package ch.zhaw.pm2.racetrack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    Game game;

    @BeforeEach
    void setUp() throws InvalidTrackFormatException, FileNotFoundException {
        try {
            game = new Game(new Track(new File("./tracks/challenge.txt")));
        } catch (InvalidTrackFormatException | FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * Testcases for possible car crash.
     *  - no crash
     *  - crash
     */
    @Test
    void willCarCrash() {
        assertFalse(game.willCarCrash(0, new PositionVector(30, 22)));
        assertTrue(game.willCarCrash(0, new PositionVector(1, 1)));
    }

    /**
     * Testcases for the Bresenham-Algorithmus
     *  - Test in X direction
     *  - Test in Y direction
     */
    @Test
    void calculatePath() {

        // Test in X direction
        PositionVector startXPosition = new PositionVector(35, 2);
        PositionVector endXPosition = new PositionVector(39, 2);

        List<PositionVector> theoreticalXPositionList = new ArrayList<>();
        theoreticalXPositionList.add(new PositionVector(36, 2));
        theoreticalXPositionList.add(new PositionVector(37, 2));
        theoreticalXPositionList.add(new PositionVector(38, 2));

        assertEquals(theoreticalXPositionList, game.calculatePath(startXPosition, endXPosition));

        // Test in Y direction
        PositionVector startYPosition = new PositionVector(35, 1);
        PositionVector endYPosition = new PositionVector(35, 3);

        List<PositionVector> theoreticalYPositionList = new ArrayList<>();
        theoreticalYPositionList.add(new PositionVector(35, 2));

        assertEquals(theoreticalYPositionList, game.calculatePath(startYPosition, endYPosition));


    }
}
