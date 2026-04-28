package scuola;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Classe classe = new Classe();
        Scanner scanner = new Scanner(System.in);

        classe.caricaDaFile("studenti.csv");

        int scelta;

        do {
            menu();

            scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {

                case 1:
                    classe.stampa();
                    break;

                case 2:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Cognome: ");
                    String cognome = scanner.nextLine();

                    int voto;

                    do {
                        System.out.print("Voto (0-30): ");
                        voto = scanner.nextInt();
                        scanner.nextLine();
                    } while (voto < 0 || voto > 30);

                    classe.aggiungi(nome, cognome, voto);
                    break;

                case 3:
                    System.out.println("Media: " + classe.media());
                    break;

                case 4:
                    System.out.println("Max: " + classe.max());
                    break;

                case 5:
                    System.out.println("Min: " + classe.min());
                    break;

                case 6:
                    System.out.print("Cerca: ");
                    String input = scanner.nextLine();

                    classe.cerca(input);
                    break;

                case 0:
                    System.out.println("Uscita...");
                    break;

                default:
                    System.out.println("Scelta non valida");
            }

        } while (scelta != 0);

        classe.chiudi();
        scanner.close();
    }

    private static void menu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Stampa");
        System.out.println("2. Aggiungi studente");
        System.out.println("3. Media");
        System.out.println("4. Max");
        System.out.println("5. Min");
        System.out.println("6. Cerca");
        System.out.println("0. Esci");
        System.out.print("Scelta: ");
    }
}