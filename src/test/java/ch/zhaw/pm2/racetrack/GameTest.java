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

    private final String SRC_TEST_TRACK_ONE_CAR = "src/test/resources/TestTrack_1C.txt";
    private final String SRC_TEST_TRACK_TWO_CAR = "src/test/resources/TestTrack_2C.txt";
    private final String SRC_TEST_TRACK_THREE_CAR = "src/test/resources/TestTrack_3C.txt";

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
        assertThrows(NullPointerException.class, () -> { game.willCarCrash(0, null); });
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

    /**
     * This test tests if the current car is the right one after switchToNextCar.
     *  - "normal" change, increase the index by 1.
     *  - "special" change, reset the index to 0.
     * @throws InvalidTrackFormatException
     * @throws IOException
     */
    @Test
    void switchToNextCar() throws InvalidTrackFormatException, IOException {

        Game game1C = new Game(new Track(new File(SRC_TEST_TRACK_ONE_CAR)));
        Game game2C = new Game(new Track(new File(SRC_TEST_TRACK_TWO_CAR)));
        Game game3C = new Game(new Track(new File(SRC_TEST_TRACK_THREE_CAR)));


        // Test with one car
        game1C.switchToNextActiveCar();
        assertEquals(0, game1C.getCurrentCarIndex());

        game1C.switchToNextActiveCar();
        assertEquals(0, game1C.getCurrentCarIndex());


        // Test with two car
        game2C.switchToNextActiveCar();
        assertEquals(1, game2C.getCurrentCarIndex());

        game2C.switchToNextActiveCar();
        assertEquals(0, game2C.getCurrentCarIndex());


        // Test with three car
        game3C.switchToNextActiveCar();
        assertEquals(1, game3C.getCurrentCarIndex());

        game3C.switchToNextActiveCar();
        assertEquals(2, game3C.getCurrentCarIndex());

        game3C.switchToNextActiveCar();
        assertEquals(0, game3C.getCurrentCarIndex());
    }

    /**
     *
     */
    @Test
    void getWinner() throws InvalidTrackFormatException, IOException {


        // Win after a crash

        // Two cars
        Game game2C = new Game(new Track(new File(SRC_TEST_TRACK_TWO_CAR)));

        assertEquals(-1, game2C.getWinner());
        game2C.getCarList().get(0).crash();
        assertEquals(1, game2C.getWinner());

        // Two cars
        Game game3C = new Game(new Track(new File(SRC_TEST_TRACK_THREE_CAR)));

        assertEquals(-1, game3C.getWinner());
        game3C.getCarList().get(0).crash();
        assertEquals(-1, game3C.getWinner());
        game3C.getCarList().get(1).crash();
        assertEquals(2, game3C.getWinner());

    }
}
