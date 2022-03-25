package ch.zhaw.pm2.racetrack.strategy;

import static ch.zhaw.pm2.racetrack.PositionVector.Direction;

/**
 * This class handels the move DoNotMove.
 *
 * @author Labinot Ismaili
 * @version 1.0
 */

/**
 * Do not accelerate in any direction.
 */
public class DoNotMoveStrategy implements MoveStrategy {

    /**
     * This method returns the direction for the next move (always NONE).
     * @return the direction none.
     */
    @Override
    public Direction nextMove() {
        return Direction.NONE;
    }
}
