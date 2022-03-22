package ch.zhaw.pm2.racetrack.strategy;

import ch.zhaw.pm2.racetrack.PositionVector.Direction;
import ch.zhaw.pm2.racetrack.userInterface.TextInterface;

/**
 * Let the user decide the next move.
 */
public class UserMoveStrategy implements MoveStrategy {

    private TextInterface textInterface;

    public UserMoveStrategy(TextInterface textInterface){
        this.textInterface = textInterface;
    }

    @Override // Todo: return wert eingeben.
    public Direction nextMove() {
        return null;
    }
}
