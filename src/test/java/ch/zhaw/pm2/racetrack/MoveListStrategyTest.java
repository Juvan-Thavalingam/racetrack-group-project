package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.strategy.MoveListStrategy;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.assertThrows;
/**
 * This class tests the MoveListStrategy class.
 *
 * @author Labinot Ismaili
 * @version 1.0
 */
public class MoveListStrategyTest {

    @Test
    void testMoveListCarA(){
        File moveList = new File("src/moves/challenge-car-a.txt");
        assertThrows(FileNotFoundException.class, () -> new MoveListStrategy(moveList));
    }

    @Test
    void testMoveListCarB(){
        File moveFile = new File("src/moves/challenge-car-b.txt");
        assertThrows(FileNotFoundException.class, () -> new MoveListStrategy(moveFile));
    }
}
