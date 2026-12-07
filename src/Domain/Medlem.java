
package Domain;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class Medlem {

    private String name;
    private String address;
    private int membershipNumber;
    private LocalDate birthdate;
    private ActivityType activityType;
    private LocalDate registrationDato;
    private ArrayList<SvømmeDisciplin> discipliner = new ArrayList<>();
    private ArrayList<TræningsResultat> bedsteTræningsresultater = new ArrayList<>();
    private ArrayList<StævneResultat> stævneResultater = new ArrayList<>();
    private medlemsBetaling betaling;

    public Medlem(String name, String adresse, int membershipNumber, LocalDate birthdate,
                  ActivityType activityType, LocalDate registrationDato) {
        this.name = name;
        this.address = adresse;
        this.membershipNumber = membershipNumber;
        this.birthdate = birthdate;
        this.activityType = activityType;
        this.registrationDato = registrationDato;
        this.betaling = new medlemsBetaling(this);
    }

    public int age() {
        int age;
        age = Period.between(birthdate,LocalDate.now()).getYears();

        return age;
    }

    public boolean isSenior(){

        int age = age();

        if(age >= 18){
            return true;
        }
        return false;
    }

    public boolean isJunior(){

        int age = age();

        if(age < 18){
            return true;
        }
        return false;
    }

    public boolean isInArrears(){
        return !isPaid();
    }

    public boolean isActive(){

        if(getActivityType() == ActivityType.MOTIONIST ||
                getActivityType() == ActivityType.KONKURRENCESVØMMER){
            return true;
        }
        return false;
    }


    public int beregnKontingent() {
        int age = age();
        if (activityType == ActivityType.PASSIVE) {
            return PaymentTerms.PASSIVT.getPrice();
        }

        if (isActive()) {
            if (isJunior()) {
                return PaymentTerms.UNGDOMSSVØMMERE.getPrice();
            } else if (isSenior() && age < 60) {
                return PaymentTerms.SENIORSVØMMERE.getPrice();
            } else {
                return PaymentTerms.OVER60ÅR.getPrice();
            }
        }
        throw new IllegalArgumentException("Ugyldig aktivitetstype");
    }

    public String getName() {
        return name;
    }

    public LocalDate getRegistrationDato() {
        return registrationDato;
    }

    public String getAddress() {
        return address;
    }

    public int getMembershipNumber() {
        return membershipNumber;
    }

    public ArrayList<TræningsResultat> getBedsteTræningsresultater() {
        return new ArrayList<>(bedsteTræningsresultater);
    }


    public LocalDate getBirthdate() {
        return birthdate;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public boolean isPaid() {
        return betaling.isPaid();
    }

    public medlemsBetaling getBetaling(){
        return betaling;
    }

    public ArrayList<StævneResultat> getStævneresultater(){
        return new ArrayList<>(stævneResultater);
    }


    public void registrerStævneResultat(
            double svømmeTid,
            SvømmeDisciplin svømmeDisciplin,
            int distance,
            int placering,
            LocalDate date,
            String stævnenavn) {

        if (activityType != ActivityType.KONKURRENCESVØMMER) {
            throw new IllegalArgumentException(
                    "Medlemmet er ikke konkurrencesvømmer");
        }

        if (svømmeDisciplin == null ||
                !discipliner.contains(svømmeDisciplin)) {
            throw new IllegalArgumentException(
                    "Svømmeren er ikke tilmeldt disciplinen");
        }

        if (!Double.isFinite(svømmeTid) || svømmeTid <= 0) {
            throw new IllegalArgumentException(
                    "Svømmetiden skal være større end 0");
        }

        if (distance <= 0) {
            throw new IllegalArgumentException(
                    "Distancen skal være større end 0");
        }

        if (placering <= 0) {
            throw new IllegalArgumentException(
                    "Placeringen skal være større end 0");
        }

        if (date == null) {
            throw new IllegalArgumentException("Ugyldig dato");
        }

        if (stævnenavn == null || stævnenavn.isBlank()) {
            throw new IllegalArgumentException(
                    "Stævnenavnet må ikke være tomt");
        }

        if (stævnenavn.contains(",") ||
                stævnenavn.contains(";") ||
                stævnenavn.contains("|") ||
                stævnenavn.contains("\n")) {
            throw new IllegalArgumentException(
                    "Stævnenavnet indeholder ugyldige tegn");
        }

        StævneResultat resultat = new StævneResultat(
                this, svømmeTid, svømmeDisciplin,
                distance, placering, date, stævnenavn);

        stævneResultater.add(resultat);
    }


    public void addDisciplin(SvømmeDisciplin disciplin) {

        if (activityType != ActivityType.KONKURRENCESVØMMER) {
            throw new IllegalStateException(
                    "Kun konkurrencesvømmere kan have discipliner");
        }

        if (disciplin == null) {
            throw new IllegalArgumentException("Ugyldig disciplin");
        }

        if (!discipliner.contains(disciplin)) {
            discipliner.add(disciplin);
        }
    }

    public ArrayList<SvømmeDisciplin> getDiscipliner() {
        return new ArrayList<>(discipliner);
    }

    public void registrerTræningsTid(SvømmeDisciplin disciplin,
                                     double tid, LocalDate dato) {

        if (activityType != ActivityType.KONKURRENCESVØMMER) {
            throw new IllegalArgumentException(
                    "Medlemmet er ikke konkurrencesvømmer");
        }

        if (!discipliner.contains(disciplin)) {
            throw new IllegalArgumentException(
                    "Svømmeren er ikke tilmeldt disciplinen");
        }

        if (!Double.isFinite(tid) || tid <= 0 || dato == null) {
            throw new IllegalArgumentException(
                    "Ugyldig tid eller dato");
        }

        TræningsResultat nytResultat =
                new TræningsResultat(this, disciplin, tid, dato);

        for (int i = 0; i < bedsteTræningsresultater.size(); i++) {

            TræningsResultat gammeltResultat =
                    bedsteTræningsresultater.get(i);

            if (gammeltResultat.getSvømmeDisciplin() == disciplin) {

                if (tid < gammeltResultat.getSvømmeTid()) {
                    bedsteTræningsresultater.set(i, nytResultat);
                }

                return;
            }
        }

        bedsteTræningsresultater.add(nytResultat);



    }

    public void redigerOplysninger(String nytNavn,
                                   String nyAdresse,
                                   LocalDate nyFødselsdato) {

        if (nytNavn == null || nytNavn.isBlank()) {
            throw new IllegalArgumentException("Navn må ikke være tomt");
        }

        if (nyAdresse == null || nyAdresse.isBlank()) {
            throw new IllegalArgumentException("Adresse må ikke være tom");
        }

        if (nyFødselsdato == null ||
                nyFødselsdato.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ugyldig fødselsdato");
        }

        this.name = nytNavn.trim();
        this.address = nyAdresse.trim();
        this.birthdate = nyFødselsdato;
    }


    public boolean tilmeldKonkurrenceDisciplin(
            SvømmeDisciplin disciplin) {

        if (disciplin == null) {
            throw new IllegalArgumentException(
                    "Du skal vælge en gyldig disciplin.");
        }

        if (activityType != ActivityType.KONKURRENCESVØMMER
                && activityType != ActivityType.MOTIONIST
                && activityType != ActivityType.AKTIV
                && activityType != ActivityType.JUNIOR
                && activityType != ActivityType.SENIOR) {

            throw new IllegalArgumentException(
                    "Denne medlemstype kan ikke tilmeldes konkurrencesvømning.");
        }

        if (discipliner.contains(disciplin)) {
            return false;
        }

        if (activityType != ActivityType.KONKURRENCESVØMMER) {
            activityType = ActivityType.KONKURRENCESVØMMER;
        }

        addDisciplin(disciplin);

        return true;
    }

}

