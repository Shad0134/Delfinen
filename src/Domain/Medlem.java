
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


    public Medlem(medlemsType medlemsType, ActivityType activityType, LocalDate now) {
    }

    public int age() {

        int age;
        age = Period.between(birthdate,LocalDate.now()).getYears();
        return age;
    }

    public int beregnKontingent() {

        int alder = age();

        if (activityType == ActivityType.PASSIVE) {
            return PaymentTerms.PASSIVT.getPrice();
        }

        if (activityType == ActivityType.MOTIONIST ||
                activityType == ActivityType.KONKURRENCESVØMMER ||
                activityType == ActivityType.AKTIV ||
                activityType == ActivityType.JUNIOR ||
                activityType == ActivityType.SENIOR) {

            if (alder < 18) {
                return PaymentTerms.UNGDOMSSVØMMERE.getPrice();
            } else if (alder < 60) {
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

    public void setBetaling(medlemsBetaling betaling){
        this.betaling = betaling;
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

}

