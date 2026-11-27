package domein;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import util.Stem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TeamTest {

    private static final int MIN_AANTAL_ARTIESTEN = 5;

    @ParameterizedTest
    @ValueSource(strings = {"X", "Coachvoornaam", "Mr. X"})
    void maakTeam_GeldigeCoachVoornaam_MaaktTeam(String coachVoornaam) {
        new Team(coachVoornaam, "Coachnaam", geefArtiestenVoorTeam(MIN_AANTAL_ARTIESTEN));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"     ", "\t\t"})
    void maakTeam_OngeldigeCoachVoornaam_WerptException(String coachVoornaam) {
        assertThrows(IllegalArgumentException.class,
                () -> new Team(coachVoornaam, "Coachnaam", geefArtiestenVoorTeam(MIN_AANTAL_ARTIESTEN)));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"Coachnaam"})
    void maakTeam_GeldigeCoachNaam_MaaktTeam(String coachnaam) {
        new Team("CoachVoornaam", coachnaam, geefArtiestenVoorTeam(MIN_AANTAL_ARTIESTEN));
    }

    @ParameterizedTest
    @ValueSource(ints = {5, 8})
    void maakTeam_GeldigAantalArtiesten_MaaktTeam(int aantalArtiesten) {
        List<Artiest> artiesten = geefArtiestenVoorTeam(aantalArtiesten);
        Team team = new Team("CoachVoornaam", artiesten);
        assertIterableEquals(artiesten, team.getArtiesten());
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 2})
    void maakTeam_OngeldigAantalArtiesten_WerptException(int aantalArtiesten) {
        assertThrows(IllegalArgumentException.class,
                () -> new Team("CoachVoornaam", geefArtiestenVoorTeam(aantalArtiesten)));
    }

    @ParameterizedTest
    @NullAndEmptySource
    void maakTeam_OngeldigAantalArtiesten_WerptException(List<Artiest> artiesten) {
        assertThrows(IllegalArgumentException.class, () -> new Team("CoachVoornaam", artiesten));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 5})
    void geefWinnaar_TeamHeeftNogMeerDan1Artiest_RetourneertNull(int aantalArtiesten) {
        Team team = geefTeam(aantalArtiesten);
        Artiest winnaar = team.geefWinnaar();
        assertNull(winnaar);
    }

    @Test
    void geefWinnaar_TeamHeeftNog1Artiest_RetourneertDeArtiest() {
        Team team = geefTeam(1);
        Artiest winnaar = team.geefWinnaar();
        assertNotNull(winnaar);
        assertEquals("Naam_4", winnaar.getNaam());
    }

    @Test
    void geefArtiestenMetStem_TeamMetArtiestenMetGevraagdeStem_RetourneertArtiestenMetOvereenkomstigeStem() {
        Team team = geefTeamMet3TenorsEnGeenAlten();
        List<Artiest> artiesten = new ArrayList<>(team.getArtiesten());
        List<Artiest> tenors = team.geefArtiestenMetStem(Stem.TENOR);
        assertEquals(3, tenors.size());
        assertTrue(tenors.contains(artiesten.get(1)));
        assertTrue(tenors.contains(artiesten.get(4)));
        assertTrue(tenors.contains(artiesten.get(7)));
    }

    @Test
    void geefArtiestenMetStem_TeamZonderArtiestenMetGevraagdeStem_RetourneertLegeLijst() {
        Team team = geefTeamMet3TenorsEnGeenAlten();
        List<Artiest> alten = team.geefArtiestenMetStem(Stem.ALT);
        assertTrue(alten.isEmpty());
    }

    @ParameterizedTest
    @ValueSource(ints = {2, MIN_AANTAL_ARTIESTEN})
    void geefWillekeurigBattleDuo_TeamMetGenoegArtiesten_RetourneertEenWillekeurigDuo(int aantalArtiestenInTeam) {
        Team team = geefTeam(aantalArtiestenInTeam);
        List<Artiest> artiesten = team.getArtiesten();
        boolean[] gekozen = new boolean[artiesten.size()];
        for (int i = 0; i < 100; i++) {
            Artiest[] duo = team.geefWillekeurigBattleDuo();
            assertEquals(2, duo.length, "Een battle duo bestaat uit exact twee artiesten");
            assertNotEquals(duo[0], duo[1], "Een battle moet uit twee verschillende artiesten bestaan");
            gekozen[artiesten.indexOf(duo[0])] = true;
            gekozen[artiesten.indexOf(duo[1])] = true;
        }
        for (boolean b : gekozen) {
            assertTrue(b, "Elke artiest moet kunnen voorkomen in een battle duo");
        }
    }

    @Test
    void geefWillekeurigBattleDuo_TeamMet1Artiest_RetourneertEenLegeArray() {
        Team team = geefTeam(1);
        assertEquals(0, team.geefWillekeurigBattleDuo().length);
    }

    @Test
    void laatArtiestVertrekken_TeamHeeftGeenArtiestMetOpgegevenNaam_LaatTeamOngewijzigd() {
        Team team = geefTeam(MIN_AANTAL_ARTIESTEN);
        List<Artiest> artiesten = new ArrayList<>(team.getArtiesten());
        team.laatArtiestVertrekken("ErIsGeenArtiestMetDezeNaam");
        assertIterableEquals(artiesten, team.getArtiesten());
    }

    @ParameterizedTest
    @ValueSource(strings = {"Naam_4", "NaamVanArtiestNietInTeam"})
    void laatArtiestVertrekken_TeamHeeftMaar1Artiest_LaatTeamOngewijzigd(String artiestNaam) {
        Team team = geefTeam(1);
        team.laatArtiestVertrekken(artiestNaam);
        assertEquals(1, team.getArtiesten().size());
        assertEquals("Naam_4", team.getArtiesten().get(0).getNaam());
    }

    @ParameterizedTest
    @ValueSource(ints = {2, MIN_AANTAL_ARTIESTEN})
    void laatArtiestVertrekken_TeamHeeftMeerDan1ArtiestEnHeeftEenArtiestMetOpgegevenNaam_VerwijdertDeArtiest(
            int aantalArtiestenInTeam) {
        Team team = geefTeam(aantalArtiestenInTeam);
        List<Artiest> artiesten = team.getArtiesten();
        List<Artiest> copyVanArtiesten = new ArrayList<>(artiesten);
        Artiest artiest = artiesten.get(1);
        team.laatArtiestVertrekken(artiest.getNaam());
        assertEquals(aantalArtiestenInTeam - 1, team.getArtiesten().size());
        for (Artiest a : copyVanArtiesten) {
            if (!a.equals(artiest))
                assertTrue(team.getArtiesten().contains(a));
            else
                assertFalse(team.getArtiesten().contains(a));
        }
    }

    private List<Artiest> geefArtiestenVoorTeam(int aantal) {
        List<Artiest> resultaat = new ArrayList<>();
        for (int i = 0; i < aantal; i++) {
            resultaat.add(new Artiest("Voornaam_" + i, "Naam_" + i, LocalDate.of(2005, 1, 1),
                    Stem.values()[i % Stem.values().length]));
        }
        return resultaat;
    }

    private Team geefTeam(int aantalArtiesten) {
        Team team = new Team("CoachVoornaam", geefArtiestenVoorTeam(Math.max(MIN_AANTAL_ARTIESTEN, aantalArtiesten)));
        if (aantalArtiesten < MIN_AANTAL_ARTIESTEN)
            for (int i = 0; i < MIN_AANTAL_ARTIESTEN - aantalArtiesten; i++) {
                team.laatArtiestVertrekken("Naam_" + i);
            }
        return team;
    }

    private Team geefTeamMet3TenorsEnGeenAlten() {
        List<Artiest> artiesten = new ArrayList<>();
        for (int i = 1; i <= 8; i++) {
            artiesten.add(new Artiest("Voornaam_" + i, "Naam_" + i, LocalDate.of(2005, 1, 1),
                    i % 3 == 0 ? Stem.BAS : i % 3 == 1 ? Stem.SOPRAAN : Stem.TENOR));
        }
        return new Team("Coachvoornaam", artiesten);
    }
}
