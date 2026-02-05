import java.util.Scanner;

public class matrices {

    static final int FILAS = 2;
    static final int COLUMNAS = 2;


    public static void main(String[] args) {
        int[][] matrizA = new int [FILAS][COLUMNAS];
        int[][] matrizB = new int [FILAS][COLUMNAS];

        completarMatrices(matrizA, matrizB);

        int[][] suma = sumaMatriz(matrizA,matrizB);
        int[][] resta = restaMatriz(matrizA,matrizB);
        int[][] multiplicacion = multiplicacionMatriz(matrizA,matrizB);

        System.out.println("Matriz A:");
        mostrarResultado(matrizA);

        System.out.println("Matriz B:");
        mostrarResultado(matrizB);

        System.out.println("Suma de matrices:");
        mostrarResultado(suma);

        System.out.println("Resta de matrices:");
        mostrarResultado(resta);

        System.out.println("Multiplicación de matrices:");
        mostrarResultado(multiplicacion);
    }

    public static void completarMatrices(int[][] A , int[][] B) {
         Scanner sc = new Scanner(System.in);

         System.out.println("Ingrese los valores de la matriz A\n");

         for(int i = 0; i < FILAS ; i++){
            for( int j = 0; j < COLUMNAS ; j++){
                System.out.print("A[" + (i+1) + "][" + (j+1) + "]: ");
                A[i][j] = sc.nextInt();
            }
         }
         System.out.println("Ingrese los valores de la matriz B\n");

         for(int i = 0; i < FILAS; i++){
            for(int j = 0; j < COLUMNAS; j++){
                System.out.print("B[" + (i+1) + "][" + (j+1) + "]: ");
                B[i][j] = sc.nextInt();
            }
         }
        
    }
    public static int[][] sumaMatriz(int[][] A , int[][] B){
        int[][] resultado = new int[FILAS][COLUMNAS];
        for(int i = 0; i < FILAS; i++){
            for(int j = 0; j < COLUMNAS; j++){
                resultado[i][j] = A[i][j] + B[i][j]; 
            }
        }
        return resultado;
    }
    public static int[][] restaMatriz(int[][] A, int[][] B){
        int[][] resultado = new int[FILAS][COLUMNAS];
        for(int i = 0; i < FILAS; i++){
            for(int j = 0; j < COLUMNAS; j++){
                resultado[i][j] = A[i][j] - B[i][j];
            }
        }
        return resultado;
    }

    public static int[][] multiplicacionMatriz(int[][] A, int[][] B){
        int[][] resultado = new int[FILAS][COLUMNAS];
        for(int i = 0; i < FILAS; i++){
            for(int j = 0; j < FILAS; j++){
                resultado[i][j] = A[i][j] * B[i][j];
            }
        }
        return resultado;
    }
    public static void mostrarResultado(int[][] matriz){
        for(int i = 0; i < FILAS; i ++){
            for(int j = 0; j < COLUMNAS; j++){
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
