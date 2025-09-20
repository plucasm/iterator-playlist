package negocio;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String nomePlaylist;
    private List<Musica> musicas = new ArrayList<>();

    public Playlist(String nomePlaylist){
        this.nomePlaylist = nomePlaylist;
    }

    public void adicionarMusica (Musica musica){
        List<Musica> catalogoOficial = CatalogoMusicas.getCatalogoCompleto();

        if (catalogoOficial.contains(musica)){
            musicas.add(musica);
            System.out.println(musica.getNome() + " adicionada a playlist " + this.nomePlaylist );
        } else {
            System.out.println("ERRO: A música " + musica.getNome() + 
            " não faz parte do catálogo oficial e não pode ser adicionada!\n");
        }
    }

    public void removerMusica (int indice){
        if (indice >= 0 && indice < musicas.size()){
            System.out.println("Música " + musicas.get(indice).getNome() + " removida");
            musicas.remove(indice);
        } else {
            System.out.println("Indice inválido!");
        }
    }

    public String getNomePlaylist() {return nomePlaylist;}
    public void setNomePlaylist(String nomePlaylist) {
        this.nomePlaylist = nomePlaylist;
    }

    public int getQuantidadeMusicas() {
    return this.musicas.size();
    }


    public MusicIterator createIterator() {
        return new PlaylistIterator(this.musicas);
    }

    
}
