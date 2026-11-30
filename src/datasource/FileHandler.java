package datasource;

import Domain.ActivityType;
import Domain.Medlem;
import Domain.SvømmeKlub;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;


public class FileHandler {
    private String fileName;

    public FileHandler(String fileName){
        this.fileName = fileName;
    }

    public boolean saveSwimmerToFile(SvømmeKlub svømmere) throws FileNotFoundException{
        PrintStream output = new PrintStream(new File(fileName));
        System.out.println("ToDo: gem til filen: " + fileName);
        ArrayList<Medlem> list = svømmere.getMedlemmer();


        for (Medlem m : list){

            output.println(
                            m.getName() + ";" +
                            m.getAddress() + ";" +
                            m.getMembershipNumber() + ";" +
                            m.getBirthdate() + ";" +
                            m.getActivityType() + ";" +
                            m.getRegistrationDato()
            );

        }
        output.close();
        return true;

    }

    public SvømmeKlub readSwimmerFromFile() throws FileNotFoundException {
        Scanner input = new Scanner(new File(fileName));
        SvømmeKlub result = new SvømmeKlub();
        while (input.hasNextLine()){
            String line = input.nextLine();
            if(line.isBlank()){
                continue;
            }
            String[] opdeler = line.split(";");
            String Name = opdeler[0];
            String Address = opdeler[1];
            int memberShipId = Integer.parseInt(opdeler[2]);
            LocalDate birthday = LocalDate.parse(opdeler[3]);
            ActivityType activity = Domain.ActivityType.valueOf(opdeler[4]);
            LocalDate registrationsDate = LocalDate.parse(opdeler[5]);

            result.loadMedlem(Name, Address, memberShipId, birthday, activity, registrationsDate);
        }
        input.close();
        return result;
    }

}
