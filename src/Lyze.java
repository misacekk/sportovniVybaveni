public class Lyze implements vybaveni{

    private String vyrobce;
    private String eviCislo;
    private int delkaLyzi;
    private boolean dostupnost;
    private int cenaZaDen = 250;

    public Lyze(String vyrobce, String eviCislo, int delkaLyzi, boolean dostupnost) {
        this.vyrobce = vyrobce;
        this.eviCislo = eviCislo;
        this.dostupnost = dostupnost;
        this.delkaLyzi = delkaLyzi;
    }

    public String getVyrobce() {
        return vyrobce;
    }

    public String getEviCislo() {
        return eviCislo;
    }

    public int getDelkaLyzi() {
        return delkaLyzi;
    }

    @Override
    public int getMaxDojezd() {
        return 0;
    }

    public int getCenaZaDen() {
        return cenaZaDen;
    }

    public boolean isDostupnost() {
        return dostupnost;
    }

    @Override
    public void vypisInformace() {
        System.out.println(getName()+": "+vyrobce+", "+eviCislo+", "+delkaLyzi+" cm, dostupné: "+(dostupnost ? "ano" : "ne"));
    }

    @Override
    public String getName() {
        return "Lyže";
    }
}
