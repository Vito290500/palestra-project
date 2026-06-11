package palestra;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

class Lezione {

    String idLezione;
    String nomeLezione;
    LocalDateTime dataOra;
    int postiTotali;
    List<Socio> prenotati;

    public Lezione(String idLezione, String nomeLezione, LocalDateTime dataOra, int postiTotali) {
        this.idLezione = idLezione;
        this.nomeLezione = nomeLezione;
        this.dataOra = dataOra;
        this.postiTotali = postiTotali;
        this.prenotati = new ArrayList<>();
    }

    public int getPostiDisponibili(){
        return this.postiTotali - this.prenotati.size();
    }

    public void prenotaSocio(Socio nuovoSocio) {
        if (getPostiDisponibili() > 0) {
            this.prenotati.add(nuovoSocio);
        } else {
            throw new PostiEsauritiException("La lezione è piena! Non ci sono posti disponibili.");
        }
    }

    public void disdiciPrenotazione(Socio socio){
        if (!this.prenotati.contains(socio)) {
            throw new IllegalArgumentException("Il socio non è prenotato a questa lezione!");
        }
        this.prenotati.remove(socio); 
    }

    public List<Socio> getPrenotati() {
        return new ArrayList<>(this.prenotati);
    }
}