
package escinema;

import java.util.ArrayList;

public class Cinema {

    private ArrayList<Integer> sinistra = new ArrayList<Integer>();
    private ArrayList<Integer> centrale = new ArrayList<Integer>();
    private ArrayList<Integer> destra = new ArrayList<Integer>();

    private int numeroSpettatori;

    public ArrayList<Integer> getSinistra() {
        return new ArrayList<Integer>(sinistra);
    }

    public void setSinistra(ArrayList<Integer> sinistra) {
        this.sinistra = new ArrayList<Integer>(sinistra);
    }

    public ArrayList<Integer> getCentrale() {
        return new ArrayList<Integer>(centrale);
    }

    public void setCentrale(ArrayList<Integer> centrale) {
        this.centrale = new ArrayList<Integer>(centrale);
    }

    public ArrayList<Integer> getDestra() {
        return new ArrayList<Integer>(destra);
    }

    public void setDestra(ArrayList<Integer> destra) {
        this.destra = new ArrayList<Integer>(destra);
    }

    public int getNumeroSpettatori() {
        return numeroSpettatori;
    }

    public void setNumeroSpettatori(int numeroSpettatori) {

        if (numeroSpettatori > 0 && numeroSpettatori <= 300) {
            this.numeroSpettatori = numeroSpettatori;
        }
    }

    public void assegnaBiglietti() {

        for (int i = 0; i < getNumeroSpettatori(); i++) {

            int biglietto = i + 1;

            if (i % 3 == 0) {
                centrale.add(biglietto);
            }
            else if (i % 3 == 1) {
                sinistra.add(biglietto);
            }
            else {
                destra.add(biglietto);
            }
        }
    }

    public void stampaRiepilogo() {

        System.out.println("Zona sinistra: " + getSinistra());

        System.out.println("Zona centrale: " + getCentrale());

        System.out.println("Zona destra: " + getDestra());

        System.out.println();

        System.out.println("Assegnati " + getSinistra().size() + " posti a sinistra, " + getCentrale().size() + " posti al centro, " + getDestra().size() + " posti a destra.");

        System.out.println("Totale spettatori: " +
                (getSinistra().size() + getCentrale().size() +
                getDestra().size()));
    }
}