
package Controller;

import Domain.ActivityType;
import Domain.Medlem;
import Domain.SvømmeKlub;
import datasource.FileHandler;
import Domain.medlemsBetaling;
import Domain.SvømmeDisciplin;
import Domain.TræningsResultat;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {

    private SvømmeKlub svømmeKlub;
    private FileHandler fileHandler;

    public Controller() {
        svømmeKlub = new SvømmeKlub();
        this.fileHandler = new FileHandler("svømmer.txt");
    }

    public ArrayList<Medlem> getMedlemmer() {
        return svømmeKlub.getMedlemmer();
    }


    public Medlem addMedlem(String name, String address,
                            LocalDate birthdate, ActivityType activityType,
                            LocalDate registrationDato) {

        return svømmeKlub.addMedlem(
                name, address, birthdate, activityType, registrationDato);
    }


    public boolean removeMedlem(int medlemsnummer) {
        return svømmeKlub.removeMedlem(medlemsnummer);
    }

    public ArrayList<Medlem> passivMedlem(){
       return svømmeKlub.getPassives();
    }
    public ArrayList<Medlem> senior(){
        return svømmeKlub.getSeniorSvømmeres();
    }
    public ArrayList<Medlem> ungdom(){
        return svømmeKlub.getUngdomSvømmeres();
    }
    public ArrayList<Medlem>over60År(){
        return svømmeKlub.getOver60Års();
    }
    public ArrayList<Medlem>aktiv(){
        return svømmeKlub.getAktive();
    }

    public Medlem findMedlem(int memberId){
        return svømmeKlub.findMedlemById(memberId);
    }
    public boolean saveMedlem() throws FileNotFoundException {
        return fileHandler.saveSwimmerToFile(svømmeKlub);
    }
    public void readFile() throws FileNotFoundException {
        svømmeKlub = fileHandler.readSwimmerFromFile();
    }
    public double getTotalIndkomst() {

        System.out.println("Antal medlemmer: "
                + svømmeKlub.getMedlemmer().size());

        return svømmeKlub.totalIndkomst();
    }

    public boolean registerBetaling(int memberId){

        Medlem medlemsId = findMedlem(memberId);

        if(medlemsId == null){
            return false;
        }

        medlemsBetaling paid = medlemsId.getBetaling();

        if(paid.isPaid()){
            return true;
        }else{
            paid.registerPayment();
            return true;
        }
    }

    public ArrayList<Medlem> getJuniorKonkurrencesvømmere() {
        return svømmeKlub.getJuniorKonkurrencesvømmere();
    }

    public ArrayList<Medlem> getSeniorKonkurrencesvømmere() {
        return svømmeKlub.getSeniorKonkurrencesvømmere();
    }

    public void registrerTræningsTid(int medlemsnummer,
                                     SvømmeDisciplin disciplin,
                                     double tid,
                                     LocalDate dato) {

        Medlem medlem = svømmeKlub.findMedlemById(medlemsnummer);

        if (medlem == null) {
            throw new IllegalArgumentException("Medlem findes ikke");
        }

        medlem.registrerTræningsTid(disciplin, tid, dato);
    }

    public ArrayList<Medlem> getRestance(){
        return svømmeKlub.getRestance();
    }

    public void registrerStævneResultat(int medlemsId, double svømmeTid,
                                         SvømmeDisciplin svømmeDisciplin,
                                         int distance, int placering,
                                         LocalDate date, String stævnenavn){
        svømmeKlub.registrerStævneResultat(medlemsId, svømmeTid,
                svømmeDisciplin, distance, placering, date, stævnenavn);
    }


    public ArrayList<TræningsResultat> getTop5(
            SvømmeDisciplin disciplin, boolean junior) {

        return svømmeKlub.getTop5(disciplin, junior);
    }

    public boolean redigerMedlem(int medlemsnummer,
                                 String navn,
                                 String adresse,
                                 LocalDate fødselsdato) {

        Medlem medlem = svømmeKlub.findMedlemById(medlemsnummer);

        if (medlem == null) {
            return false;
        }

        medlem.redigerOplysninger(navn, adresse, fødselsdato);

        return true;
    }


    public boolean tilmeldKonkurrenceDisciplin(
            int medlemsnummer,
            SvømmeDisciplin disciplin) {

        Medlem medlem = findMedlem(medlemsnummer);

        if (medlem == null) {
            throw new IllegalArgumentException(
                    "Medlemmet findes ikke.");
        }

        return medlem.tilmeldKonkurrenceDisciplin(disciplin);
    }

}
