package palestra;

public enum TipoAbbonamento {
    MENSILE(49.99, 1),
    TRIMENSILE(129.99, 3),
    ANNUALE(249.99, 12);

    private final double prezzoBase;
    private final int durataMesi;

    private TipoAbbonamento(double prezzoBase, int durataMesi){
        this.prezzoBase = prezzoBase;
        this.durataMesi = durataMesi;
    }

    public double getPrezzoBase(){
        return prezzoBase;
    }
    public int getDurataMesi(){
        return durataMesi;
    }
}