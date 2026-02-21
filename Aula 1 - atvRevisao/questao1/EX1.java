import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class EX1{

    public static class Projeto{
        int idAluno;
        String nomeArquivo;
        int numeroPaginas;

        public Projeto(int idAluno, String nomeArquivo, int numeroPaginas){
            this.idAluno = idAluno;
            this.nomeArquivo = nomeArquivo;
            this.numeroPaginas = numeroPaginas;
        }

        @Override
        public String toString() {
            return "\nidAluno = " + idAluno +
                    "\nnomeArquivo = " + nomeArquivo +
                    "\nnumeroPaginas = " + numeroPaginas + "\n";
        }
    }

    public static void main(String[] args) {
        
        Queue<Projeto> fila = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int opcao = 0;

        while(opcao != 5){
            System.out.println("======== Menu de Impressão ========");
            System.out.println("(1) Adicionar trabalho");
            System.out.println("(2) Imprimir próximo trabahlo");
            System.out.println("(3) Verificar fila vazia");
            System.out.println("(4) Exibir fila");
            System.out.println("(5) Encerrar programa");
            System.out.println("==================================\n");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();
            System.out.println("\n");

            switch(opcao){
                case 1:
                    System.out.println("Preencha os Dados");

                    System.out.print("id aluno: ");
                    int idAluno = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome arquivo: ");
                    String nomeArquivo = sc.nextLine();

                    System.out.print("numero de Paginas: ");
                    int numeroPaginas = sc.nextInt();
                    sc.nextLine();

                    Projeto p = new Projeto(idAluno, nomeArquivo, numeroPaginas);
                    fila.add(p);

                    System.out.println("Trabalho adicionado com sucesso!\n");
                    break;

                case 2:
                    if(fila.isEmpty()){
                        System.out.println("A fila está vazia!");
                    }
                    else{
                        Projeto impresso = fila.poll();
                        System.out.println("Trabalho Impresso: " + impresso);
                    }
                    break;
                
                case 3:
                    if(fila.isEmpty()){
                        System.out.println("A fila está vazia!");
                    }
                    else{
                        System.out.println("Quantidade de itens na fila: " + fila.size());
                    }
                    break;

                case 4:
                    System.out.println("Fila atual: " + fila);
                    break;

                case 5:
                    System.out.println("Encerrando Programa...");
                    break;

                default:
                    System.out.println("Opção Inváçida!");
            }
        }
        
        sc.close();
    }
}