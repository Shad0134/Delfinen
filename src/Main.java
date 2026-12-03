import Controller.Controller;

import Ui.UserInterface;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        new Controller();
        UserInterface ui = new UserInterface();
        ui.startProgram();
    }
}
