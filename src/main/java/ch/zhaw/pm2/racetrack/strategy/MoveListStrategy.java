package ch.zhaw.pm2.racetrack.strategy;

import ch.zhaw.pm2.racetrack.InvalidTrackFormatException;
import ch.zhaw.pm2.racetrack.PositionVector.Direction;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class MoveListStrategy implements MoveStrategy {
    private Scanner scanner;

    public MoveListStrategy(File moveList) throws FileNotFoundException{
        scanner = new Scanner(moveList);
    }
    @Override
    public Direction nextMove() {

        // TODO: implementation
        throw new UnsupportedOperationException();
    }
}
