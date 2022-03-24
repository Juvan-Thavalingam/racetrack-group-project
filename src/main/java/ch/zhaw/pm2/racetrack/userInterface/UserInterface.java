package ch.zhaw.pm2.racetrack.userInterface;

import ch.zhaw.pm2.racetrack.PositionVector.*;
import ch.zhaw.pm2.racetrack.given.ConfigSpecification.*;

import java.io.File;

public interface UserInterface {
    boolean newGame();

    void closeTerminal();

    void printMessage(PrintType type, String key);

    void printTrack(String track);

    void clearTerminal();

    StrategyType selectStrategyType(char carId);

    Direction selectDirection();

    File selectFile(FileType fileType);
}
