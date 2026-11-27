package domein;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import util.Stem;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArtiestTest {

    @ParameterizedTest
    @ValueSource(strings = {"An", "Annemie"})
    void maakArtiest_GeldigeVoorNaam_MaaktArtiestMetOpgegevenVoornaam(String voornaam) {
        Artiest artiest = new Artiest(voornaam, "Naam", LocalDate.of(2005, 1, 1), Stem.BAS);
        assertEquals(voornaam, artiest.getVoornaam());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"X", "     ", "\t\t"})
    void maakArtiest_OngeldigeVoorNaam_WerptException(String voornaam) {
        assertThrows(IllegalArgumentException.class,
                () -> new Artiest(voornaam, "Naam", LocalDate.of(2005, 1, 1), Stem.BAS));
    }

    @ParameterizedTest
    @ValueSource(strings = {"An", "Annemie"})
    void maakArtiest_GeldigeNaam_MaaktArtiestMetOpgegevenNaam(String naam) {
        Artiest artiest = new Artiest("Voornaam", naam, LocalDate.of(2005, 1, 1), Stem.BAS);
        assertEquals(naam, artiest.getNaam());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"X", "     ", "\t\t"})
    void maakArtiest_OngeldigeNaam_WerptException(String naam) {
        assertThrows(IllegalArgumentException.class,
                () -> new Artiest("Voornaam", naam, LocalDate.of(2005, 1, 1), Stem.BAS));
    }

    @Test
    void maakArtiest_GeldigeStem_MaaktArtiestMetOpgegevenStem() {
        Artiest artiest = new Artiest("Voornaam", "Naam", LocalDate.of(2005, 1, 1), Stem.BAS);
        assertEquals(Stem.BAS, artiest.getStem());
    }

    @Test
    void maakArtiest_StemIsNull_WerptException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Artiest("Voornaam", "Naam", LocalDate.of(2005, 1, 1), null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"2007-12-31", "2005-02-14"})
    void maakArtiest_GeldigeGeboortedatum_MaaktArtiest(String datum) {
        LocalDate geboortedatum = datum == null ? null : LocalDate.parse(datum);
        new Artiest("Voornaam", "Naam", geboortedatum, Stem.BAS);
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"2008-01-01", "2009-02-14"})
    void maakArtiest_OngeldigeGeboortedatum_WerptException(String datum) {
        LocalDate geboortedatum = datum == null ? null : LocalDate.parse(datum);
        assertThrows(IllegalArgumentException.class, () -> new Artiest("Voornaam", "Naam", geboortedatum, Stem.BAS));
    }
}
