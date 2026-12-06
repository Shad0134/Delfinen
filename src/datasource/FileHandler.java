package datasource;

import Domain.*;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringJoiner;

public class FileHandler {
    private final String fileName;

    public FileHandler(String fileName){
        this.fileName = fileName;
    }


    public boolean saveSwimmerToFile(SvømmeKlub svømmere)
            throws FileNotFoundException {

        PrintStream output = new PrintStream(new File(fileName));
        System.out.println("ToDo: gem til filen: " + fileName);

        ArrayList<Medlem> list = svømmere.getMedlemmer();

        output.println("NEXT_ID;" + svømmere.getNextMemberId());

        for (Medlem m : list) {

            StringJoiner discipliner = new StringJoiner(",");

            for (SvømmeDisciplin disciplin : m.getDiscipliner()) {
                discipliner.add(disciplin.name());
            }

            StringJoiner resultater = new StringJoiner("|");

            for (TræningsResultat resultat :
                    m.getBedsteTræningsresultater()) {

                resultater.add(
                        resultat.getSvømmeDisciplin().name() + "," +
                                resultat.getSvømmeTid() + "," +
                                resultat.getDato()
                );
            }

            StringJoiner stævneresultater = new StringJoiner("|");

            for (StævneResultat resultat : m.getStævneresultater()) {

                stævneresultater.add(
                        resultat.getSvømmeDisciplin().name() + "," +
                                resultat.getSvømmeTid() + "," +
                                resultat.getDato() + "," +
                                resultat.getDistance() + "," +
                                resultat.getPlacering() + "," +
                                resultat.getStævneNavn()
                );
            }

            output.println(
                    m.getName() + ";" +
                            m.getAddress() + ";" +
                            m.getMembershipNumber() + ";" +
                            m.getBirthdate() + ";" +
                            m.getActivityType() + ";" +
                            m.getRegistrationDato() + ";" +
                            discipliner + ";" +
                            resultater + ";" +
                            m.getBetaling().getDateOfPayment() + ";" +
                            stævneresultater
            );
        }

        output.close();
        return true;
    }


    public SvømmeKlub readSwimmerFromFile() throws FileNotFoundException {

        Scanner input = new Scanner(new File(fileName));
        SvømmeKlub result = new SvømmeKlub();

        while (input.hasNextLine()) {

            String line = input.nextLine();

            if (line.isBlank()) {
                continue;
            }

            String[] opdeler = line.split(";", -1);

            if(opdeler[0].equalsIgnoreCase("NEXT_ID")){
                int nextMemberId = Integer.parseInt(opdeler[1]);
                result.setNextMemberId(nextMemberId);
                continue;
            }

            String Name = opdeler[0];
            String Address = opdeler[1];
            int memberShipId = Integer.parseInt(opdeler[2]);
            LocalDate birthday = LocalDate.parse(opdeler[3]);
            ActivityType activity = ActivityType.valueOf(opdeler[4]);
            LocalDate registrationsDate = LocalDate.parse(opdeler[5]);

            result.loadMedlem(Name, Address, memberShipId,
                    birthday, activity, registrationsDate);

            // Først indlæser vi svømmedisciplinerne
            if (opdeler.length > 6 && !opdeler[6].isBlank()) {

                Medlem medlem = result.findMedlemById(memberShipId);

                String[] discipliner = opdeler[6].split(",");

                for (String disciplinNavn : discipliner) {

                    SvømmeDisciplin disciplin =
                            SvømmeDisciplin.valueOf(disciplinNavn.trim());

                    medlem.addDisciplin(disciplin);
                }
            }

            if (opdeler.length > 7 && !opdeler[7].isBlank()) {

                Medlem medlem = result.findMedlemById(memberShipId);

                String[] resultater = opdeler[7].split("\\|");

                for (String resultatTekst : resultater) {

                    String[] dele = resultatTekst.split(",");

                    SvømmeDisciplin disciplin =
                            SvømmeDisciplin.valueOf(dele[0].trim());

                    double tid = Double.parseDouble(dele[1]);

                    LocalDate dato = LocalDate.parse(dele[2]);

                    medlem.registrerTræningsTid(disciplin, tid, dato);
                }

                
            }
            if (opdeler.length > 8 && !opdeler[8].equals("null")
                    && !opdeler[8].isBlank()) {

                LocalDate betalingsDato = LocalDate.parse(opdeler[8]);

                    Medlem medlem = result.findMedlemById(memberShipId);

                    medlem.getBetaling().loadPayment(betalingsDato);
            }
            if (opdeler.length > 9 && !opdeler[9].isBlank()) {

                Medlem medlem = result.findMedlemById(memberShipId);

                String[] stævneresultater = opdeler[9].split("\\|");

                for (String resultatTekst : stævneresultater) {

                    String[] dele = resultatTekst.split(",", -1);

                    SvømmeDisciplin disciplin = SvømmeDisciplin.valueOf(dele[0].trim());

                    double tid = Double.parseDouble(dele[1]);

                    LocalDate dato = LocalDate.parse(dele[2]);

                    int distance = Integer.parseInt(dele[3]);

                    int placering = Integer.parseInt(dele[4]);

                    String stævnenavn = dele[5];



                    try {
                        medlem.registrerStævneResultat(
                                tid,
                                disciplin,
                                distance,
                                placering,
                                dato,
                                stævnenavn
                        );

                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Advarsel: Stævneresultat kunne ikke indlæses for "
                                        + medlem.getName()
                                        + " (medlemsnr. "
                                        + medlem.getMembershipNumber()
                                        + "): "
                                        + e.getMessage()
                        );

                        System.out.println("Ugyldigt resultat: " + resultatTekst);
                    }


                }
            }
        }

        input.close();
        return result;
    }

}
