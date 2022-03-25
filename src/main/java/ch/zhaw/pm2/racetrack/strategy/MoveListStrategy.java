package ch.zhaw.pm2.racetrack.strategy;

import ch.zhaw.pm2.racetrack.PositionVector.Direction;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * This class handles the MoveStrategy MoveList.
 *
 * @author Labinot Ismaili, Philipp Schiess, Juvan Thavalingam, Philemon Wildberger
 * @version 1.0
 */
public class MoveListStrategy implements MoveStrategy {
    private final Scanner scanner;

    /**
     * This constructor creates the MoveListStrategy and creates a scanner.
     * @param moveList is the file for this strategy.
     * @throws FileNotFoundException
     */
    public MoveListStrategy(File moveList) throws FileNotFoundException{
        scanner = new Scanner(moveList);
    }

    /**
     * This method reads the file line by line.
     * @return the direction of the current line.
     */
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
