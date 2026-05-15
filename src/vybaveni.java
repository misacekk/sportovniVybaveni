public interface vybaveni {

    public default void vypisInformace() {

    }

    String getName();

    String getVyrobce();

    String getEviCislo();

    int getCenaZaDen();

    boolean isDostupnost();

    int getDelkaLyzi();

    int getMaxDojezd();
}
