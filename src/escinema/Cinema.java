
package escinema;

import java.util.ArrayList;

public class Cinema {

    private ArrayList<Integer> sinistra = new ArrayList<Integer>();
    private ArrayList<Integer> centrale = new ArrayList<Integer>();
    private ArrayList<Integer> destra = new ArrayList<Integer>();

    private int numeroSpettatori;
    private int spettatoriEsclusi;

    public ArrayList<Integer> getSinistra() {
        return sinistra;
    }

    public void setSinistra(ArrayList<Integer> sinistra) {
        this.sinistra = sinistra;
    }

    public ArrayList<Integer> getCentrale() {
        return centrale;
    }

    public void setCentrale(ArrayList<Integer> centrale) {
        this.centrale = centrale;
    }

    public ArrayList<Integer> getDestra() {
        return destra;
    }

    public void setDestra(ArrayList<Integer> destra) {
        this.destra = destra;
    }

    public int getNumeroSpettatori() {
        return numeroSpettatori;
    }

    public void setNumeroSpettatori(int numeroSpettatori) {
        if (numeroSpettatori > 0) {
            this.numeroSpettatori = numeroSpettatori;
        }
    }

    public int getSpettatoriEsclusi() {
        return spettatoriEsclusi;
    }

    public void assegnaBiglietti() {

        spettatoriEsclusi = 0;

        for (int i = 0; i < getNumeroSpettatori() && i < 300; i++) {

            int biglietto = i + 1;

            if (i % 3 == 0) {
                getCentrale().add(biglietto);
            }
            else if (i % 3 == 1) {
                getSinistra().add(biglietto);
            }
            else {
                getDestra().add(biglietto);
            }
        }

        if (getNumeroSpettatori() > 300) {
            spettatoriEsclusi = getNumeroSpettatori() - 300;
        }
    }

    public void stampaRiepilogo() {

        System.out.println("Zona sinistra:");
        for (int i = 0; i < getSinistra().size(); i++) {
            System.out.print(getSinistra().get(i) + " ");
        }

        System.out.println("\n");

        System.out.println("Zona centrale:");
        for (int i = 0; i < getCentrale().size(); i++) {
            System.out.print(getCentrale().get(i) + " ");
        }

        System.out.println("\n");

        System.out.println("Zona destra:");
        for (int i = 0; i < getDestra().size(); i++) {
            System.out.print(getDestra().get(i) + " ");
        }

        System.out.println("\n");

        System.out.println("Posti assegnati a sinistra: " + getSinistra().size());
        System.out.println("Posti assegnati al centro: " + getCentrale().size());
        System.out.println("Posti assegnati a destra: " + getDestra().size());

        System.out.println("Totale posti occupati: " +
                (getSinistra().size() + getCentrale().size() + getDestra().size()));

        System.out.println("Spettatori esclusi: " + getSpettatoriEsclusi());
    }
}