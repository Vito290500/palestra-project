package palestra;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class PalestraTest {

    private Palestra palestra;
    private Socio socio1;
    private Socio socio2;
    private Lezione lezioneYoga;

    @BeforeEach
    public void setUp() {
        palestra = new Palestra();

        socio1 = new Socio(
            "RSSMRA80A01H501U",
            "Mario",
            "Rossi",
            30);

        socio2 = new Socio(
            "BNCFNC90A01H501W",
            "Francesco",
            "Bianchi",
            25
        );
        
        lezioneYoga = new Lezione(
            "Y01",
            "Yoga",
            LocalDateTime.now().plusDays(1),
            2
        );
    }


    @Test
    public void testSocioIdGeneratoAutomaticamenteEUnivoco() {
     
        assertTrue(socio2.getId() > socio1.getId(), "L'ID del secondo socio deve essere maggiore del primo");
    }


    @Test
    public void testSocioEqualsBasatoSoloSuCodiceFiscale() {
       
        Socio socioClonato = new Socio(
            "RSSMRA80A01H501U",
            "Giacomo",
            "Verdi",
            40
            );

        assertEquals(socio1, socioClonato, "I soci dovrebbero essere uguali se hanno lo stesso codice fiscale");
    }


    @Test
    public void testRegistraSocioSuccesso() {
        palestra.registraSocio(socio1);
    }


    @Test
    public void testRegistraSocioDuplicatoLanciaException() {
        palestra.registraSocio(socio1);

        assertThrows(IllegalArgumentException.class, () -> {
            palestra.registraSocio(socio1);
        });
    }


    @Test
    public void testRimuoviSocioInesistenteLanciaException() {
        assertThrows(NoSuchElementException.class, () -> {
            palestra.rimuoviSocio("CODICE_INESISTENTE");
        });
    }


    @Test
    public void testRimuoviSocioSuccesso() {
        palestra.registraSocio(socio1);
        palestra.rimuoviSocio(socio1.codiceFiscale);

        assertDoesNotThrow(() -> palestra.registraSocio(socio1));
    }


    @Test
    public void testDisdiciPrenotazioneSocioNonPrenotatoLanciaException() {
        assertThrows(IllegalArgumentException.class, () -> {
            lezioneYoga.disdiciPrenotazione(socio1);
        });
    }


    @Test
    public void testPrenotazioneEConversioneCopiaDifensiva() {
        lezioneYoga.prenotaSocio(socio1);
        List<Socio> prenotati = lezioneYoga.getPrenotati();
        
        assertEquals(1, prenotati.size());
        assertTrue(prenotati.contains(socio1));

        prenotati.clear();
        assertEquals(
            1, 
            lezioneYoga.getPrenotati().size(),
            "La lista interna non deve essere modificabile dall'esterno"
        );
    }


    @Test
    public void testLezionePienaLanciaPostiEsauritiException() {
        lezioneYoga.prenotaSocio(socio1);
        lezioneYoga.prenotaSocio(socio2);

        Socio socio3 = new Socio(
            "VRDGCM75B02F205Z",
            "Giacomo",
            "Verdi",
            45
        );
        
        assertThrows(PostiEsauritiException.class, () -> {
            lezioneYoga.prenotaSocio(socio3);
        });
    }


    @Test
    public void testPrenotaLezioneSenzaAbbonamentoAttivoLanciaException() {
        palestra.registraSocio(socio1);
        palestra.aggiungiLezione(lezioneYoga);

        assertThrows(IllegalStateException.class, () -> {
            palestra.prenotaLezione(socio1.codiceFiscale, lezioneYoga.idLezione);
        });
    }


    @Test
    public void testPrenotaLezioneConAbbonamentoScadutoLanciaException() {
        palestra.registraSocio(socio1);
        palestra.aggiungiLezione(lezioneYoga);

        LocalDate dataInizioPassata = LocalDate.now().minusMonths(2);
        palestra.sottoscriviAbbonamento(socio1.codiceFiscale, TipoAbbonamento.MENSILE, dataInizioPassata);

        assertThrows(IllegalStateException.class, () -> {
            palestra.prenotaLezione(socio1.codiceFiscale, lezioneYoga.idLezione);
        });
    }


    @Test
    public void testPrenotaLezioneSuccesso() {
        palestra.registraSocio(socio1);
        palestra.aggiungiLezione(lezioneYoga);
    
        palestra.sottoscriviAbbonamento(
            socio1.codiceFiscale,
            TipoAbbonamento.MENSILE,
            LocalDate.now());

        assertDoesNotThrow(() -> {
            palestra.prenotaLezione(socio1.codiceFiscale, lezioneYoga.idLezione);
        });
    }


    @Test
    public void testGetSociConAbbonamentoScaduto() {
        palestra.registraSocio(socio1);
        palestra.registraSocio(socio2);

        palestra.sottoscriviAbbonamento(
            socio1.codiceFiscale,
            TipoAbbonamento.MENSILE,
            LocalDate.now().minusMonths(2)
            );
  
        palestra.sottoscriviAbbonamento(
            socio2.codiceFiscale,
            TipoAbbonamento.ANNUALE,
            LocalDate.now());

        List<Socio> scaduti = palestra.getSociConAbbonamentoScaduto(LocalDate.now());

        assertEquals(1, scaduti.size());
        assertTrue(scaduti.contains(socio1));
        assertFalse(scaduti.contains(socio2));
    }


    @Test
    public void testGetLezioniDisponibili() {
        palestra.aggiungiLezione(lezioneYoga);

        Lezione lezionePiena = new Lezione(
            "P01", 
            "Pilates",
            LocalDateTime.now().plusDays(1), 
            1);

        lezionePiena.prenotaSocio(socio1);
        palestra.aggiungiLezione(lezionePiena);

        List<Lezione> disponibili = palestra.getLezioniDisponibili();

        assertEquals(1, disponibili.size());
        assertEquals("Y01", disponibili.get(0).idLezione);
    }
}