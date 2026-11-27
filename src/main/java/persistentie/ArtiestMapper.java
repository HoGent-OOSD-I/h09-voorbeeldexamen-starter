package persistentie;

import domein.Artiest;
import util.Stem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArtiestMapper {

    public List<Artiest> geefArtiesten() {
        return new ArrayList<>(Arrays.asList(//
                // new Artiest("Lauren", "Spencer Smitty", LocalDate.of(2000, 10, 24),
                // Stem.TENOR),
                new Artiest("Charlotte", "Adigéry", LocalDate.of(1984, 9, 17), Stem.ALT),
                new Artiest("Grace", "Ives", LocalDate.of(2005, 2, 10), Stem.TENOR),
                new Artiest("Ayra", "Starr", LocalDate.of(2000, 8, 9), Stem.TENOR),
                new Artiest("Yasmin", "Williams", LocalDate.of(2002, 10, 24), Stem.BAS),
                new Artiest("Akai", "Solo", LocalDate.of(2006, 10, 24), Stem.ALT)));
    }
}
