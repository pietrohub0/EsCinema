package escinema;

import java.util.Scanner;

public class TestCinema {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Cinema cinema = new Cinema();

        int spettatori;

        do {
            System.out.println("Inserisci il numero di spettatori:");
            spettatori = input.nextInt();

            if (spettatori <= 0) {
                System.out.println("Numero non valido. Riprova.");
            }

        } while (spettatori <= 0);

        cinema.setNumeroSpettatori(spettatori);

        cinema.assegnaBiglietti();

        cinema.stampaRiepilogo();

        input.close();

        System.exit(0);
    }
}