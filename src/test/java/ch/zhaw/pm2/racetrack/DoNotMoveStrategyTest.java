package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.strategy.DoNotMoveStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
/**
 * This class test the DoNotMoveStrategy class.
 *
 * @author Labinot Ismaili
 * @version 1.0
 */
public class DoNotMoveStrategyTest {

    @Test
    void testNextMoveNONE(){
        DoNotMoveStrategy strategy = new DoNotMoveStrategy();
        assertEquals(PositionVector.Direction.NONE, strategy.nextMove());
    }
}
