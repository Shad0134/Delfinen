package Domain;

import java.time.LocalDate;
import java.util.ArrayList;

public class medlemsBetaling {

    private Medlem medlem;
    private LocalDate dateOfPayment;
    private boolean isPaid;
    private LocalDate paymentDeadline;


//    public medlemsBetaling(Medlem medlem, PaymentTerms paymentTerms, LocalDate dateOfPayment, ActivityType activityType, boolean isPaid, SvømmeKlub svømmeKlub) {
//        this.paymentTerms = paymentTerms;
//        this.dateOfPayment = dateOfPayment;
//        this.activityType = activityType;
//        this.isPaid = false;
//        this.svømmeKlub = svømmeKlub;
//        this.medlem = medlem;
//        this.paymentDeadline = beregnBetalingsFrist(medlem.getRegistrationDato());
//
//    }

    public medlemsBetaling(Medlem medlem) {
        this.medlem = medlem;
        this.isPaid = false;
        this.paymentDeadline = beregnBetalingsFrist(medlem.getRegistrationDato());
    }

    public LocalDate beregnBetalingsFrist(LocalDate registrationDato){
        return registrationDato.plusYears(1);
    }

    public LocalDate getDateOfPayment() {
        return dateOfPayment;
    }

    public boolean isPaid() {
        return isPaid && dateOfPayment != null && dateOfPayment.getYear() == LocalDate.now().getYear();
    }

    public boolean isNotPaid() {
        return !isPaid() && LocalDate.now().isAfter(paymentDeadline);
    }

    public void registerPayment() {
        isPaid = true;
        dateOfPayment = LocalDate.now();
    }


//Når årets kontingent ikke er registreret som betalt.
// Et nyt medlem står som ikke-betalt, indtil kassereren registrerer betalingen.
}
