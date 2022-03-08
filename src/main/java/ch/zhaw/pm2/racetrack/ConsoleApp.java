package ch.zhaw.pm2.racetrack;

public class ConsoleApp {
    private TextUI textUI;

    public static void main(String args[]){
        System.out.println("Hello World!");

        new ConsoleApp().run();
        // TODO: startet den GameController
    }

    private void run() {
        setup();
    }

    private void setup() {
        textUI = new TextUI();
        textUI.printWelcome();
        textUI.endTextTerminal();
    }

}
