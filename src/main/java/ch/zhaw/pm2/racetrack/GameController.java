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

    public GameController() {
        textInterface = new TextInterface();
    }

    public void run() {
        setup();
        gamePlay();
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
            //track.getCarsOfTrack(); TODO: WHY
            Car activeCar = game.getCarList().get(game.getCurrentCarIndex());

            textInterface.printTrack(track.toString());

            textInterface.printWhosTurn(activeCar.getCarID());
            game.doCarTurn(activeCar.getMoveStrategy().nextMove());


            game.switchToNextActiveCar();
        }
        while (game.getWinner() == NO_WINNER);
        textInterface.printTrack(track.toString());
        textInterface.printWhoHasWon(game.getCarList().get(game.getWinner()).getCarID());  //TODO: CLEAN CODE
    }

    private void initStrategy() {
        int countDoNotMoveCars = 0;

        for (int i = 0; i < game.getCarList().size(); i++) {
            StrategyType strategyType = textInterface.selectStrategyType(game.getCarId(i));

            switch (strategyType) {
                case DO_NOT_MOVE -> game.getCarList().get(i).setMoveStrategy(new DoNotMoveStrategy());
                case USER -> game.getCarList().get(i).setMoveStrategy(new UserMoveStrategy(textInterface));
                case MOVE_LIST -> {
                    try {
                        game.getCarList().get(i).setMoveStrategy(new MoveListStrategy(textInterface.selectFile(MOVE_FILE)));
                    } catch (Exception e) {
                        textInterface.printMessage(ERROR, "noMoveFileFound");
                    }
                }
                case PATH_FOLLOWER -> game.getCarList().get(i).setMoveStrategy(new PathFollowerMoveStrategy());
            }

            if (strategyType == DO_NOT_MOVE) {
                countDoNotMoveCars++;
            }
        }
        if (countDoNotMoveCars == game.getCarList().size()) {
            textInterface.clearTerminal();
            textInterface.printMessage(ERROR, "allDoNotMove");
            textInterface.closeTerminal();
        }
    }

    private void initTrack() {
        File trackFile = textInterface.selectFile(TRACK_FILE);

        try {
            track = new Track(trackFile);
        } catch (FileNotFoundException exception) {
            textInterface.printMessage(ERROR, "noTrack");
            textInterface.closeTerminal();
        } catch (InvalidTrackFormatException exception) {
            textInterface.printMessage(ERROR, "invalidTrack");
            textInterface.closeTerminal();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void countDoNotMoveCars() {
        for (int i = 0; i < game.getCarList().size(); i++) {
            MoveStrategy DoNotMoveStrategy = new DoNotMoveStrategy();
            if (game.getCarList().get(i).getMoveStrategy() == new DoNotMoveStrategy()) {

            }
        }
    }
}

