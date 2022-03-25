package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification.*;
import ch.zhaw.pm2.racetrack.strategy.*;
import ch.zhaw.pm2.racetrack.userInterface.TextInterface;

import static ch.zhaw.pm2.racetrack.Game.NO_WINNER;
import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.FileType.*;
import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.*;
import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.StrategyType.DO_NOT_MOVE;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class GameController {
    private TextInterface textInterface;
    private Track track;
    private Game game;
    private boolean correctSetup;

    public GameController() {
        textInterface = new TextInterface();
    }

    public void run() {
        setup();
        mainGame();
    }

    private void mainGame() {
        if (correctSetup) {
            gamePlay();
        } else {
            askPlayerForNewGame();
        }
    }

    private void setup() {
        textInterface = new TextInterface();
        textInterface.printMessage(INFORMATION, "welcome");
        initTrack();
        game = new Game(track);
        initStrategy();
    }

    private void gamePlay() {
        do {
            Car activeCar = track.getCarList().get(game.getCurrentCarIndex());
            textInterface.printTrack(track.toString());
            textInterface.printWhosTurn(activeCar.getCarID());
            game.doCarTurn(activeCar.getMoveStrategy().nextMove());
            game.switchToNextActiveCar();
        }
        while (game.getWinner() == NO_WINNER);
        textInterface.printTrack(track.toString());
        textInterface.printWhoHasWon(track.getCarList().get(game.getWinner()).getCarID());  //TODO: CLEAN CODE
        askPlayerForNewGame();
    }

    private void askPlayerForNewGame() {
        if (textInterface.askNewGame()) {
            textInterface.clearTerminal();
            run();
        }
    }

    private void initStrategy() {
        boolean correctMoveFile = true;
        int countDoNotMoveCars = 0;

        for (int i = 0; i < track.getCarList().size(); i++) {
            StrategyType strategyType = textInterface.selectStrategyType(game.getCarId(i));

            switch (strategyType) {
                case DO_NOT_MOVE -> track.getCarList().get(i).setMoveStrategy(new DoNotMoveStrategy());
                case USER -> track.getCarList().get(i).setMoveStrategy(new UserMoveStrategy(textInterface));
                case MOVE_LIST -> {
                    try {
                        track.getCarList().get(i).setMoveStrategy(new MoveListStrategy(textInterface.selectFile(MOVE_FILE)));
                    } catch (FileNotFoundException exception) {
                        textInterface.printMessage(ERROR, "noFolderMove");
                        correctMoveFile = false;
                    } catch (NullPointerException exception) {
                        textInterface.printMessage(ERROR, "noMoveFile");
                        correctMoveFile = false;
                    } catch (IllegalArgumentException exception) {
                        textInterface.printMessage(ERROR, "invalidMove");
                        correctMoveFile = false;
                    }
                }
                case PATH_FOLLOWER -> track.getCarList().get(i).setMoveStrategy(new PathFollowerMoveStrategy());
            }
            if (strategyType == DO_NOT_MOVE) {
                countDoNotMoveCars++;
            }
        }
        correctSetup = checkDoNotMoveCars(countDoNotMoveCars) && correctMoveFile;
    }

    //TODO: return false wenn es so ist? clean code?

    /**
     * returns false if all cars have the DO_NOT_MOVE strategy selected
     *
     * @param countDoNotMoveCars how many cars have O_NOT_MOVE strategy selected
     * @return false or true
     */
    private boolean checkDoNotMoveCars(int countDoNotMoveCars) {
        if (countDoNotMoveCars == track.getCarList().size()) {
            textInterface.clearTerminal();
            textInterface.printMessage(ERROR, "allDoNotMove");
            return false;
        }
        return true;
    }

    private void initTrack() {
        try {
            File trackFile = textInterface.selectFile(TRACK_FILE);
            track = new Track(trackFile);
        } catch (FileNotFoundException exception) {
            textInterface.printMessage(ERROR, "noTrack");
            textInterface.closeGame();
        } catch (InvalidTrackFormatException exception) {
            textInterface.printMessage(ERROR, "invalidTrack");
            textInterface.closeGame();
        } catch (NullPointerException exception) {
            textInterface.printMessage(ERROR, "noTrackFile");
            textInterface.closeGame();
        }
    }
}

