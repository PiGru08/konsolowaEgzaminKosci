import java.util.Random;

public class Kosc {
    public static int liczbaInstancji = 0;
    public String[] obrazy = {
            "kosc0.png", "kosc1.png", "kosc2.png",
            "kosc3.png", "kosc4.png", "kosc5.png", "kosc6.png"
    };
    public int liczbaOczek;
    public int idObrazku;
    public boolean dostepna;

    public Kosc(int liczbaOczek) {
        if(liczbaOczek <1 || liczbaOczek>6){
            liczbaOczek = 0;
        }
        this.liczbaOczek = liczbaOczek;
        this.idObrazku = liczbaOczek;
        this.dostepna = true;

        liczbaInstancji++;
    }
    public Kosc() {
        Random rand = new Random();
        int losowa = rand.nextInt(6) + 1;

        this.liczbaOczek = losowa;
        this.idObrazku = losowa;
        this.dostepna = true;

        liczbaInstancji++;
    }
    public void rzut() {
        if (dostepna) {
            Random rand = new Random();
            int losowa = rand.nextInt(6) + 1;

            this.liczbaOczek = losowa;
            this.idObrazku = losowa;
        }
    }
    public void blokuj() {
        this.dostepna = false;
    }
    public String pobierzSlownie() {
        switch (liczbaOczek) {
            case 1: return "jeden";
            case 2: return "dwa";
            case 3: return "trzy";
            case 4: return "cztery";
            case 5: return "pięć";
            case 6: return "sześć";
            default: return "zero";
        }
    }

}
