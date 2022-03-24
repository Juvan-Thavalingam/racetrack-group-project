package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.strategy.MoveListStrategy;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class MoveListStrategyTest {

    @Test
    void testMoveListCarA(){
        File moveList = new File("src/moves/challenge-car-a.txt");
        assertThrows(FileNotFoundException.class, () -> new MoveListStrategy(moveList));
    }

    @Test
    void testMoveListCarB(){
        File moveList = new File("src/moves/challenge-car-b.txt");
        assertThrows(FileNotFoundException.class, () -> new MoveListStrategy(moveList));
    }
}
