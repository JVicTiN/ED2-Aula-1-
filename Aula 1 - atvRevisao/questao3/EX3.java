import java.util.Scanner;

public class EX3 {

    public static boolean explorar(char[][] lab, boolean[][] vis, int i, int j, int si, int sj) {

        if (i < 0 || i >= lab.length || j < 0 || j >= lab[0].length) {
            return false;
        }

        if (lab[i][j] == '#') {
            return false;
        }

        if (vis[i][j]) {
            return false;
        }

        if (i == si && j == sj) {
            return true;
        }

        vis[i][j] = true;

        if (lab[i][j] == '.') {
            lab[i][j] = '*';
        }

        if (explorar(lab, vis, i - 1, j, si, sj)) return true;
        if (explorar(lab, vis, i + 1, j, si, sj)) return true;
        if (explorar(lab, vis, i, j - 1, si, sj)) return true;
        if (explorar(lab, vis, i, j + 1, si, sj)) return true;

        if (lab[i][j] == '*') {
            lab[i][j] = '.';
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o numero de linhas: ");
        int linhas = sc.nextInt();
        System.out.print("Digite o numero de colunas: ");
        int colunas = sc.nextInt();
        System.out.println();

        char[][] lab = new char[linhas][colunas];
        boolean[][] visitado = new boolean[linhas][colunas];

        int ei = -1, ej = -1;
        int si = -1, sj = -1;

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                String espaco = sc.next();
                char c = espaco.charAt(0);
                lab[i][j] = c;

                if (c == 'E') {
                    ei = i;
                    ej = j;
                } else if (c == 'S') {
                    si = i;
                    sj = j;
                }
            }
        }

        System.out.println();
        boolean achou = explorar(lab, visitado, ei, ej, si, sj);

        if (!achou) {
            System.out.println("Labirinto sem saída.");
        } else {
            for (int i = 0; i < linhas; i++) {
                for (int j = 0; j < colunas; j++) {
                    System.out.print(lab[i][j] + " ");
                }
                System.out.println();
            }
        }

        System.out.println();
        sc.close();
    }
}