
package Domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class SvømmeKlub {

    private ArrayList<Medlem> medlemmer;
    private int nextMemberId;

    public SvømmeKlub() {
        medlemmer = new ArrayList<>();
        nextMemberId = 1;
    }

    public int getNextMemberId() {
        return nextMemberId;
    }

    public void setNextMemberId(int nextMemberId) {
        this.nextMemberId = nextMemberId;
    }

    public void loadMedlem(String name, String address, int memberShipId, LocalDate birthdate, ActivityType activityType, LocalDate registrationDato) {
        Medlem medlem = new Medlem(name, address, memberShipId, birthdate, activityType, registrationDato);
        medlemmer.add(medlem);
        nextMemberId = Math.max(nextMemberId, memberShipId + 1);
    }

    public ArrayList<Medlem> getRestance() {
        ArrayList<Medlem> restance = new ArrayList<>();

        for (Medlem medlem : getMedlemmer()) {
            if (medlem.getBetaling().isNotPaid()) {
                restance.add(medlem);
            }
        }
        return restance;

    }


    public Medlem addMedlem(String name, String address,
                        LocalDate birthdate, ActivityType activityType,
                        LocalDate registrationDato) {

        Medlem medlem = new Medlem(name, address, findLavesteLedigeMedlemsnummer(),
                birthdate, activityType, registrationDato);

        medlemmer.add(medlem);

        return medlem;
    }


    public boolean removeMedlem(int medlemsnummer) {

        for (int i = 0; i < medlemmer.size(); i++) {

            Medlem medlem = medlemmer.get(i);

            if (medlem.getMembershipNumber() == medlemsnummer) {
                medlemmer.remove(i);
                return true;
            }
        }

        return false;
    }



    public ArrayList<Medlem> getMedlems() {
        return medlemmer;
    }

    public ArrayList<Medlem> getUngdomSvømmeres() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType() != ActivityType.PASSIVE && medlem.age() < 18) {
                list.add(medlem);
            }
        }
        return list;
    }

    public ArrayList<Medlem> getAktive() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType() != ActivityType.PASSIVE) {
                list.add(medlem);
            }
        }
        return list;
    }

    public ArrayList<Medlem> getPassives() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType() == ActivityType.PASSIVE) {
                list.add(medlem);
            }
        }

        return list;
    }

    public ArrayList<Medlem> getSeniorSvømmeres() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType() != ActivityType.PASSIVE && medlem.age() >= 18 && medlem.age() < 60) {
                list.add(medlem);
            }
        }
        return list;

    }

    public ArrayList<Medlem> getOver60Års() {
        ArrayList<Medlem> list = new ArrayList<>();
        for (Medlem medlem : medlemmer) {
            if (medlem.getActivityType() != ActivityType.PASSIVE && medlem.age() >= 60) {
                list.add(medlem);
            }
        }
        return list;

    }

    public ArrayList<Medlem> getMedlemmer() {
        return medlemmer;
    }


    public Medlem findMedlemById(int memberId) {
        Medlem serchingMedlem = null;
        for (Medlem medlem : medlemmer) {
            if (medlem.getMembershipNumber() == memberId) {
                serchingMedlem = medlem;
            }
        }
        return serchingMedlem;
    }

    public double totalIndkomst() {
        double totalindkomst = 0;

        for (Medlem medlem : medlemmer) {
            totalindkomst += medlem.beregnKontingent();
        }

        return totalindkomst;
    }

    // TODO: Sørg for unikke medlemsnumre

    public ArrayList<Medlem> getJuniorKonkurrencesvømmere() {

        ArrayList<Medlem> juniorer = new ArrayList<>();

        for (Medlem medlem : medlemmer) {

            if (medlem.getActivityType() == ActivityType.KONKURRENCESVØMMER
                    && medlem.age() < 18) {

                juniorer.add(medlem);
            }
        }

        return juniorer;
    }

    public ArrayList<Medlem> getSeniorKonkurrencesvømmere() {

        ArrayList<Medlem> seniorer = new ArrayList<>();

        for (Medlem medlem : medlemmer) {

            if (medlem.getActivityType() == ActivityType.KONKURRENCESVØMMER
                    && medlem.age() >= 18) {

                seniorer.add(medlem);
            }
        }

        return seniorer;
    }

    private int findLavesteLedigeMedlemsnummer(){

    int medlemsId = 1;

    while(findMedlemById(medlemsId) != null){
        medlemsId++;
    }

    return medlemsId;
    }

    public void registrerStævneResultat(int medlemsId, double svømmeTid,
                                        SvømmeDisciplin svømmeDisciplin,
                                        int distance, int placering,
                                        LocalDate date, String stævnenavn){
        Medlem medlem = findMedlemById(medlemsId);
        if(medlem == null){
            throw new IllegalArgumentException("Dette id findes ikke!");
        }else{
            medlem.registrerStævneResultat(svømmeTid, svømmeDisciplin, distance, placering, date, stævnenavn);

        }

    }

    public ArrayList<TræningsResultat> getTop5(
            SvømmeDisciplin disciplin, boolean junior) {

        ArrayList<TræningsResultat> top5 = new ArrayList<>();

        ArrayList<Medlem> hold;

        if (junior) {
            hold = getJuniorKonkurrencesvømmere();
        } else {
            hold = getSeniorKonkurrencesvømmere();
        }

        for (Medlem medlem : hold) {

            for (TræningsResultat resultat :
                    medlem.getBedsteTræningsresultater()) {

                if (resultat.getSvømmeDisciplin() == disciplin) {
                    top5.add(resultat);
                    break;
                }
            }
        }

        top5.sort(
                Comparator.comparingDouble(
                        TræningsResultat::getSvømmeTid)
        );

        if (top5.size() > 5) {
            return new ArrayList<>(top5.subList(0, 5));
        }

        return top5;
    }


}

