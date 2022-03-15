package ch.zhaw.pm2.racetrack.userInterface;


import ch.zhaw.pm2.racetrack.given.ConfigSpecification;

public class UserInterface {
    private final Terminal terminal;

    public UserInterface() {
        terminal = new Terminal();
    }

    public void printMessage(ConfigSpecification.PrintType type, String key) {
        switch (type) {
            case INSTRUCTION -> terminal.printInstructionMessage(key);
            case INFORMATION -> terminal.printInformationMessage(key);
            case ERROR -> terminal.printErrorMessage(key);
        }
    }
}
