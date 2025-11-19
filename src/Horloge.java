import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Horloge implements Observable {
    //
    Calendar cal;
    private String hour = "";
    private final List<Observateur> observateurs;

    public Horloge() {
        this.cal = Calendar.getInstance();
        this.observateurs = new ArrayList<>();
    }

    public void run() {
        while (true) {
            cal = Calendar.getInstance();
            cal.getTime();
//
            this.hour
                    = //Les heures
                    this.cal.get(Calendar.HOUR_OF_DAY) + " : "
                            + ( //Les minutes
                            this.cal.get(Calendar.MINUTE) < 10
                                    ? "0" + this.cal.get(Calendar.MINUTE) : this.cal.get(Calendar.MINUTE)) + " : "
                            + ( //Les secondes
                            (this.cal.get(Calendar.SECOND) < 10) ? "0" + this.cal.get(Calendar.SECOND) : this.cal.get(Calendar.SECOND));
            try {
                Thread.sleep(1000);
                updateObservateur();

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


    @Override
    public void addObservateur(Observateur obs) {
        observateurs.add(obs);
    }

    @Override
    public void updateObservateur() {
        for (Observateur ob : observateurs)
            ob.update(hour);
    }

    @Override
    public void delObservateur(Observateur obs) {
        observateurs.remove(obs);
    }
}
