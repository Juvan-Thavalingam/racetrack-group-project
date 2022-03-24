package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.strategy.DoNotMoveStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DoNotMoveStrategyTest {

    @Test
    void testNextMoveNONE(){
        DoNotMoveStrategy strategy = new DoNotMoveStrategy();
        assertEquals(PositionVector.Direction.NONE, strategy.nextMove());
    }
}
