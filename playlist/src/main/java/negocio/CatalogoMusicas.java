package negocio;

import java.util.ArrayList;
import java.util.List;

public class CatalogoMusicas {
    public static List<Musica> getCatalogoCompleto() {
        List<Musica> catalogo = new ArrayList<>();

        catalogo.add(new Musica("Die With a Smile", "Lady Gaga", "POP", 4));
        catalogo.add(new Musica("Downtown", "J Balvin", "POP", 3));
        catalogo.add(new Musica("Shameless", "Camila Cabello", "POP", 4));
        catalogo.add(new Musica("Happier Than Ever", "Billie Eilish", "POP", 5));
        catalogo.add(new Musica("The Greatest", "Sia", "POP", 4));
        catalogo.add(new Musica("Animals", "Maroon 5", "ROCK", 4));
        catalogo.add(new Musica("In The End", "Linkin Park", "ROCK", 4));
        catalogo.add(new Musica("Numb", "Linkin Park", "ROCK", 3));

        return catalogo;
    }
}
