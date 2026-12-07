
package Ui;

import Controller.Controller;
import Domain.ActivityType;
import Domain.Medlem;
import Domain.SvømmeDisciplin;
import Domain.TræningsResultat;
import Domain.StævneResultat;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.zip.DataFormatException;

public class UserInterface {

    private Controller controller;
    private Scanner scanner;

    public UserInterface() {
        controller = new Controller();
        scanner = new Scanner(System.in);
    }


    public void menu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("1 : add Medlem");
            System.out.println("2 : remove Medlem");
            System.out.println("3 : Find Medlem");
            System.out.println("4 : List Over medlemer");
            System.out.println("5 : afslut programet");
            System.out.println("6 : totalindkomst for svømmeklubben");
            System.out.println("7 : Vis juniorhold");
            System.out.println("8 : Vis seniorhold");
            System.out.println("9 : Registrer træningstid");
            System.out.println("10 : Registrer kontingentbetaling");
            System.out.println("11 : vis restance");
            System.out.println("12 : Registrer stævneresultat");
            System.out.println("13 : Vis top 5 svømmere");
            System.out.println("14 : Vis alle stævneresultater");
            System.out.println("15 : Rediger medlem");
            System.out.println("16 : Tilføj svømmedisciplin");
            System.out.println(">");


            try {
                String input = læsInput();
                switch (input) {
                    case "1":
                        addMedlem();
                        break;
                    case "2":
                        removeMedlem();
                        break;
                    case "3":
                        FindMedlem();
                        break;
                    case "4":
                        ListOverMedlemmer();
                        break;
                    case "5":
                        exit = true;
                        break;
                    case "6":
                        totalIndkomst();
                        break;
                    case "7":
                        visJuniorhold();
                        break;

                    case "8":
                        visSeniorhold();
                        break;
                    case "9":
                        registrerTræningsTid();
                        break;
                    case "10":
                        registrerKontingentbetaling();
                        break;
                    case "11":
                        visRestance();
                        break;
                    case "12":
                        registrerStævneResultat();
                        break;
                    case "13":
                        visTop5();
                        break;
                    case "14":
                        visAlleStævneresultater();
                        break;
                    case "15":
                        redigerMedlem();
                        break;
                    case "16":
                        tilmeldKonkurrenceDisciplin();
                        break;

                }
            }catch(AnnulleretException e){
                System.out.println("Handlingen blev annulleret.");
                System.out.println("Tilbage til hovedmenuen.");

            }
        }
    }


    public void addMedlem() {
        System.out.println("her kan du operete en ny medlem");

        String fornavn;

        while (true) {
            try {
                System.out.println("Indtast fornavn:");
                fornavn = læsInput().trim();

                if (!erGyldigtNavn(fornavn, 1)) {
                    throw new IllegalArgumentException(
                            "Fornavnet skal indeholde bogstaver.");
                }

                break;

            } catch (IllegalArgumentException e) {
                System.out.println("Fejl: " + e.getMessage());
                System.out.println("Prøv igen.");
            }
        }

        String efternavn;

        while (true) {
            try {
                System.out.println("Indtast efternavn eller kælenavn:");
                efternavn = læsInput().trim();

                if (!erGyldigtNavn(efternavn, 2)) {
                    throw new IllegalArgumentException(
                            "Efternavn eller kælenavn skal indeholde mindst 2 bogstaver.");
                }

                break;

            } catch (IllegalArgumentException e) {
                System.out.println("Fejl: " + e.getMessage());
                System.out.println("Prøv igen.");
            }
        }

        String name = fornavn + " " + efternavn;


        String address;

        while (true) {
            try {
                System.out.println("Hvad er adressen?");
                address = læsInput().trim();

                if (address.isBlank()) {
                    throw new IllegalArgumentException(
                            "Adressen må ikke være tom.");
                }

                break;

            } catch (IllegalArgumentException e) {
                System.out.println("Fejl: " + e.getMessage());
                System.out.println("Prøv igen.");
            }
        }


        LocalDate birthdate;
        while (true) {

            try {

                System.out.println("hvad er fødselsdag dato (dd-MM-yyyy)");

                DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                birthdate = LocalDate.parse(læsInput(), formatter1);

                break;
            } catch (DateTimeParseException e) {
                System.out.println("datoen skal være dd-MM-yyyy");
            }
        }
        ActivityType activityType;

        while (true) {

            System.out.println("typen af aktivity");
            System.out.println("1:PASSIVE");
            System.out.println("3:MOTIONIST");
            System.out.println("4:KONKURRENCESVØMMER");
            System.out.println("5:SENIOR");
            System.out.println("6:JUNIOR");
            String inPut = læsInput();
            switch (inPut) {
                case "passive", "PASSIVE", "1", "Passive" -> {
                    activityType = ActivityType.PASSIVE;
                    System.out.println("PASSIVE");
                }

                case "MOTIONIST", "motionist", "Motionist", "3" -> {
                    activityType = ActivityType.MOTIONIST;
                    System.out.println("MOTIONIST");
                }
                case "KONKURRENCESVØMMER", "Konkurrencesvømmer", "konkurrencesvømmer", "4" -> {
                    activityType = ActivityType.KONKURRENCESVØMMER;
                    System.out.println("KONKURRENCESVØMMER");
                }
                case "SENIOR", "senior", "Senior", "5" -> {
                    activityType = ActivityType.SENIOR;
                    System.out.println("SENIOR");
                }
                case "JUNIOR", "Junior", "junior", "6" -> {
                    activityType = ActivityType.JUNIOR;
                    System.out.println("JUNIOR");
                }
                default -> {
                    System.out.println("Indtast et valg fra listen");
                    continue;
                }

            }

            break;

        }


        LocalDate registrationDato;
        while (true) {

            try {


                System.out.println(" hvad er registreringdato (dd-MM-yyyy)");

                DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd-MM-yyyy");

                registrationDato = LocalDate.parse(læsInput(), formatter2);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("datoen skal være dd-MM-yyyy");
            }

        }

        ArrayList<SvømmeDisciplin> valgteDiscipliner = new ArrayList<>();

        if (activityType == ActivityType.KONKURRENCESVØMMER) {
            valgteDiscipliner = vælgDiscipliner();
        }

        Medlem nytMedlem = controller.addMedlem(
                name, address, birthdate, activityType, registrationDato);

        for (SvømmeDisciplin disciplin : valgteDiscipliner) {
            nytMedlem.addDisciplin(disciplin);
        }

        System.out.println("Medlemmet er oprettet!");
        System.out.println("Medlemsnummer: " + nytMedlem.getMembershipNumber());
        System.out.println("Discipliner: " + nytMedlem.getDiscipliner());

    }


    public void removeMedlem() {

        try {
            System.out.println("Indtast medlemsnummeret på det medlem, du vil slette:");

            int medlemsnummer =
                    Integer.parseInt(læsInput());

            Medlem medlem = controller.findMedlem(medlemsnummer);

            if (medlem == null) {
                System.out.println("Medlemmet findes ikke.");
                return;
            }

            System.out.println("Medlem fundet: " + medlem.getName());

            System.out.println("Er du sikker på, at du vil slette medlemmet? (ja/nej)");
            String svar = læsInput();

            if (!svar.equalsIgnoreCase("ja")) {
                System.out.println("Sletning annulleret.");
                return;
            }

            boolean slettet = controller.removeMedlem(medlemsnummer);

            if (slettet) {
                System.out.println("Medlemmet er slettet!");
            } else {
                System.out.println("Medlemmet kunne ikke slettes.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Fejl: Du skal indtaste et gyldigt medlemsnummer.");
        }
    }



    public void FindMedlem() {
        System.out.println("indtast  venligst medlems navn ");
        String navn;
        navn = læsInput();

        for (Medlem medlem : controller.getMedlemmer()) {
            if (medlem.getName().equalsIgnoreCase(navn)) {
                System.out.println("medlem navn: " + medlem.getName() + " medlems nummer: " + medlem.getMembershipNumber() + " aktivitis type: " + medlem.getActivityType());
                return;
            }
        }
        System.out.println("medlem er ikke fundet");
    }


    public void ListOverMedlemmer() {

        System.out.println("LISTE OVER ALLE MEDLEMMER");
        System.out.println("------------------------------");

        for (Medlem medlem : controller.getMedlemmer()) {

            System.out.println("Medlemsnummer: " + medlem.getMembershipNumber());
            System.out.println("Navn: " + medlem.getName());
            System.out.println("Aktivitetstype: " + medlem.getActivityType());

            if (medlem.getDiscipliner().isEmpty()) {
                System.out.println("Discipliner: Ingen");
            } else {
                System.out.println("Discipliner:");

                for (SvømmeDisciplin disciplin : medlem.getDiscipliner()) {
                    System.out.println("- " + disciplin);
                }
            }

            System.out.println("------------------------------");
        }
    }


    public void visJuniorhold() {

        System.out.println("JUNIORHOLD");

        ArrayList<Medlem> juniorer =
                controller.getJuniorKonkurrencesvømmere();

        visHold(juniorer);
    }

    public void visSeniorhold() {

        System.out.println("SENIORHOLD");

        ArrayList<Medlem> seniorer =
                controller.getSeniorKonkurrencesvømmere();

        visHold(seniorer);
    }

    private void visHold(ArrayList<Medlem> hold) {

        if (hold.isEmpty()) {
            System.out.println("Ingen konkurrencesvømmere på holdet.");
            return;
        }

        for (Medlem medlem : hold) {

            System.out.println("Navn: " + medlem.getName());
            System.out.println("Alder: " + medlem.age());
            System.out.println("Medlemsnr: "
                    + medlem.getMembershipNumber());

            System.out.println("Discipliner:");

            for (SvømmeDisciplin disciplin : medlem.getDiscipliner()) {
                System.out.println("- " + disciplin);
            }
        }

    }

    private ArrayList<SvømmeDisciplin> vælgDiscipliner() {

        ArrayList<SvømmeDisciplin> valgte = new ArrayList<>();

        while (true) {
            System.out.println("Vælg svømmedisciplin:");
            System.out.println("1: Butterfly");
            System.out.println("2: Crawl");
            System.out.println("3: Rygcrawl");
            System.out.println("4: Brystsvømning");
            System.out.println("0: Færdig");

            String valg = læsInput();
            SvømmeDisciplin disciplin;

            switch (valg) {
                case "1":
                    disciplin = SvømmeDisciplin.BUTTERFLY;
                    break;
                case "2":
                    disciplin = SvømmeDisciplin.CRAWL;
                    break;
                case "3":
                    disciplin = SvømmeDisciplin.RYGCRAWL;
                    break;
                case "4":
                    disciplin = SvømmeDisciplin.BRYSTSVØMNING;
                    break;
                case "0":
                    if (valgte.isEmpty()) {
                        System.out.println("Vælg mindst én disciplin.");
                        continue;
                    }
                    return valgte;
                default:
                    System.out.println("Ugyldigt valg.");
                    continue;
            }

            if (!valgte.contains(disciplin)) {
                valgte.add(disciplin);
                System.out.println(disciplin + " tilføjet.");
            } else {
                System.out.println("Disciplinen er allerede valgt.");
            }
        }
    }


    public void totalIndkomst() {

        System.out.println("Svømmeklubens indtjeninger: " + controller.getTotalIndkomst() + " dkk");

    }

    public void startProgram() throws FileNotFoundException {
        System.out.println("venligst vælg fra menuen");

        controller.readFile();
        menu();
        controller.saveMedlem();
    }

    public void visKontingenter() {
        for (Medlem medlem : controller.getMedlemmer()) {
            System.out.println(medlem.getName() + "\n" + medlem.beregnKontingent());

        }
    }


    public void registrerKontingentbetaling() {

        try {
            System.out.println("Indtast medlemsnummer:");

            int medlemsNummer =
                    Integer.parseInt(læsInput());

            boolean registrerBetaling =
                    controller.registerBetaling(medlemsNummer);

            if (registrerBetaling) {
                System.out.println(
                        "Årets kontingent er registreret som betalt.");
            } else {
                System.out.println("Ukendt medlemsnummer.");
            }

        } catch (NumberFormatException e) {
            System.out.println(
                    "Fejl: Du skal indtaste et gyldigt medlemsnummer.");
        }
    }

    public void visRestance() {
        ArrayList<Medlem> manglerBetaling = controller.getRestance();
        if (manglerBetaling.isEmpty()) {
            System.out.println("Ingen medlemer i restance.");
        } else {
            for (Medlem medlem : manglerBetaling) {
                System.out.println("Medlemsnummer: " + medlem.getMembershipNumber());
                System.out.println("Navn: " + medlem.getName());
                System.out.println("Skyldigt beløb: " + medlem.beregnKontingent() + "kr");
                System.out.println("------------------------------");
            }
        }
    }

// TODO: Indtast medlemsoplysninger
// TODO: Vis alle medlemmer

    public void registrerTræningsTid() {

        try {
            System.out.println("Indtast medlemsnummer:");
            int medlemsnummer =
                    Integer.parseInt(læsInput());

            System.out.println("Vælg disciplin:");
            System.out.println("1: Butterfly");
            System.out.println("2: Crawl");
            System.out.println("3: Rygcrawl");
            System.out.println("4: Brystsvømning");

            int valg = Integer.parseInt(læsInput());

            SvømmeDisciplin disciplin;

            switch (valg) {
                case 1:
                    disciplin = SvømmeDisciplin.BUTTERFLY;
                    break;
                case 2:
                    disciplin = SvømmeDisciplin.CRAWL;
                    break;
                case 3:
                    disciplin = SvømmeDisciplin.RYGCRAWL;
                    break;
                case 4:
                    disciplin = SvømmeDisciplin.BRYSTSVØMNING;
                    break;
                default:
                    System.out.println("Ugyldig disciplin.");
                    return;
            }

            System.out.println("Indtast tid i sekunder:");
            double tid = Double.parseDouble(
                    læsInput().replace(",", "."));

            System.out.println("Indtast dato (dd-MM-yyyy):");

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy");

            LocalDate dato = LocalDate.parse(
                    læsInput(), formatter);

            controller.registrerTræningsTid(
                    medlemsnummer, disciplin, tid, dato);

            System.out.println("Træningstid registreret!");
            System.out.println(
                    "Kun hurtigere tider erstatter den bedste tid.");

        } catch (DateTimeParseException e) {
            System.out.println("Ugyldig dato. Brug dd-MM-yyyy.");

        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }

    }


    public void registrerStævneResultat() {

        try {
            System.out.println("Indtast medlemsnummer:");
            int medlemsnummer = Integer.parseInt(læsInput());

            Medlem medlem = controller.findMedlem(medlemsnummer);

            if (medlem == null) {
                System.out.println("Medlemmet findes ikke.");
                return;
            }

            if (medlem.getActivityType() != ActivityType.KONKURRENCESVØMMER) {
                System.out.println("Kun konkurrencesvømmere kan registrere stævneresultater.");
                return;
            }

            System.out.println("Vælg disciplin:");
            System.out.println("1: Butterfly");
            System.out.println("2: Crawl");
            System.out.println("3: Rygcrawl");
            System.out.println("4: Brystsvømning");

            String valg = læsInput();
            SvømmeDisciplin disciplin;

            switch (valg) {
                case "1":
                    disciplin = SvømmeDisciplin.BUTTERFLY;
                    break;
                case "2":
                    disciplin = SvømmeDisciplin.CRAWL;
                    break;
                case "3":
                    disciplin = SvømmeDisciplin.RYGCRAWL;
                    break;
                case "4":
                    disciplin = SvømmeDisciplin.BRYSTSVØMNING;
                    break;
                default:
                    System.out.println("Ugyldig disciplin.");
                    return;
            }

            System.out.println("Indtast svømmetid i sekunder:");
            double tid = Double.parseDouble(
                    læsInput().replace(",", "."));

            System.out.println("Indtast distance i meter:");
            int distance = Integer.parseInt(læsInput());

            System.out.println("Indtast placering:");
            int placering = Integer.parseInt(læsInput());

            System.out.println("Indtast dato (dd-MM-yyyy):");
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy");

            LocalDate dato = LocalDate.parse(
                    læsInput(), formatter);

            System.out.println("Indtast stævnenavn:");
            String stævnenavn = læsInput();

            controller.registrerStævneResultat(
                    medlemsnummer,
                    tid,
                    disciplin,
                    distance,
                    placering,
                    dato,
                    stævnenavn
            );

            System.out.println("Stævneresultatet er registreret!");

        } catch (DateTimeParseException e) {
            System.out.println("Fejl: Datoen skal være dd-MM-yyyy.");

        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }

    public void visTop5() {

        System.out.println("Vælg hold:");
        System.out.println("1: Juniorhold");
        System.out.println("2: Seniorhold");

        String holdValg = læsInput();

        boolean junior;

        if (holdValg.equals("1")) {
            junior = true;
        } else if (holdValg.equals("2")) {
            junior = false;
        } else {
            System.out.println("Ugyldigt hold.");
            return;
        }

        System.out.println("Vælg disciplin:");
        System.out.println("1: Butterfly");
        System.out.println("2: Crawl");
        System.out.println("3: Rygcrawl");
        System.out.println("4: Brystsvømning");

        String valg = læsInput();

        SvømmeDisciplin disciplin;

        switch (valg) {
            case "1":
                disciplin = SvømmeDisciplin.BUTTERFLY;
                break;
            case "2":
                disciplin = SvømmeDisciplin.CRAWL;
                break;
            case "3":
                disciplin = SvømmeDisciplin.RYGCRAWL;
                break;
            case "4":
                disciplin = SvømmeDisciplin.BRYSTSVØMNING;
                break;
            default:
                System.out.println("Ugyldig disciplin.");
                return;
        }

        ArrayList<TræningsResultat> top5 =
                controller.getTop5(disciplin, junior);

        System.out.println("TOP 5");
        System.out.println("Hold: " +
                (junior ? "Junior" : "Senior"));
        System.out.println("Disciplin: " + disciplin);

        if (top5.isEmpty()) {
            System.out.println("Ingen træningsresultater fundet.");
            return;
        }

        int placering = 1;

        for (TræningsResultat resultat : top5) {

            Medlem medlem = resultat.getMedlem();

            System.out.println(
                    placering + ". " + medlem.getName()
                            + " | Medlemsnr: " + medlem.getMembershipNumber()
                            + " | Tid: " + resultat.getSvømmeTid() + " sek."
                            + " | Dato: " + resultat.getDato()
            );

            placering++;
        }
    }

    public void visAlleStævneresultater() {

        System.out.println("ALLE STÆVNERESULTATER");

        boolean fundet = false;

        for (Medlem medlem : controller.getMedlemmer()) {

            for (StævneResultat resultat : medlem.getStævneresultater()) {
                System.out.println("------------------------");

                System.out.println("Medlemsnummer: " + medlem.getMembershipNumber());
                System.out.println("Navn: " + medlem.getName());
                System.out.println("Stævne: " + resultat.getStævneNavn());
                System.out.println("Dato: " + resultat.getDato());
                System.out.println("Disciplin: " + resultat.getSvømmeDisciplin());
                System.out.println("Distance: " + resultat.getDistance() + " meter");
                System.out.println("Tid: " + resultat.getSvømmeTid() + " sek.");
                System.out.println("Placering: " + resultat.getPlacering());
                System.out.println("------------------------");

                fundet = true;
            }
        }

        if (!fundet) {
            System.out.println("Ingen stævneresultater registreret.");
        }
    }

    public void redigerMedlem() {

        try {
            System.out.println("Indtast medlemsnummer:");
            int medlemsnummer = Integer.parseInt(læsInput());

            Medlem medlem = controller.findMedlem(medlemsnummer);

            if (medlem == null) {
                System.out.println("Medlemmet findes ikke.");
                return;
            }

            System.out.println("Redigerer: " + medlem.getName());
            System.out.println("Tryk Enter for at beholde den gamle værdi.");

            System.out.println("Nuværende navn: " + medlem.getName());
            System.out.println("Nyt navn:");
            String navn = læsInput();

            if (navn.isBlank()) {
                navn = medlem.getName();
            }

            System.out.println("Nuværende adresse: " + medlem.getAddress());
            System.out.println("Ny adresse:");
            String adresse = læsInput();

            if (adresse.isBlank()) {
                adresse = medlem.getAddress();
            }

            System.out.println("Nuværende fødselsdato: " + medlem.getBirthdate());
            System.out.println("Ny fødselsdato (dd-MM-yyyy):");

            String datoInput = læsInput();

            LocalDate fødselsdato = medlem.getBirthdate();

            if (!datoInput.isBlank()) {
                DateTimeFormatter formatter =
                        DateTimeFormatter.ofPattern("dd-MM-yyyy");

                fødselsdato = LocalDate.parse(datoInput, formatter);
            }

            boolean redigeret = controller.redigerMedlem(
                    medlemsnummer, navn, adresse, fødselsdato);

            if (redigeret) {
                System.out.println("Medlemmets oplysninger er opdateret!");
            } else {
                System.out.println("Medlemmet findes ikke.");
            }

        } catch (DateTimeParseException e) {
            System.out.println("Ugyldig dato. Brug dd-MM-yyyy.");

        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }

    public void tilmeldKonkurrenceDisciplin() {

        try {
            System.out.println("Indtast medlemsnummer:");
            int medlemsnummer =
                    Integer.parseInt(læsInput());

            Medlem medlem = controller.findMedlem(medlemsnummer);

            if (medlem == null) {
                System.out.println("Medlemmet findes ikke.");
                return;
            }

            System.out.println("Navn: " + medlem.getName());
            System.out.println("Aktivitetstype: " + medlem.getActivityType());
            System.out.println("Discipliner: " + medlem.getDiscipliner());

            if (medlem.getActivityType() == ActivityType.PASSIVE) {
                System.out.println(
                        "Passive medlemmer kan ikke tilmeldes konkurrencesvømning.");
                return;
            }

            boolean opgradering =
                    medlem.getActivityType() != ActivityType.KONKURRENCESVØMMER;

            if (opgradering) {

                System.out.println(
                        "Vil du ændre medlemmet til konkurrencesvømmer? (ja/nej)");

                String svar = læsInput().trim();

                if (!svar.equalsIgnoreCase("ja")) {
                    System.out.println("Ændring annulleret.");
                    return;
                }
            }

            System.out.println("Vælg disciplin:");
            System.out.println("1: Butterfly");
            System.out.println("2: Crawl");
            System.out.println("3: Rygcrawl");
            System.out.println("4: Brystsvømning");
            System.out.println("0: Annuller");

            String valg = læsInput();
            SvømmeDisciplin disciplin;

            switch (valg) {
                case "1":
                    disciplin = SvømmeDisciplin.BUTTERFLY;
                    break;
                case "2":
                    disciplin = SvømmeDisciplin.CRAWL;
                    break;
                case "3":
                    disciplin = SvømmeDisciplin.RYGCRAWL;
                    break;
                case "4":
                    disciplin = SvømmeDisciplin.BRYSTSVØMNING;
                    break;
                case "0":
                    System.out.println("Ændring annulleret.");
                    return;
                default:
                    System.out.println("Ugyldig disciplin.");
                    return;
            }

            boolean tilføjet = controller.tilmeldKonkurrenceDisciplin(
                    medlemsnummer, disciplin);

            if (!tilføjet) {
                System.out.println(
                        "Medlemmet er allerede tilmeldt disciplinen.");
                return;
            }

            if (opgradering) {
                System.out.println(
                        "Medlemmet er nu konkurrencesvømmer!");
            }

            System.out.println(disciplin + " er tilføjet.");
            System.out.println(
                    "Nuværende discipliner: " + medlem.getDiscipliner());

        } catch (NumberFormatException e) {
            System.out.println(
                    "Fejl: Du skal indtaste et gyldigt medlemsnummer.");

        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }



    private String læsInput() {

        String input = scanner.nextLine();

        if (input.trim().equalsIgnoreCase("annuller")) {
            throw new AnnulleretException();
        }

        return input;
    }
    private static class AnnulleretException
            extends RuntimeException {
    }


    private boolean erGyldigtNavn(String navn, int minimum) {

        if (navn.length() < minimum) {
            return false;
        }

        for (int i = 0; i < navn.length(); i++) {

            if (!Character.isLetter(navn.charAt(i))) {
                return false;
            }
        }

        return true;
    }

}
