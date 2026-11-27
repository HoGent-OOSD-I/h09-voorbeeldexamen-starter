package domein;

import persistentie.ArtiestMapper;

import java.util.List;

public class ArtiestRepository {
    
    private final List<Artiest> artiesten;

    public ArtiestRepository() {
        ArtiestMapper artiestMapper = new ArtiestMapper();
        artiesten = artiestMapper.geefArtiesten();
    }

    public List<Artiest> getArtiesten() {
        return List.copyOf(artiesten);
    }

}
