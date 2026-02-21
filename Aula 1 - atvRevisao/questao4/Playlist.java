public class Playlist {
    Musica head;

    public void adicionarMusica(String titulo, String artista){
        Musica faixa = new Musica(titulo, artista);

        if(head == null){
            head = faixa;
            return;
        }

        Musica atual = head;
        while (atual.proximo != null){
            atual = atual.proximo;
        }

        atual.proximo = faixa;
    }


    public void removerMusica(String titulo){
        if(head == null)return;

        if(head.titulo.equals(titulo)){
            head = head.proximo;
            return;
        }

        Musica atual = head;

        while(atual.proximo != null && !atual.proximo.titulo.equals(titulo)){
            atual = atual.proximo;
        }

        if(atual.proximo != null){
            atual.proximo = atual.proximo.proximo;
        }
    }

    public Musica buscarMusica(String titulo){
        Musica atual = head;

        while(atual != null){
            if(atual.titulo.equalsIgnoreCase(titulo)){
                return atual;
            }
            atual = atual.proximo;
        }

        return null;
    }

    public void listarMusicas(){
        if(head == null){
            System.out.println("Playlist Vazia!");
            return;
        }

        Musica atual = head;

        while(atual != null){
            System.out.println(atual.titulo + "(" + atual.artista + ")");
            atual = atual.proximo;
        }
    }

    public void exibirPlaylist(){
        if(head == null){
            System.out.println("Playlist Vazia!");
            return;
        }

        Musica atual = head;
        int posicao = 1;

        while(atual != null){
            System.out.println(posicao + ". " + atual.titulo + "(" + atual.artista + ")");
            atual = atual.proximo;
            posicao++;
        }
    }

}
