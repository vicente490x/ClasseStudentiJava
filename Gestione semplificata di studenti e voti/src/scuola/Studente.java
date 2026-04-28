package scuola;

public class Studente {
    private String nome;
    private String cognome;
    private int voto;

    public Studente(String nome, String cognome, int voto) {
        this.nome = nome;
        this.cognome = cognome;
        this.voto = voto;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getVoto() {
        return voto;
    }

    public String getEsito() {
        return voto >= 18 ? "Promosso" : "Bocciato";
    }

    public String getGiudizio() {
        switch (voto) {
            case 30:
            case 29:
            case 28:
            case 27:
                return "Ottimo";

            case 26:
            case 25:
            case 24:
                return "Buono";

            case 23:
            case 22:
            case 21:
            case 20:
            case 19:
            case 18:
                return "Sufficiente";

            default:
                return "Insufficiente";
        }
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
               " " + cognome +
               "\nVoto: " + voto +
               "\nEsito: " + getEsito() +
               "\nGiudizio: " + getGiudizio() + "\n";
    }
}