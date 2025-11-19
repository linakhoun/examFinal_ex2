import java.util.Observer;

public interface Observable {

    public void addObservateur(Observateur obs);
    public void updateObservateur();
    public void delObservateur(Observateur obs);
}
