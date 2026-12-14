
package escinema;

public class Cinema {

    private int[] sinistra = new int[100];
    private int[] centrale = new int[100];
    private int[] destra = new int[100];

    private int contSinistra = 0;
    private int contCentrale = 0;
    private int contDestra = 0;

    public int[] getSinistra() {
        return sinistra;
    }

    public void setSinistra(int[] sinistra) {
        this.sinistra = sinistra;
    }

    public int[] getCentrale() {
        return centrale;
    }

    public void setCentrale(int[] centrale) {
        this.centrale = centrale;
    }

    public int[] getDestra() {
        return destra;
    }

    public void setDestra(int[] destra) {
        this.destra = destra;
    }

    public int getContSinistra() {
        return contSinistra;
    }

    public void setContSinistra(int contSinistra) {
        this.contSinistra = contSinistra;
    }

    public int getContCentrale() {
        return contCentrale;
    }

    public void setContCentrale(int contCentrale) {
        this.contCentrale = contCentrale;
    }

    public int getContDestra() {
        return contDestra;
    }

    public void setContDestra(int contDestra) {
        this.contDestra = contDestra;
    }

    public void assegnaBiglietti(int spettatori) {

        for (int i = 0; i < spettatori; i++) {

            int biglietto = i + 1;

            if (i % 3 == 0) {
                getCentrale()[getContCentrale()] = biglietto;
                setContCentrale(getContCentrale() + 1);
            }
            else if (i % 3 == 1) {
                getSinistra()[getContSinistra()] = biglietto;
                setContSinistra(getContSinistra() + 1);
            }
            else {
                getDestra()[getContDestra()] = biglietto;
                setContDestra(getContDestra() + 1);
            }
        }
    }

    public void stampaBiglietti() {

        System.out.print("Zona sinistra: ");

        for (int i = 0; i < getContSinistra(); i++) {
            System.out.print(getSinistra()[i] + " ");
        }

        System.out.println();

        System.out.print("Zona centrale: ");

        for (int i = 0; i < getContCentrale(); i++) {
            System.out.print(getCentrale()[i] + " ");
        }

        System.out.println();

        System.out.print("Zona destra: ");

        for (int i = 0; i < getContDestra(); i++) {
            System.out.print(getDestra()[i] + " ");
        }

        System.out.println();
        
        System.out.println("Assegnati " + getContSinistra() + " posti a sinistra, " + getContCentrale() + " posti al centro, " + getContDestra() + " posti a destra.");
        
    }
}