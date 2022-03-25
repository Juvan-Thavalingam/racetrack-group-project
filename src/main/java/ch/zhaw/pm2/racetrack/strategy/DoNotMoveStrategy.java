package ch.zhaw.pm2.racetrack.strategy;

import static ch.zhaw.pm2.racetrack.PositionVector.Direction;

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
