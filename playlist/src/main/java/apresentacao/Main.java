package apresentacao;

import java.util.List;

import negocio.CatalogoMusicas;
import negocio.MusicIterator;
import negocio.Musica;
import negocio.Playlist;
import negocio.PlusMusic;

public class Main {
    public static void main(String[] args) {
        Playlist playlistPop = new Playlist("PlayPop");
        Playlist playlistRock = new Playlist("PlayRock");

        List<Musica> musicasIniciais = CatalogoMusicas.getCatalogoCompleto();

        playlistPop.adicionarMusica(new Musica("Gimme More", "Britney Spears", "POP", 4)); // -> Dará erro, música não existe no catálogo
        playlistPop.adicionarMusica(new Musica("Locked out of Heaven", "Bruno Mars", "POP", 4));

        playlistPop.adicionarMusica(musicasIniciais.get(0));
        playlistPop.adicionarMusica(musicasIniciais.get(2));
        playlistPop.adicionarMusica(musicasIniciais.get(3));
        playlistPop.adicionarMusica(musicasIniciais.get(4));

        playlistRock.adicionarMusica(musicasIniciais.get(5));
        playlistRock.adicionarMusica(musicasIniciais.get(6));
        playlistRock.adicionarMusica(musicasIniciais.get(7));

        playlistPop.removerMusica(0);

        MusicIterator iterador = playlistPop.createIterator();
        MusicIterator iterador2 = playlistRock.createIterator();

        System.out.println("\n▶️ Tocando a playlist: " + playlistPop.getNomePlaylist());

        while (iterador.hasNext()){ // Pergunta: "Ainda tem música na fila?"
            Musica musicaAtual = iterador.next(); // Ação: "Me dê a próxima e ande com a fila"
            System.out.println(musicaAtual);
        }

        System.out.println("\n▶️ Tocando a playlist: " + playlistRock.getNomePlaylist());

        while (iterador2.hasNext()){ 
            Musica musicaAtual = iterador2.next(); 
            System.out.println(musicaAtual);
        }

        PlusMusic biblioteca = new PlusMusic();

        biblioteca.salvarPlaylist(playlistPop); // -> Adiciona playlist na biblioteca
        biblioteca.salvarPlaylist(playlistRock);
        biblioteca.listarPlaylists();
        biblioteca.removerPlaylist(playlistPop); // -> Remove playlistPop da biblioteca
    }
}
