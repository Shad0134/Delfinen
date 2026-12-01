
package Domain;

import java.time.LocalDate;

public class TræningsResultat {

    private Medlem medlem;
    private SvømmeDisciplin svømmeDisciplin;
    private double svømmeTid;
    private LocalDate dato;

    public TræningsResultat(Medlem medlem,
                            SvømmeDisciplin svømmeDisciplin,
                            double svømmeTid,
                            LocalDate dato) {

        this.medlem = medlem;
        this.svømmeDisciplin = svømmeDisciplin;
        this.svømmeTid = svømmeTid;
        this.dato = dato;
    }

    public Medlem getMedlem() {
        return medlem;
    }

    public SvømmeDisciplin getSvømmeDisciplin() {
        return svømmeDisciplin;
    }

    public double getSvømmeTid() {
        return svømmeTid;
    }

    public LocalDate getDato() {
        return dato;
    }
}
