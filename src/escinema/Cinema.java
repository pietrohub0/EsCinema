
package escinema;

import java.util.ArrayList;

public class Cinema {

    private ArrayList<Integer> sinistra = new ArrayList<Integer>();
    private ArrayList<Integer> centrale = new ArrayList<Integer>();
    private ArrayList<Integer> destra = new ArrayList<Integer>();
    private ArrayList<Integer> listaAttesa = new ArrayList<Integer>();

    private int numeroSpettatori;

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

    public ArrayList<Integer> getListaAttesa() {
        return listaAttesa;
    }

    public void setListaAttesa(ArrayList<Integer> listaAttesa) {
        this.listaAttesa = listaAttesa;
    }

    public int getNumeroSpettatori() {
        return numeroSpettatori;
    }

    public void setNumeroSpettatori(int numeroSpettatori) {
        if (numeroSpettatori > 0) {
            this.numeroSpettatori = numeroSpettatori;
        }
    }

    public void assegnaBiglietti() {

        for (int i = 0; i < getNumeroSpettatori(); i++) {

            int biglietto = i + 1;

            if (i < 300) {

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
            else {
                getListaAttesa().add(biglietto);
            }
        }
    }

    public void stampaRiepilogo() {

        System.out.println("Zona sinistra: " + getSinistra());

        System.out.println("Zona centrale: " + getCentrale());

        System.out.println("Zona destra: " + getDestra());

        System.out.println();

        System.out.println("Posti assegnati a sinistra: " + getSinistra().size());

        System.out.println("Posti assegnati al centro: " + getCentrale().size());

        System.out.println("Posti assegnati a destra: " + getDestra().size());

        System.out.println("Totale posti occupati: " +
                (getSinistra().size() + getCentrale().size() + getDestra().size()));

        System.out.println("Spettatori in lista d'attesa: " + getListaAttesa().size());

        System.out.println("Biglietti in lista d'attesa: " + getListaAttesa());
    }
}