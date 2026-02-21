public class Musica {
    String titulo;
    String artista;
    Musica proximo;

    Musica(String titulo, String artista){
        this.titulo = titulo;
        this.artista = artista;
        this.proximo = null;
    }
}
