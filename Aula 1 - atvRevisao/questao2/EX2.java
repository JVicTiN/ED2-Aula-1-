
import java.util.Scanner;
import java.util.Stack;

public class EX2 {

    public static void removerN(Stack<String> pilhaDesfazer, int n){
        while(n > 0 && !pilhaDesfazer.isEmpty()){
            String topo = pilhaDesfazer.pop();

            if(topo.length() > n){
                topo = topo.substring(0, topo.length() - n);
                pilhaDesfazer.push(topo);
                return;
            }
            else{
                n -= topo.length();
            }
        }
    }
    
    public static void main(String[] args) {
     
        Scanner sc = new Scanner(System.in);
        Stack<String> pilhaDesfazer = new Stack<>();
        Stack<String> pilhaRefazer = new Stack<>();

        String texto;
        int opcao = 0;

        while(opcao != 6){
            System.out.println("\n========= Menu =========");
            System.out.println("(1) Inserir Texto");
            System.out.println("(2) Remover Texto");
            System.out.println("(3) DESFAZER");
            System.out.println("(4) REFAZER");
            System.out.println("(5) Imprimmir Texto");
            System.out.println("(6) Encerrar Programa");
            System.out.println("=========================\n");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch(opcao){
                case 1:
                    System.out.print("Digite aqui o seu texto: ");
                    texto = sc.nextLine();
                    pilhaDesfazer.push(texto);
                    System.out.println("Texto adicionado!");
                    break;

                case 2:
                    System.out.print("Digite o numero de caracteres a serem apagados: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    removerN(pilhaDesfazer, n);
                    break;

                case 3:
                    if(!pilhaDesfazer.isEmpty()){
                        String textoDesfeito = pilhaDesfazer.pop();
                        pilhaRefazer.push(textoDesfeito);
                        System.out.println("Ultima ação desfeita!");
                    }
                    else{
                        System.out.println("Não há nenhum texto!");
                    }
                    break;

                case 4:
                    if(!pilhaRefazer.isEmpty()){
                        String refazer = pilhaRefazer.pop();
                        pilhaDesfazer.push(refazer);
                        System.out.println("Ultima ação Refeita!");
                    }
                    else{
                        System.out.println("Não há nada a ser refeito!");
                    }
                    break;

                case 5:
                    if(pilhaDesfazer.isEmpty()){
                        System.out.println("Não há nenhum texto!");
                    }
                    else{
                        System.out.println("Texto atual: " + pilhaDesfazer);
                    }
                    break;

                case 6:
                    System.out.println("Encerrando Programa...\n");
                    break;

                default:
                    System.out.println("Opção Inválida");
            }
        }

        sc.close();

    }
}
