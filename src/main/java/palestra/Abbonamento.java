package palestra;

import java.time.LocalDate;

class Abbonamento {

    Socio socio;
    TipoAbbonamento abbonamento; 
    LocalDate dataInizio;
    boolean attivo = true;

    public Abbonamento(Socio socio, TipoAbbonamento tipoAbbonamento, LocalDate dataInizio){
        this.socio = socio;
        this.abbonamento = tipoAbbonamento;
        this.dataInizio = dataInizio;   
    }

    public LocalDate getDataScadenza() {
        int durataAbbonamento = this.abbonamento.getDurataMesi();
        return this.dataInizio.plusMonths(durataAbbonamento);
    }

    public void setAttivo(boolean isActive){
        this.attivo = isActive;
    }

    public boolean isScaduto(LocalDate oggi) {
        LocalDate dataScadenza = this.getDataScadenza();

        if (oggi.isAfter(dataScadenza)) {
            setAttivo(false);
            return true;
        } else {
            setAttivo(true);
            return false;
        }
    }
}