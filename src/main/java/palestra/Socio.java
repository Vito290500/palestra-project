package palestra;

import java.util.Objects;

public class Socio {

    private static int counterId = 1;

    final int id;
    final String codiceFiscale;
    final String nome; 
    final String cognome; 
    final int eta;

    public Socio(String codiceFiscale, String nome, String cognome, int eta){
        if (codiceFiscale == null || nome == null || cognome == null){
            throw new IllegalArgumentException("Null values are not allowed!");
        }
        if (codiceFiscale.isEmpty() || nome.isEmpty() || cognome.isEmpty()){
            throw new IllegalArgumentException("Blank values are not allowed!");
        }
        if (eta < 16 || eta > 99){
            throw new IllegalArgumentException("The age is too low or too high!");
        }

        this.id = counterId++;
        this.codiceFiscale = codiceFiscale;
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
    } 

    public int getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Socio socio = (Socio) o;
        return Objects.equals(codiceFiscale, socio.codiceFiscale);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceFiscale);
    }

    @Override
    public String toString() {
        return "Socio{" +
                "id=" + id +
                ", codiceFiscale='" + codiceFiscale + '\'' +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", eta=" + eta +
                '}';
    }
}