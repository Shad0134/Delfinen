
package Domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class SvømmeKlubTest {

    @Test
    void testNyKlubErTom() {

        SvømmeKlub klub = new SvømmeKlub();

        assertEquals(0, klub.getMedlemmer().size());
    }

    @Test
    void testRestance() {

        SvømmeKlub klub = new SvømmeKlub();

        Medlem medlem = klub.addMedlem(
                "Peter",
                "Køge",
                LocalDate.of(2000, 5, 15),
                ActivityType.MOTIONIST,
                LocalDate.now().minusYears(2)
        );

        assertEquals(1, klub.getRestance().size());

        medlem.getBetaling().registerPayment();

        assertEquals(0, klub.getRestance().size());
    }

    @Test
    void testTop5Juniorer() {

        SvømmeKlub klub = new SvømmeKlub();

        double[] tider = {60.0, 58.0, 62.0, 55.0, 64.0, 57.0};

        for (int i = 0; i < tider.length; i++) {

            Medlem medlem = klub.addMedlem(
                    "Svømmer " + i,
                    "Greve",
                    LocalDate.now().minusYears(15),
                    ActivityType.KONKURRENCESVØMMER,
                    LocalDate.now()
            );

            medlem.addDisciplin(SvømmeDisciplin.CRAWL);

            medlem.registrerTræningsTid(
                    SvømmeDisciplin.CRAWL,
                    tider[i],
                    LocalDate.now()
            );
        }

        var top5 = klub.getTop5(SvømmeDisciplin.CRAWL, true);

        assertEquals(5, top5.size());
        assertEquals(55.0, top5.get(0).getSvømmeTid());
        assertEquals(57.0, top5.get(1).getSvømmeTid());
        assertEquals(58.0, top5.get(2).getSvømmeTid());
        assertEquals(60.0, top5.get(3).getSvømmeTid());
        assertEquals(62.0, top5.get(4).getSvømmeTid());
    }

    @Test
    void testTop5Seniorer() {

        SvømmeKlub klub = new SvømmeKlub();

        Medlem senior1 = klub.addMedlem(
                "Peter", "Køge",
                LocalDate.of(2000, 1, 1),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        Medlem senior2 = klub.addMedlem(
                "Ali", "Greve",
                LocalDate.of(1999, 1, 1),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        Medlem junior = klub.addMedlem(
                "Sara", "Køge",
                LocalDate.of(2012, 1, 1),
                ActivityType.KONKURRENCESVØMMER,
                LocalDate.now()
        );

        senior1.addDisciplin(SvømmeDisciplin.CRAWL);
        senior2.addDisciplin(SvømmeDisciplin.CRAWL);
        junior.addDisciplin(SvømmeDisciplin.CRAWL);

        senior1.registrerTræningsTid(
                SvømmeDisciplin.CRAWL, 60.0, LocalDate.now());

        senior2.registrerTræningsTid(
                SvømmeDisciplin.CRAWL, 55.0, LocalDate.now());

        junior.registrerTræningsTid(
                SvømmeDisciplin.CRAWL, 40.0, LocalDate.now());

        var top5 = klub.getTop5(SvømmeDisciplin.CRAWL, false);

        assertEquals(2, top5.size());
        assertEquals(55.0, top5.get(0).getSvømmeTid(), 0.001);
        assertEquals(60.0, top5.get(1).getSvømmeTid(), 0.001);
    }

    @Test
    void testTop5UdenResultater() {

        SvømmeKlub klub = new SvømmeKlub();

        var top5 = klub.getTop5(SvømmeDisciplin.CRAWL, true);

        assertTrue(top5.isEmpty());
    }

    @Test
    void testUnikkeMedlemsnumre() {

        SvømmeKlub klub = new SvømmeKlub();

        Medlem medlem1 = klub.addMedlem(
                "Peter", "Køge",
                LocalDate.of(2000, 1, 1),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        Medlem medlem2 = klub.addMedlem(
                "Sara", "Greve",
                LocalDate.of(2005, 1, 1),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        assertNotEquals(
                medlem1.getMembershipNumber(),
                medlem2.getMembershipNumber()
        );
    }

    @Test
    void testSletMedlemEfterMedlemsnummer() {

        SvømmeKlub klub = new SvømmeKlub();

        Medlem medlem1 = klub.addMedlem(
                "Peter", "Køge",
                LocalDate.of(2000, 1, 1),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        Medlem medlem2 = klub.addMedlem(
                "Peter", "Greve",
                LocalDate.of(2005, 1, 1),
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        boolean slettet = klub.removeMedlem(
                medlem2.getMembershipNumber());

        assertTrue(slettet);

        assertEquals(1, klub.getMedlemmer().size());

        assertNotNull(klub.findMedlemById(
                medlem1.getMembershipNumber()));

        assertNull(klub.findMedlemById(
                medlem2.getMembershipNumber()));
    }

}
