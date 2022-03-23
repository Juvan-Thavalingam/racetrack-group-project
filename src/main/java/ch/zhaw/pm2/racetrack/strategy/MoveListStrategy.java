package ch.zhaw.pm2.racetrack.strategy;


import ch.zhaw.pm2.racetrack.PositionVector.Direction;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class MoveListStrategy implements MoveStrategy {
    private final Scanner scanner;

    public MoveListStrategy(File moveList) throws FileNotFoundException{
        scanner = new Scanner(moveList);
    }
    @Override
    public Direction nextMove() {
        Direction nextTurnDirection;
        if (scanner.hasNext()){
            try {
                nextTurnDirection = Direction.valueOf(scanner.next());
            } catch (Exception e) {
                nextTurnDirection = null;
            }
        } else {
            nextTurnDirection = null;
        }
        //scanner.close(); TODO: ask Michi
        return nextTurnDirection;
    }
}
