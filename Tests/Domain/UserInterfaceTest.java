
package Ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

public class UserInterfaceTest {

    private InputStream originalInput;
    private PrintStream originalOutput;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setup() {
        originalInput = System.in;
        originalOutput = System.out;

        output = new ByteArrayOutputStream();

        System.setOut(new PrintStream(
                output, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void cleanup() {
        System.setIn(originalInput);
        System.setOut(originalOutput);
    }

    private UserInterface opretUI(String input) {

        System.setIn(new ByteArrayInputStream(
                input.getBytes(StandardCharsets.UTF_8)));

        return new UserInterface();
    }

    @Test
    void testFornavnMedEtBogstavGodkendes() {

        String input =
                "H\n" +
                        "Boss\n" +
                        "Greve\n" +
                        "15-05-2005\n" +
                        "3\n" +
                        "07-12-2026\n" +
                        "H Boss\n";

        UserInterface ui = opretUI(input);

        ui.addMedlem();
        ui.FindMedlem();

        String resultat = output.toString(StandardCharsets.UTF_8);

        assertTrue(resultat.contains("Medlemmet er oprettet!"));
        assertTrue(resultat.contains("medlem navn: H Boss"));
    }

    @Test
    void testEfternavnMedEtBogstavAfvises() {

        String input =
                "Peter\n" +
                        "A\n" +
                        "Hansen\n" +
                        "Køge\n" +
                        "15-05-2005\n" +
                        "3\n" +
                        "07-12-2026\n" +
                        "Peter Hansen\n";

        UserInterface ui = opretUI(input);

        ui.addMedlem();
        ui.FindMedlem();

        String resultat = output.toString(StandardCharsets.UTF_8);

        assertTrue(resultat.contains(
                "Efternavn eller kælenavn skal indeholde mindst 2 bogstaver"));

        assertTrue(resultat.contains("medlem navn: Peter Hansen"));
    }

    @Test
    void testTalSomFornavnAfvises() {

        String input =
                "123\n" +
                        "Sara\n" +
                        "Jensen\n" +
                        "Greve\n" +
                        "15-05-2005\n" +
                        "3\n" +
                        "07-12-2026\n" +
                        "Sara Jensen\n";

        UserInterface ui = opretUI(input);

        ui.addMedlem();
        ui.FindMedlem();

        String resultat = output.toString(StandardCharsets.UTF_8);

        assertTrue(resultat.contains(
                "Fornavnet skal indeholde bogstaver"));

        assertTrue(resultat.contains("medlem navn: Sara Jensen"));
    }

    @Test
    void testSletMedlemEfterMedlemsnummer() {

        String input =
                "Peter\n" +
                        "Hansen\n" +
                        "Køge\n" +
                        "15-05-2005\n" +
                        "3\n" +
                        "07-12-2026\n" +
                        "1\n" +
                        "ja\n" +
                        "Peter Hansen\n";

        UserInterface ui = opretUI(input);

        ui.addMedlem();
        ui.removeMedlem();
        ui.FindMedlem();

        String resultat = output.toString(StandardCharsets.UTF_8);

        assertTrue(resultat.contains("Medlemmet er slettet!"));
        assertTrue(resultat.contains("medlem er ikke fundet"));
    }
}
