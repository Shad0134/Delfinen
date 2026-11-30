import Controller.Controller;
import Domain.Medlem;
import Ui.UserInterface;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Controller controller = new Controller();
        UserInterface ui = new UserInterface();
        ui.startProgram();
    }
}
