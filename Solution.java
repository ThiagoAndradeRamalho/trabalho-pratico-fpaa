// import java.util.LinkedList;
// import java.util.List;
// import java.util.Queue;

// class Solution {
//     public int[] gardenNoAdj(int n, int[][] paths) {
//         Queue<Integer> fila = new LinkedList<>();
//         int[] coloridos = new int[paths.length];
//         List<int[]> adjacentes = new LinkedList<>();
//         int cont = 1;
//         fila.add(paths[0][0]);


//         while(!fila.isEmpty()) {
//             int primeiroFila = fila.poll();    
//             for(int i = 0; i < paths.length; i++) {

//                 if(paths[i][0] == primeiroFila) {
//                     if(coloridos[i] == 0) {
//                         coloridos[i] = cont;
//                         fila.add(paths[i][1]);
//                     }
//                 }

//                 if(paths[i][1] == primeiroFila) {
//                     if(coloridos[i] == 0) {
//                         coloridos[i] = cont;
//                         fila.add(paths[i][1]);
//                     }
//                 }


//                     fila.add(edges[i][1]);
//                     if(edges[i][1] == destination) return true;
//                     if(!visitado[edges[i][1]]) {
//                         visitado[edges[i][1]] = true;
//                         fila.add(edges[i][1]);
//                     }
//                 }else if (edges[i][1] == primeiroFila){
//                     if(edges[i][0] == destination) return true;
//                     if(!visitado[edges[i][0]]) {
//                         visitado[edges[i][0]] = true;
//                         fila.add(edges[i][0]);
//                     }
//                 }
//             }
//         }
//     }

//     public int palin(String s, int inicio, int fim, int[][] lista) {
//         if (inicio == fim) return 1;
//         if (inicio > fim) return 0;
//         if (lista[inicio][fim] != 0) return lista[inicio][fim];

//         char[] array = s.toCharArray();

//         if(array[inicio] == array[fim]) {
//             int valor = 2 + this.palin(s, inicio+1, fim-1, lista);
//             lista[inicio][fim] = valor;
//             return valor;
//         } else {
//             int e = this.palin(s, inicio, fim-1, lista);
//             int d = this.palin(s, inicio+1, fim, lista);
//             int maior = (e > d) ? e : d;
//             lista[inicio][fim] = maior;
//         }

//         return lista[inicio][fim];
//     }
    
// }


// class Solution {
//     public int totalNQueens(int n) {
//         int cont = 0;
        
//         for(int i = 0; i < n; i++) {
//             int[] rainhas = new int[n]; 
//             rainhas[0] = i;
//             cont+=testaPossibilidades(1, rainhas);
//         }

//         return cont;
//     }

//     public int testaPossibilidades(int linha, int[] rainhas) {
//         if(linha == rainhas.length) return 1;
//         int cont = 0;

//         for(int j = 0; j < rainhas.length; j++) {
//             boolean valida = true;
//             for(int i = 0; i < linha; i++) {
//                 if(rainhas[i] == j || ((Math.abs(rainhas[i] - j)) == Math.abs((i - linha)))) {
//                     valida = false;                    
//                 }
//             }
//             if(valida) {
//                 rainhas[linha] = j;
//                 cont+=this.testaPossibilidades(linha+1, rainhas);
//             }
//         }
//         return cont;
//     }
// }

import java.util.LinkedList;
import java.util.Queue;

// class Solution {
//     int maximo;
//     public int longestCycle(int[] edges) {
//         maximo = -1;
//         int[] visitados = new int[edges.length];
//         int[] tamanho = new int[edges.length];;
//         Arrays.fill(tamanho, -1);

//         for(int i = 0; i < edges.length; i++){
//             if(visitados[i] == 0) dfs(i, edges, tamanho, visitados, 0);
//         }

//         return maximo;
//     }

//     public void dfs(int raiz, int[] edges, int[] caminhoComecou, int[] visitados, int tamanho) {
//         if (raiz == -1) return;

//         if(visitados[raiz] == 0) {
//             visitados[raiz] = 1;
//             caminhoComecou[raiz] = tamanho;

//             dfs(edges[raiz], edges, caminhoComecou, visitados, tamanho+1);
            
//             caminhoComecou[raiz] = -1;
//             visitados[raiz] = 2;
//         } else {
//             if(caminhoComecou[raiz] != -1) {
//                 int newMaximo = tamanho - caminhoComecou[raiz];
//                 maximo = (newMaximo > maximo) ? newMaximo : maximo;
//             }
//         }
        
//     }
// }

class Solution {
    int maior;
    public int lakes(int n, int m, int matriz[][]) {
        boolean[][] verificados = new boolean[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(!verificados[i][j]) {
                    verificados[i][j] = true;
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



