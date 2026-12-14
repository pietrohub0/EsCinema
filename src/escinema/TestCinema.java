package escinema;

import java.util.Scanner; 

public class TestCinema {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Cinema cinema = new Cinema();

        System.out.println("Inserisci il numero di spettatori:");
        int spettatori = input.nextInt();

        if (spettatori <=0 || spettatori > 300) {
            System.out.println("Numero di spettatori non valido.");
        }
        else {
            cinema.assegnaBiglietti(spettatori);
            cinema.stampaBiglietti();
        }

        input.close();
    }
}