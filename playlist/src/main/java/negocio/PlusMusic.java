package negocio;

import java.util.HashMap;
import java.util.Map;

public class PlusMusic {
    private Map<String, Playlist> playlists;

    public PlusMusic(){
        this.playlists = new HashMap<>();
    }

    public void criarPlaylist(String nomePlaylist){
        if (!playlists.containsKey(nomePlaylist)){
            Playlist novaPlaylist = new Playlist(nomePlaylist);
            playlists.put(nomePlaylist, novaPlaylist);
            System.out.println("Playlist " + nomePlaylist + " criada com sucesso!\n");
        } else {
            System.out.println("Erro: Já existe uma playlist com esse nome\n");
        }
    }

    public void salvarPlaylist(Playlist playlist){
        if(!playlists.containsKey(playlist.getNomePlaylist())){
            playlists.put(playlist.getNomePlaylist(), playlist);
            System.out.println("\nPlaylist " + playlist.getNomePlaylist() + " salva.\n");
        } else {
            System.out.println("Erro: Já existe uma playlist com esse nome.\n");
        }
    }

    public void removerPlaylist(Playlist playlist) {
        if(playlists.containsKey(playlist.getNomePlaylist())){
            playlists.remove(playlist.getNomePlaylist(), playlist);
            System.out.println("Playlist " + playlist.getNomePlaylist() + " removida.\n");
        } else {
            System.out.println("Erro: Playlist não encontrada!\n");
        }
    }

    public Playlist getPlaylist(String nomePlaylist){
        return playlists.get(nomePlaylist);
    }

    public void listarPlaylists() {
        System.out.println("==== MINHAS PLAYLISTS ====");
        if(playlists.isEmpty()){
            System.out.println("Nenhuma playlist salva ainda.");
            return;
        }

        // O método keySet() nos dá todos os nomes (chaves) do nosso Map
        for(String nomePlaylist : playlists.keySet()){
            Playlist p = playlists.get(nomePlaylist);
            System.out.println(p.getNomePlaylist() + "( " + p.getQuantidadeMusicas() + " músicas )\n");
        }
    }
}
