package scuola;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Classe {

    private List<Studente> studenti = new ArrayList<>();
    private PrintWriter logFile;

    public Classe() {
        try {
            logFile = new PrintWriter(new FileWriter("debug.log", true));
            log("START programma");
        } catch (IOException e) {
            System.out.println("Errore log file");
        }
    }

    private void log(String msg) {
        if (logFile != null) {
            logFile.println("[LOG] " + msg);
            logFile.flush();
        }
    }

    public void chiudi() {
        salvaSuFile("studenti.csv");
        log("END programma");

        if (logFile != null) logFile.close();
    }

    // 📥 CARICA FILE
    public void caricaDaFile(String file) {
        log("Caricamento file");

        try (BufferedReader carica = new BufferedReader(new FileReader(file))) {

            String riga;

            while ((riga = carica.readLine()) != null) {

                String[] caricato = riga.split(",");

                studenti.add(new Studente(
                		caricato[0],
                		caricato[1],
                        Integer.parseInt(caricato[2])
                ));
            }

            log("Studenti caricati: " + studenti.size());

        } catch (IOException e) {
            log("File non trovato");
        }
    }

    // ➕ AGGIUNGI
    public void aggiungi(String nome, String cognome, int voto) {
        studenti.add(new Studente(nome, cognome, voto));
        log("Aggiunto: " + nome + " " + cognome);
    }

    // 🖨 STAMPA
    public void stampa() {
        for (Studente s : studenti) {
            System.out.println(s);
        }
    }

    // 📊 MEDIA
    public double media() {
        if (studenti.isEmpty()) return 0;

        int somma = 0;

        for (Studente s : studenti) {
            somma += s.getVoto();
        }

        return (double) somma / studenti.size();
    }

    // 🔝 MAX
    public int max() {
        int max = studenti.get(0).getVoto();

        for (Studente s : studenti) {
            if (s.getVoto() > max) {
                max = s.getVoto();
            }
        }

        return max;
    }

    // 🔻 MIN
    public int min() {
        int min = studenti.get(0).getVoto();

        int i = 0;
        while (i < studenti.size()) {
            if (studenti.get(i).getVoto() < min) {
                min = studenti.get(i).getVoto();
            }
            i++;
        }

        return min;
    }

    public void cerca(String input) {

        boolean trovato = false;

        for (Studente s : studenti) {

            String full = (s.getNome() + " " + s.getCognome()).toLowerCase();

            if (full.contains(input.toLowerCase())) {
                System.out.println(s);
                trovato = true;
            }
        }

        if (!trovato) {
            System.out.println("Nessun risultato");
        }
    }


    public void salvaSuFile(String file) {

        try (PrintWriter salva = new PrintWriter(new FileWriter(file))) {

            for (Studente s : studenti) {
            	salva.println(s.getNome() + "," + s.getCognome() + "," + s.getVoto());
            }

        } catch (IOException e) {
            log("Errore salvataggio");
        }
    }
}