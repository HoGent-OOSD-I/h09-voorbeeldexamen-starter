package cui;

import domein.DomeinController;
import util.Stem;

import java.util.Scanner;

public class TheVoiceApp {
    private static final String[] MENU_OPTIES = {"Toon alle artiesten", "Toon alle artiesten met bepaalde stem",
            "Stel een battle duo samen", "Laat een artiest het team verlaten", "Toon winnaar", "Stoppen"};
    private final DomeinController dc;
    private final Scanner invoer;

    public TheVoiceApp(DomeinController dc) {
        this.dc = dc;
        this.invoer = new Scanner(System.in);
    }

    private void toonArtiestenMetStem(Stem stem) {
        // TODO
    }

    private void kiesEnToonBattleDuo() {
        // TODO
    }

    private void toonWinnaar() {
        // TODO
    }

    private void laatArtiestVertrekken() {
        // TODO
    }

    private Stem geefStem() {
        // TODO
    }

    public void start() {
        toonMenu();
    }

    public void toonAlleArtiesten() {
        System.out.println("Overzicht alle artiesten:");
        for (Stem stem : Stem.values()) {
            toonArtiestenMetStem(stem);
        }
    }

    private void toonMenu() {
        int laatsteKeuze = MENU_OPTIES.length;
        int keuze = geefKeuze(laatsteKeuze);
        while (keuze != laatsteKeuze) {
            switch (keuze) {
                case 1 -> toonAlleArtiesten();
                case 2 -> toonArtiestenMetStem(geefStem());
                case 3 -> kiesEnToonBattleDuo();
                case 4 -> laatArtiestVertrekken();
                case 5 -> toonWinnaar();
            }
            keuze = geefKeuze(laatsteKeuze);
        }
    }

    private int geefKeuze(int bovengrens) {
        int keuze;
        boolean geldigeKeuze;
        do {
            String team = dc.geefTeamnaam();
            System.out.printf("%n%s%n%s%n", team, "=".repeat(team.length()));
            for (int i = 0; i < MENU_OPTIES.length; i++) {
                System.out.printf("%d. %s.%n", i + 1, MENU_OPTIES[i]);
            }
            System.out.printf("Geef je keuze in (1-%d): ", bovengrens);
            keuze = invoer.nextInt();
            geldigeKeuze = keuze >= 1 && keuze <= bovengrens;
            if (!geldigeKeuze)
                System.out.printf("Maak een geldige keuze (1-%d)...%n%n", MENU_OPTIES.length);
        } while (!geldigeKeuze);
        invoer.nextLine();
        System.out.println();
        return keuze;
    }

}