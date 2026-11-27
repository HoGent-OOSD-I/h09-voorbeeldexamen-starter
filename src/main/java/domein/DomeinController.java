package domein;

import dto.ArtiestDTO;
import util.Stem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DomeinController {
    private final ArtiestRepository artiestRepo;
    private Team team;

    public DomeinController() {
        artiestRepo = new ArtiestRepository();
        team = new Team("Natalia", new ArrayList<>(artiestRepo.getArtiesten()));
    }

    public void laatArtiestVertrekken(String naam) {
        team.laatArtiestVertrekken(naam);
    }

    public String geefTeamnaam() {
        return team.toString();
    }

    public ArtiestDTO[] geefArtiestenMetStem(Stem stem) {
        // TODO
        return null;
    }

    public ArtiestDTO geefWinnaar() {
        // TODO
        return null;
    }

    public ArtiestDTO[] geefWillekeurigBattleDuo() {
        return maakDTOs(Arrays.asList(team.geefWillekeurigBattleDuo()));
    }

    private ArtiestDTO[] maakDTOs(List<Artiest> artiesten) {
        // TODO
        return null;
    }
}
