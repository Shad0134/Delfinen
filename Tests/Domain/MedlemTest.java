
package Domain;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class MedlemTest {

    @Test
    void testOpretMedlem() {

        LocalDate dato = LocalDate.of(2005, 5, 15);

        Medlem medlem = new Medlem(
                "Peter",
                "Køge",
                1,
                dato,
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        assertNotNull(medlem);
    }

    @Test
    void testMedlemmetsNavn() {

        Medlem medlem = new Medlem(
                "Peter", "Køge", 1,
                LocalDate.of(2005, 5, 15),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        assertEquals("Peter", medlem.getName());
    }

    @Test
    void testOpretJuniorMedlem() {

        Medlem medlem = new Medlem(
                "Sara", "Greve", 2,
                LocalDate.now().minusYears(17),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        assertNotNull(medlem);
        assertEquals(17, medlem.age());
    }

    @Test
    void testToForskelligeMedlemmer() {

        Medlem medlem1 = new Medlem(
                "Peter", "Køge", 1,
                LocalDate.of(2005, 5, 15),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        Medlem medlem2 = new Medlem(
                "Sara", "Greve", 2,
                LocalDate.of(2008, 8, 20),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        assertNotSame(medlem1, medlem2);
        assertEquals("Peter", medlem1.getName());
        assertEquals("Sara", medlem2.getName());
    }

    @Test
    void testNytMedlemskabIkkeBetalt() {

        Medlem medlem = new Medlem(
                "Peter",
                "Køge",
                1,
                LocalDate.of(2005, 5, 15),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        assertFalse(medlem.isPaid());
    }

    @Test
    void testBedsteTræningstid() {

        Medlem medlem = new Medlem(
                "Sara", "Greve", 2,
                LocalDate.of(2010, 5, 15),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        medlem.addDisciplin(SvømmeDisciplin.CRAWL);

        medlem.registrerTræningsTid(
                SvømmeDisciplin.CRAWL, 65.0, LocalDate.now());

        medlem.registrerTræningsTid(
                SvømmeDisciplin.CRAWL, 60.0, LocalDate.now());

        medlem.registrerTræningsTid(
                SvømmeDisciplin.CRAWL, 70.0, LocalDate.now());

        assertEquals(
                60.0,
                medlem.getBedsteTræningsresultater()
                        .get(0).getSvømmeTid(),
                0.001
        );

        assertEquals(
                1,
                medlem.getBedsteTræningsresultater().size()
        );
    }

    @Test
    void testRegistrerStævneresultat() {

        Medlem medlem = new Medlem(
                "Sara", "Greve", 2,
                LocalDate.of(2010, 5, 15),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        medlem.addDisciplin(SvømmeDisciplin.CRAWL);

        medlem.registrerStævneResultat(
                58.5,
                SvømmeDisciplin.CRAWL,
                100,
                2,
                LocalDate.now(),
                "Køge Cup"
        );

        assertEquals(1, medlem.getStævneresultater().size());

        assertEquals(
                "Køge Cup",
                medlem.getStævneresultater()
                        .get(0).getStævneNavn()
        );

        assertEquals(
                2,
                medlem.getStævneresultater()
                        .get(0).getPlacering()
        );
    }

    @Test
    void testLangsommereTidBevarerRekordOgDato() {

        Medlem medlem = new Medlem(
                "Sara", "Greve", 1,
                LocalDate.of(2010, 5, 15),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        medlem.addDisciplin(SvømmeDisciplin.CRAWL);

        LocalDate førsteDato = LocalDate.now().minusDays(2);
        LocalDate andenDato = LocalDate.now();

        medlem.registrerTræningsTid(
                SvømmeDisciplin.CRAWL, 60.0, førsteDato);

        medlem.registrerTræningsTid(
                SvømmeDisciplin.CRAWL, 65.0, andenDato);

        TræningsResultat bedste =
                medlem.getBedsteTræningsresultater().get(0);

        assertEquals(60.0, bedste.getSvømmeTid(), 0.001);
        assertEquals(førsteDato, bedste.getDato());
    }

    @Test
    void testToForskelligeDiscipliner() {

        Medlem medlem = new Medlem(
                "Ali", "Køge", 2,
                LocalDate.of(2008, 3, 10),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        medlem.addDisciplin(SvømmeDisciplin.CRAWL);
        medlem.addDisciplin(SvømmeDisciplin.BUTTERFLY);

        medlem.registrerTræningsTid(
                SvømmeDisciplin.CRAWL, 60.0, LocalDate.now());

        medlem.registrerTræningsTid(
                SvømmeDisciplin.BUTTERFLY, 75.0, LocalDate.now());

        assertEquals(2, medlem.getBedsteTræningsresultater().size());
    }

    @Test
    void testTræningstidUdenDisciplin() {

        Medlem medlem = new Medlem(
                "Peter", "Greve", 3,
                LocalDate.of(2010, 4, 12),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        assertThrows(IllegalArgumentException.class, () -> {
            medlem.registrerTræningsTid(
                    SvømmeDisciplin.CRAWL,
                    60.0,
                    LocalDate.now()
            );
        });
    }

    @Test
    void testNegativTræningstid() {

        Medlem medlem = new Medlem(
                "Emma", "Køge", 4,
                LocalDate.of(2010, 6, 20),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        medlem.addDisciplin(SvømmeDisciplin.CRAWL);

        assertThrows(IllegalArgumentException.class, () -> {
            medlem.registrerTræningsTid(
                    SvømmeDisciplin.CRAWL,
                    -30.0,
                    LocalDate.now()
            );
        });

        assertTrue(medlem.getBedsteTræningsresultater().isEmpty());
    }

    @Test
    void testMotionistKanIkkeRegistrereStævne() {

        Medlem medlem = new Medlem(
                "Jonas", "Køge", 5,
                LocalDate.of(2005, 8, 10),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        assertThrows(IllegalArgumentException.class, () -> {
            medlem.registrerStævneResultat(
                    55.0,
                    SvømmeDisciplin.CRAWL,
                    100,
                    1,
                    LocalDate.now(),
                    "Køge Cup"
            );
        });
    }

    @Test
    void testMotionistKanIkkeRegistrereStævneResultat() {

        Medlem medlem = new Medlem(
                "Peter", "Køge", 1,
                LocalDate.of(2000, 5, 15),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        assertThrows(IllegalArgumentException.class, () -> {
            medlem.registrerStævneResultat(
                    60.0, SvømmeDisciplin.CRAWL,
                    100, 1, LocalDate.now(), "Køge Cup");
        });

        assertTrue(medlem.getStævneresultater().isEmpty());
    }

    @Test
    void testUgyldigStævnetidAfvises() {

        Medlem medlem = new Medlem(
                "Sara", "Greve", 2,
                LocalDate.of(2010, 5, 15),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        medlem.addDisciplin(SvømmeDisciplin.CRAWL);

        assertThrows(IllegalArgumentException.class, () -> {
            medlem.registrerStævneResultat(
                    -20.0, SvømmeDisciplin.CRAWL,
                    100, 1, LocalDate.now(), "Køge Cup");
        });

        assertTrue(medlem.getStævneresultater().isEmpty());
    }

    @Test
    void testMotionistBliverKonkurrencesvømmer() {

        Medlem medlem = new Medlem(
                "Peter", "Køge", 1,
                LocalDate.of(2005, 5, 15),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        boolean tilføjet = medlem.tilmeldKonkurrenceDisciplin(
                SvømmeDisciplin.CRAWL);

        assertTrue(tilføjet);

        assertEquals(
                ActivityType.KONKURRENCESVØMMER,
                medlem.getActivityType()
        );

        assertTrue(
                medlem.getDiscipliner().contains(SvømmeDisciplin.CRAWL)
        );
    }

}
