
package Controller;

import Domain.ActivityType;
import Domain.Medlem;
import Domain.SvømmeKlub;
import datasource.FileHandler;
import Domain.medlemsBetaling;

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

    public void removeMedlem(String name){
        svømmeKlub.removeMedlem(name);
    }
    public ArrayList<Medlem> passivMedlem(){
       return svømmeKlub.getPassives();
    }
    public ArrayList<Medlem> Senior(){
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
    public void findMedlem(int memberIde){
        svømmeKlub.findMedlemById(memberIde);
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

        for (Medlem medlem : svømmeKlub.getMedlemmer()) {
            System.out.println(
                    medlem.getName() + " - "
                            + medlem.getActivityType() + " - "
                            + medlem.age()
            );
        }

        return svømmeKlub.totalIndkomst();
    }

    public ArrayList<Medlem> getJuniorKonkurrencesvømmere() {
        return svømmeKlub.getJuniorKonkurrencesvømmere();
    }

    public ArrayList<Medlem> getSeniorKonkurrencesvømmere() {
        return svømmeKlub.getSeniorKonkurrencesvømmere();
    }

}
