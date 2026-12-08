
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
            System.out.println("16 : vis kontingenter");
            System.out.println(">");

            String input = scanner.nextLine();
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
                    visKontingenter();
                    break;
                case "17":
                    showSwimmingResults();
                    break;

            }
        }
    }


    public void addMedlem() {
        System.out.println("her kan du operete en ny medlem");

        String fornavn;

        while (true) {
            try {
                System.out.println("Indtast fornavn:");
                fornavn = scanner.nextLine().trim();

                if (!fornavn.matches("\\p{L}+")) {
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
                efternavn = scanner.nextLine().trim();

                if (!efternavn.matches("\\p{L}{2,}")) {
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

        while (true)
            try {
                System.out.println("hvad er adressen");
                address = scanner.nextLine();
                if (address.isEmpty() || address.matches("[-+]?\\d+")) {
                    throw new IllegalArgumentException("indput skal ikke være tom eller et tal");
                }
                break;
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }

        LocalDate birthdate;
        while (true) {

            try {

                System.out.println("hvad er fødselsdag dato (dd-MM-yyyy)");

                DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                birthdate = LocalDate.parse(scanner.nextLine(), formatter1);

                break;
            } catch (DateTimeParseException e) {
                System.out.println("datoen skal være dd-MM-yyyy");
            }
        }
        ActivityType activityType;


        while (true) {

            System.out.println("Vælg aktivitetstype:");
            System.out.println("1: PASSIVE");
            System.out.println("3: MOTIONIST");
            System.out.println("4: KONKURRENCESVØMMER");

            String valg = scanner.nextLine();

            if (valg.equals("1")) {
                activityType = ActivityType.PASSIVE;
                break;

            } else if (valg.equals("3")) {
                activityType = ActivityType.MOTIONIST;
                break;

            } else if (valg.equals("4")) {
                activityType = ActivityType.KONKURRENCESVØMMER;
                break;

            } else {
                System.out.println("Ugyldigt valg. Prøv igen.");
            }
        }


        LocalDate registrationDato;
        while (true) {

            try {


                System.out.println(" hvad er registreringdato (dd-MM-yyyy)");

                DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd-MM-yyyy");

                registrationDato = LocalDate.parse(scanner.nextLine(), formatter2);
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
                    Integer.parseInt(scanner.nextLine());

            Medlem medlem = controller.findMedlem(medlemsnummer);

            if (medlem == null) {
                System.out.println("Medlemmet findes ikke.");
                return;
            }

            System.out.println("Medlem fundet: " + medlem.getName());

            System.out.println("Er du sikker på, at du vil slette medlemmet? (ja/nej)");
            String svar = scanner.nextLine();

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
        navn = scanner.nextLine();

        for (Medlem medlem : controller.getMedlemmer()) {
            if (medlem.getName().equalsIgnoreCase(navn)) {
                System.out.println("medlem navn: " + medlem.getName() + " medlems nummer: " + medlem.getMembershipNumber() + " aktivitis type: " + medlem.getActivityType());
                return;
            }
        }
        System.out.println("medlem er ikke fundet");
    }

    public void ListOverMedlemmer() {
        System.out.println(" her er der liste over alle mdlemer ");
        System.out.println("------------------------------");
        for (Medlem medlem : controller.getMedlemmer()) {
            System.out.println("Medlemsnummer: " + medlem.getMembershipNumber());
            System.out.println("Navn: " + medlem.getName());
            System.out.println("Alder: " + medlem.age());
            if(medlem.isJunior()){
                System.out.println("Medlemmet er Junior");
            }else {
                System.out.println("Medlemmet er Senior");
            }
            System.out.println("Aktivitetstype : " + medlem.getActivityType());
            System.out.println("Tjekker medlem: " + medlem.getName());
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

            String valg = scanner.nextLine();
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
                    Integer.parseInt(scanner.nextLine());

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

    public void registrerTræningsTid() {

        try {
            System.out.println("Indtast medlemsnummer:");
            int medlemsnummer = Integer.parseInt(scanner.nextLine());

            System.out.println("Vælg disciplin:");
            System.out.println("1: Butterfly");
            System.out.println("2: Crawl");
            System.out.println("3: Rygcrawl");
            System.out.println("4: Brystsvømning");

            int valg = Integer.parseInt(scanner.nextLine());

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
                    scanner.nextLine().replace(",", "."));

            System.out.println("Indtast dato (dd-MM-yyyy):");

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy");

            LocalDate dato = LocalDate.parse(
                    scanner.nextLine(), formatter);

            boolean bedsteTid = controller.registrerTræningsTid(medlemsnummer, disciplin, tid, dato);

            if(bedsteTid){
                System.out.println("Træningstiden er blevet registreret. Det er medlemmets bedste tid");
            }else{
                System.out.println("Træningstiden er ikke registreret. Medlemmet har allerede en hurtigere tid");
            }

        } catch (DateTimeParseException e) {
            System.out.println("Ugyldig dato. Brug dd-MM-yyyy.");

        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }

    }


    public void registrerStævneResultat() {

        try {
            System.out.println("Indtast medlemsnummer:");
            int medlemsnummer = Integer.parseInt(scanner.nextLine());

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

            String valg = scanner.nextLine();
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
                    scanner.nextLine().replace(",", "."));

            System.out.println("Indtast distance i meter:");
            int distance = Integer.parseInt(scanner.nextLine());

            System.out.println("Indtast placering:");
            int placering = Integer.parseInt(scanner.nextLine());

            System.out.println("Indtast dato (dd-MM-yyyy):");
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy");

            LocalDate dato = LocalDate.parse(
                    scanner.nextLine(), formatter);

            System.out.println("Indtast stævnenavn:");
            String stævnenavn = scanner.nextLine();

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

        String holdValg = scanner.nextLine();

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

        String valg = scanner.nextLine();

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


    public void showSwimmingResults(){

        System.out.println("Indtast medlemsnummer:");
        try {int medlemsnummer = Integer.parseInt(scanner.nextLine());

        Medlem medlem = controller.findMedlem(medlemsnummer);

        if (medlem == null) {
            System.out.println("Medlemmet findes ikke.");
            return;
        }

        if (medlem.getActivityType() != ActivityType.KONKURRENCESVØMMER) {
            System.out.println("Der findes ingen resultater for denne person, da personen ikke er konkurrencesvømmer");
            return;
        }

        System.out.println("Navn: " + medlem.getName());
        System.out.println("Medlemsnummer: " + medlemsnummer);

        System.out.println("------------------------------");

        System.out.println("BEDSTE TRÆNINGSRESULTATER");

        if(medlem.getBedsteTræningsresultater().isEmpty()){
            System.out.println("Ingen tider registreret");
        }else{
            for (TræningsResultat resultat : medlem.getBedsteTræningsresultater()){
                System.out.println("Svømmedisciplin: " + resultat.getSvømmeDisciplin());
                System.out.println("Tid: " + resultat.getSvømmeTid());
                System.out.println("Dato: " + resultat.getDato());
            }
        }

        System.out.println("------------------------------");

        System.out.println("STÆVNERESULTAT");

        if(medlem.getStævneresultater().isEmpty()){
            System.out.println("Ingen stævner registrert");

        }else{
            for (StævneResultat resultat : medlem.getStævneresultater()){
                System.out.println("Stævne: " + resultat.getStævneNavn());
                System.out.println("Placering: " + resultat.getPlacering());
                System.out.println("Disciplin: " + resultat.getSvømmeDisciplin());
                System.out.println("Distance: " + resultat.getDistance());
                System.out.println("Tid: " + resultat.getSvømmeTid());
                System.out.println("Dato: " + resultat.getDato());

            }
        }

        System.out.println("------------------------------");



        }catch (NumberFormatException e) {
            System.out.println("Fejl: Du skal indtaste et gyldigt medlemsnummer.");
        }


    }

    public void redigerMedlem() {

        try {
            System.out.println("Indtast medlemsnummer:");
            int medlemsnummer = Integer.parseInt(scanner.nextLine());

            Medlem medlem = controller.findMedlem(medlemsnummer);

            if (medlem == null) {
                System.out.println("Medlemmet findes ikke.");
                return;
            }

            System.out.println("Redigerer: " + medlem.getName());
            System.out.println("Tryk Enter for at beholde den gamle værdi.");

            System.out.println("Nuværende navn: " + medlem.getName());
            System.out.println("Nyt navn:");
            String navn = scanner.nextLine();

            if (navn.isBlank()) {
                navn = medlem.getName();
            }

            System.out.println("Nuværende adresse: " + medlem.getAddress());
            System.out.println("Ny adresse:");
            String adresse = scanner.nextLine();

            if (adresse.isBlank()) {
                adresse = medlem.getAddress();
            }

            System.out.println("Nuværende fødselsdato: " + medlem.getBirthdate());
            System.out.println("Ny fødselsdato (dd-MM-yyyy):");

            String datoInput = scanner.nextLine();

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
}
