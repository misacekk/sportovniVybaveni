public class Elektrokolobezka implements vybaveni{

    private String vyrobce;
    private String eviCislo;
    private int maxDojezd;
    private boolean dostupnost;
    private int cenaZaDen = 400;

    public Elektrokolobezka(String vyrobce, String eviCislo, int maxDojezd, boolean dostupnost) {
        this.vyrobce = vyrobce;
        this.eviCislo = eviCislo;
        this.dostupnost = dostupnost;
        this.maxDojezd = maxDojezd;
    }

    public String getVyrobce() {
        return vyrobce;
    }

    public String getEviCislo() {
        return eviCislo;
    }

    public int getMaxDojezd() {
        return maxDojezd;
    }

    public boolean isDostupnost() {
        return dostupnost;
    }

    @Override
    public int getDelkaLyzi() {
        return 0;
    }

    public int getCenaZaDen() {
        return cenaZaDen;
    }

    @Override
    public void vypisInformace() {
        System.out.println(getName()+": "+vyrobce+", "+eviCislo+", "+maxDojezd+" km, dostupné: "+(dostupnost ? "ano" : "ne"));
    }

    @Override
    public String getName() {
        return "Elektrokoloběžka";
    }
}
