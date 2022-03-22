package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification.*;
import ch.zhaw.pm2.racetrack.strategy.*;
import ch.zhaw.pm2.racetrack.userInterface.TextInterface;

import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.ERROR;
import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.INFORMATION;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class GameController {
    private TextInterface textInterface;
    private Track track;
    private Game game;
    private Car car;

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

            textInterface.printTrack(game.trackToString());
            //track.getCarsOfTrack(); TODO: WHY
            Car activeCar = game.getCarList().get(game.getCurrentCarIndex());

            textInterface.printTrack(game.trackToString());



            textInterface.printWhosTurn(activeCar.getCarID());
            game.doCarTurn(activeCar.getMoveStrategy().nextMove());


            System.out.println(track.getTrackMap());

            game.switchToNextActiveCar();
        }
        while (game.getWinner() == Game.NO_WINNER);
            textInterface.printWhoHasWon(game.getCarList().get(game.getWinner()).getCarID());  //TODO: CLEAN CODE
    }

    private void initStrategy() {
        for (int i = 0; i < game.getCarList().size(); i++) {
            StrategyType strategyType = textInterface.selectStrategyType(game.getCarId(i));

            switch (strategyType) {
                case DO_NOT_MOVE -> game.getCarList().get(i).setMoveStrategy(new DoNotMoveStrategy());
                case USER -> game.getCarList().get(i).setMoveStrategy(new UserMoveStrategy(textInterface));
                case MOVE_LIST -> //{
   //                 try {
                        game.getCarList().get(i).setMoveStrategy(new MoveListStrategy()); //Todo; weiss nümm witter mitem parameter in MoveListStrategy
   //                 } catch (Exception e) {
   //                     textInterface.printMessage(ERROR,"");
   //                 }
   //             }
                case PATH_FOLLOWER -> game.getCarList().get(i).setMoveStrategy(new PathFollowerMoveStrategy());
            }
        }
    }

    private void initTrack() {
        File trackFile = textInterface.selectTrackFile();

        try {
            track = new Track(trackFile);
            System.out.println(track);
            System.out.println(track.getTrackMap());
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


}

