public class Kolo implements vybaveni{

    private String vyrobce;
    private String eviCislo;
    private boolean dostupnost;
    private int cenaZaDen = 300;

    public Kolo(String vyrobce, String eviCislo, boolean dostupnost) {
        this.vyrobce = vyrobce;
        this.eviCislo = eviCislo;
        this.dostupnost = dostupnost;
    }

    @Override
    public void vypisInformace() {
        System.out.println(getName()+": "+vyrobce+", "+eviCislo+", dostupné: "+(dostupnost ? "ano" : "ne"));


    }

    public String getVyrobce() {
        return vyrobce;
    }

    public String getEviCislo() {
        return eviCislo;
    }

    public int getCenaZaDen() {
        return cenaZaDen;
    }

    public boolean isDostupnost() {
        return dostupnost;
    }

    @Override
    public int getDelkaLyzi() {
        return 0;
    }

    @Override
    public int getMaxDojezd() {
        return 0;
    }

    @Override
    public String getName() {
        return "Kolo";
    }
}
