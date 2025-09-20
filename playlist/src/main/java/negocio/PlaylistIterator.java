package negocio;

import java.util.List;
import java.util.NoSuchElementException;

public class PlaylistIterator implements MusicIterator{
    private List<Musica> musicas; 
    private int posicaoAtual = 0;

    public PlaylistIterator(List<Musica> musicas) {
        this.musicas = musicas;
    }

    @Override
    public boolean hasNext() {
        return posicaoAtual < musicas.size();
    }

    @Override
    public Musica next() {
        if(!hasNext()){
            throw new NoSuchElementException();
        }
        Musica proximaMusica = musicas.get(posicaoAtual);
        posicaoAtual++;
        return proximaMusica;
    }
}
