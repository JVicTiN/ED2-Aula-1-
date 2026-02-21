
import java.util.Scanner;

public class EX4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Playlist lista = new Playlist();
        
        int opcao = 0;
        while(opcao != 6){
            System.out.println("\n======== Menu ========");
            System.out.println("(1) Adicionar Musica");
            System.out.println("(2) Remover Musica");
            System.out.println("(3) Buscar Musica");
            System.out.println("(4) Listar Musicas");
            System.out.println("(5) Exibir Playlist");
            System.out.println("(6) Encerrar Programa");
            System.out.println("=======================\n");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch(opcao){
                case 1:
                    System.out.print("Digite o titulo de musica: ");
                    String titulo = sc.nextLine();

                    System.out.print("Digite o nome do artista: ");
                    String artista = sc.nextLine();

                    lista.adicionarMusica(titulo, artista);
                    System.out.println("Musica adicionada: " + titulo + "(" + artista + ")");
                    break;

                case 2:
                    System.out.print("Digite o nome da Faixa: ");
                    String tituloRemover = sc.nextLine();

                    lista.removerMusica(tituloRemover);

                    System.out.println("Faixa Removida");
                    break;

                case 3:
                    System.out.print("Digite o nome da Faixa: ");
                    String tituloBuscar = sc.nextLine();

                    Musica encontrada = lista.buscarMusica(tituloBuscar);

                    if(encontrada != null){
                        System.out.println("Faixa encontrada: " + encontrada.titulo + "(" + encontrada.artista + ")");
                    }
                    else{
                        System.out.println("Faixa não encontrada!");
                    }
                    break;

                case 4:
                    System.out.println("Todas as Faixas: ");
                    lista.listarMusicas();
                    break;
                    
                case 5:
                    System.out.println("----- Playlist -----");
                    lista.exibirPlaylist();
                    break;

                case 6:
                    System.out.println("Encerrando Programa...\n");
                    break;

                default:
                    System.out.println("Opção Inválida!");
            }
        }

        sc.close();

    }
}
