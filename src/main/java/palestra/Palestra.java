package palestra;

import java.time.LocalDate;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class Palestra {

    private final Map<String, Socio> mappaSoci;
    private final Map<String, Abbonamento> mappaAbbonamenti;
    private final List<Lezione> listaLezioni;

    public Palestra() {
        this.mappaSoci = new HashMap<>();
        this.mappaAbbonamenti = new HashMap<>();
        this.listaLezioni = new ArrayList<>();
    }

    public void registraSocio(Socio socio) {
        if (socio == null) {
            throw new IllegalArgumentException("Il socio non può essere null!");
        }
        if (mappaSoci.containsKey(socio.codiceFiscale)) {
            throw new IllegalArgumentException("Socio con codice fiscale già registrato: " + socio.codiceFiscale);
        }
        mappaSoci.put(socio.codiceFiscale, socio);
    }

    public void rimuoviSocio(String codiceFiscale) {
        if (!mappaSoci.containsKey(codiceFiscale)) {
            throw new NoSuchElementException("Nessun socio trovato con il codice fiscale: " + codiceFiscale);
        }
        mappaSoci.remove(codiceFiscale);
        mappaAbbonamenti.remove(codiceFiscale); 
    }

    public void sottoscriviAbbonamento(String codiceFiscale, TipoAbbonamento tipo, LocalDate dataInizio) {
        Socio socio = mappaSoci.get(codiceFiscale);
        if (socio == null) {
            throw new NoSuchElementException("Impossibile sottoscrivere l'abbonamento. Socio non trovato.");
        }
        
        Abbonamento nuovoAbbonamento = new Abbonamento(socio, tipo, dataInizio);
        mappaAbbonamenti.put(codiceFiscale, nuovoAbbonamento);
    }

    public void aggiungiLezione(Lezione nuovaLezione) {
        if (nuovaLezione == null) {
            throw new IllegalArgumentException("La lezione non può essere null!");
        }
        
        for (Lezione l : listaLezioni) {
            if (l.idLezione.equals(nuovaLezione.idLezione)) {
                throw new IllegalArgumentException("Esiste già una lezione con ID: " + nuovaLezione.idLezione);
            }
        }
        listaLezioni.add(nuovaLezione);
    }

    public void prenotaLezione(String codiceFiscale, String codiceLezione) {
        Socio socio = mappaSoci.get(codiceFiscale);
        if (socio == null) {
            throw new NoSuchElementException("Socio non trovato.");
        }

        Abbonamento abbonamento = mappaAbbonamenti.get(codiceFiscale);
        if (abbonamento == null || abbonamento.isScaduto(LocalDate.now())) {
            throw new IllegalStateException("Il socio non possiede un abbonamento attivo!");
        }

        Lezione lezioneSelezionata = null;
        for (Lezione l : listaLezioni) {
            if (l.idLezione.equals(codiceLezione)) {
                lezioneSelezionata = l;
                break;
            }
        }

        if (lezioneSelezionata == null) {
            throw new NoSuchElementException("Lezione non trovata con codice: " + codiceLezione);
        }

        lezioneSelezionata.prenotaSocio(socio);
    }

    public List<Socio> getSociConAbbonamentoScaduto(LocalDate oggi) {
        List<Socio> sociScaduti = new ArrayList<>();
        for (Abbonamento abb : mappaAbbonamenti.values()) {
            if (abb.isScaduto(oggi)) {
                sociScaduti.add(abb.socio);
            }
        }
        return sociScaduti;
    }

    public List<Lezione> getLezioniDisponibili() {
        List<Lezione> disponibili = new ArrayList<>();
        for (Lezione l : listaLezioni) {
            if (l.getPostiDisponibili() > 0) {
                disponibili.add(l);
            }
        }
        return disponibili;
    }
}