package observer;

import java.util.concurrent.CopyOnWriteArrayList;

public abstract class Observable {
    private final CopyOnWriteArrayList<Observateur> observateurs = new CopyOnWriteArrayList<>();

    public boolean ajouterObservateur(Observateur obs){
        if(obs == null)
            return false;
        return observateurs.addIfAbsent(obs);
    }

    public boolean retirerObservateur(Observateur obs){
        if(obs == null)
            return false;
        return observateurs.remove(obs);
    }

    public void notifierObservateurs(){
        for (Observateur obs : observateurs){
            obs.seMettreAJour(this);
        }
    }
}
