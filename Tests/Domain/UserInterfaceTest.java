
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

    // Hjælpemetode til at simulere brugerens input
    private UserInterface opretUI(String input) {

        System.setIn(new ByteArrayInputStream(
                input.getBytes(StandardCharsets.UTF_8)));

        return new UserInterface();
    }

    // Hjælpemetode til at teste hovedmenuen
    private String kørMenu(String input) {

        UserInterface ui = opretUI(input);

        ui.menu();

        return output.toString(StandardCharsets.UTF_8);
    }

    // TEST 1: Fornavn med ét bogstav godkendes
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

        String resultat =
                output.toString(StandardCharsets.UTF_8);

        assertTrue(resultat.contains(
                "Medlemmet er oprettet!"));

        assertTrue(resultat.contains(
                "medlem navn: H Boss"));
    }

    // TEST 2: Efternavn med ét bogstav afvises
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

        String resultat =
                output.toString(StandardCharsets.UTF_8);

        assertTrue(resultat.contains(
                "Efternavn eller kælenavn skal indeholde mindst 2 bogstaver"));

        assertTrue(resultat.contains(
                "medlem navn: Peter Hansen"));
    }

    // TEST 3: Tal som fornavn afvises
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

        String resultat =
                output.toString(StandardCharsets.UTF_8);

        assertTrue(resultat.contains(
                "Fornavnet skal indeholde bogstaver"));

        assertTrue(resultat.contains(
                "medlem navn: Sara Jensen"));
    }

    // TEST 4: Slet medlem efter medlemsnummer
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

        String resultat =
                output.toString(StandardCharsets.UTF_8);

        assertTrue(resultat.contains(
                "Medlemmet er slettet!"));

        assertTrue(resultat.contains(
                "medlem er ikke fundet"));
    }

    // TEST 5: Annuller ved fornavn
    @Test
    void testAnnullerVedFornavn() {

        String resultat = kørMenu(
                "1\nannuller\n5\n"
        );

        assertTrue(resultat.contains(
                "Handlingen blev annulleret."));

        assertFalse(resultat.contains(
                "Medlemmet er oprettet!"));
    }

    // TEST 6: Fornavn med bogstaver og tal afvises
    @Test
    void testFornavnMedTalBliverAfvist() {

        String resultat = kørMenu(
                "1\nPeter123\nPeter\nJensen\n" +
                        "Hovedgade 12\n01-01-2004\n" +
                        "3\n01-12-2026\n5\n"
        );

        assertTrue(resultat.contains(
                "Fornavnet skal indeholde bogstaver."));

        assertTrue(resultat.contains(
                "Medlemmet er oprettet!"));
    }

    // TEST 7: Efternavn skal have mindst to bogstaver
    @Test
    void testEfternavnSkalHaveToBogstaver() {

        String resultat = kørMenu(
                "1\nA\nB\nBo\n" +
                        "Hovedgade 12\n01-01-2004\n" +
                        "3\n01-12-2026\n4\n5\n"
        );

        assertTrue(resultat.contains(
                "mindst 2 bogstaver"));

        assertTrue(resultat.contains(
                "Navn: A Bo"));
    }

    // TEST 8: Tom adresse afvises
    @Test
    void testTomAdresseBliverAfvist() {

        String resultat = kørMenu(
                "1\nPeter\nJensen\n\n" +
                        "Hovedgade 12\n01-01-2004\n" +
                        "3\n01-12-2026\n5\n"
        );

        assertTrue(resultat.contains(
                "Adressen må ikke være tom."));

        assertTrue(resultat.contains(
                "Medlemmet er oprettet!"));
    }

    // TEST 9: Annuller ved valg af svømmedisciplin
    @Test
    void testAnnullerVedValgAfDisciplin() {

        String resultat = kørMenu(
                "1\nPeter\nJensen\n" +
                        "Hovedgade 12\n01-01-2004\n" +
                        "4\n01-12-2026\n" +
                        "annuller\n5\n"
        );

        assertTrue(resultat.contains(
                "Handlingen blev annulleret."));

        assertFalse(resultat.contains(
                "Medlemmet er oprettet!"));
    }
}
