import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            int[][] matriz = new int[n][m];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    matriz[i][j] = sc.nextInt();
                }
            }

            Solution solucao = new Solution();
            int resposta = solucao.lakes(n, m, matriz);

            System.out.println(resposta);
        }

        sc.close();
    }
}

class Solution {
    int maior;
    public int lakes(int n, int m, int matriz[][]) {
        boolean[][] verificados = new boolean[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(!verificados[i][j] && matriz[i][j] > 0) {
                    this.dfs(matriz, i, j, verificados);
                }
            }
        }

        return maior;
    }

    public void dfs(int matriz[][], int linha, int coluna, boolean verificados[][]) {
        Queue<int[]> fila = new LinkedList<>();
        fila.add(new int[]{linha, coluna});
        verificados[linha][coluna] = true;
        int cont = 0;

        while(!fila.isEmpty()) {
            int[] primeiroFila = fila.poll();

            int i = primeiroFila[0];
            int j = primeiroFila[1];

            cont += matriz[i][j];

            // verifica esquerda
            if(j > 0 && !verificados[i][j-1] && matriz[i][j-1] > 0) {
                fila.add(new int[]{i,j-1});
                verificados[i][j-1] = true;
            }

            // verifica direita
            if(j+1 < matriz[0].length && !verificados[i][j+1] && matriz[i][j+1] > 0) {
                fila.add(new int[]{i,j+1});
                verificados[i][j+1] = true;
            }

            // verifica cima
            if(i > 0 && !verificados[i-1][j] && matriz[i-1][j] > 0) {
                fila.add(new int[]{i-1,j});
                verificados[i-1][j] = true;
            }

            // verifica baixo
            if(i+1 < matriz.length && !verificados[i+1][j] && matriz[i+1][j] > 0) {
                fila.add(new int[]{i+1,j});
                verificados[i+1][j] = true;
            }
        }

        this.maior = cont>this.maior ? cont : this.maior;
    }
}
