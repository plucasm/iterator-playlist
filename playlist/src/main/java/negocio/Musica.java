package negocio;

import java.util.Objects; 

public class Musica {
    private String nome;
    private String cantorBanda;
    private String genero;
    private int duracaoMinutos;

    public Musica (String nome, String cantorBanda, String genero, int duracaoMinutos){
        this.nome = nome;
        this.cantorBanda = cantorBanda;
        this.genero = genero;
        this.duracaoMinutos = duracaoMinutos;
    }

    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}

    public String getCantorBanda() {return cantorBanda;}
    public void setCantorBanda(String cantorBanda) {this.cantorBanda = cantorBanda;}

    public String getGenero() {return genero;}
    public void setGenero(String genero) {this.genero = genero;}

    public int getDuracaoMinutos() {return duracaoMinutos;}
    public void setDuracaoMinutos(int duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Musica musica = (Musica) o;
        // Definimos que duas músicas são iguais se o nome e o artista forem iguais
        return Objects.equals(nome, musica.nome) &&
               Objects.equals(cantorBanda, musica.cantorBanda);
    }

    @Override
    public int hashCode() {
        // Usa os mesmos campos do equals para gerar o hash code
        return Objects.hash(nome, cantorBanda);
    }

    @Override
    public String toString() {
        return String.format("Música: %s | Artista: %s | Genero: %s" , this.nome, this.cantorBanda, this.genero);
    }
}
