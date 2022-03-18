package ch.zhaw.pm2.racetrack;

import java.io.FileNotFoundException;

public class RaceTrack {
     //TODO: ask

    public static void main(String args[]) throws InvalidTrackFormatException, FileNotFoundException {
        GameController gameController = new GameController();
        gameController.run();
    }
}
