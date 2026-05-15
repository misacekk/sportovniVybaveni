import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EvidenceVybaveni evidenceVybaveni = new EvidenceVybaveni();
        ArrayList<vybaveni> vybavenis = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        vybavenis.add(new Kolo("Author", "K001", true));
        vybavenis.add(new Kolo("Kellys", "K002", false ));

        vybavenis.add(new Lyze("Atomic", "L001", 175, true));
        vybavenis.add(new Lyze("Fischer", "LOO2", 165, false));

        vybavenis.add(new Elektrokolobezka("Xiaomi", "E001", 45, false));
        vybavenis.add(new Elektrokolobezka("Sencor", "E002", 35, true));

        System.out.println("Na kolik dní chcete vypočítat cenu?");
        int index =  sc.nextInt();

        System.out.println("=== VŠECHNO VYBAVENÍ ===");
        for (vybaveni vybaveni : vybavenis) {
            vybaveni.vypisInformace();
        }

        System.out.println(" ");

        System.out.println("===DOSTUPNÉ VYBAVENÍ ===");
        for (vybaveni vybaveni : vybavenis) {
            if(vybaveni.isDostupnost()) {
                vybaveni.vypisInformace();
            }
        }

        System.out.println(" ");

        System.out.println("=== CENY NA "+index+" DNY ===");
            for (vybaveni vybaveni : vybavenis) {
                if (vybaveni.getMaxDojezd() > 40) {
                    System.out.println(vybaveni.getEviCislo() + ": " + (vybaveni.getCenaZaDen() * index + 200) + "Kč");
                } else if (vybaveni.getDelkaLyzi() > 170) {
                    System.out.println(vybaveni.getEviCislo() + ": " + (vybaveni.getCenaZaDen() * index + 100) + "Kč");
                } else {
                    System.out.println(vybaveni.getEviCislo() + ": " + vybaveni.getCenaZaDen() * index + "Kč");
                }
        }
        System.out.println(" ");
        System.out.println("=== CELKOVÁ CENA DOSTUPNÉHO VYBAVENÍ NA "+index+" DNY");
        int celkovaCena = 0;
        for (vybaveni vybaveni : vybavenis) {
            if (vybaveni.isDostupnost()) {
                if (vybaveni.getMaxDojezd() > 40) {
                    celkovaCena += ((vybaveni.getCenaZaDen() * index) + 200);
                } else if (vybaveni.getDelkaLyzi() > 170) {
                    celkovaCena += ((vybaveni.getCenaZaDen() * index) + 100);
                } else {
                    celkovaCena += (vybaveni.getCenaZaDen() * index);
                }
            }
        }
        System.out.println(celkovaCena+" Kč");

    }
}