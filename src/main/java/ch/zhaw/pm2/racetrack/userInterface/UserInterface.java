package ch.zhaw.pm2.racetrack.userInterface;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification.*;

import java.io.File;

public interface UserInterface {
    void closeTerminal();

    void printMessage(PrintType type, String key);

    void printTrack(String track);

    StrategyType selectStrategyType(char carId);

    File selectTrackFile();
}
