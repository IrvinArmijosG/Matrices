import java.util.Scanner;

public class OperacionesMatrices {

    static final int FILAS = 2;
    static final int COLUMNAS = 3;

    public static void main(String[] args) {
        int[][] matrizA = new int[FILAS][COLUMNAS];
        int[][] matrizB = new int[FILAS][COLUMNAS];

        completarMatrices(matrizA, matrizB);

        int[][] suma = sumaMatriz(matrizA, matrizB);
        int[][] resta = restaMatriz(matrizA, matrizB);
        int[][] multiplicacion = multiplicacionMatriz(matrizA, matrizB);

        System.out.println("\nMatriz A:");
        mostrarResultado(matrizA);

        System.out.println("\nMatriz B:");
        mostrarResultado(matrizB);

        System.out.println("\nSuma de matrices:");
        mostrarResultado(suma);

        System.out.println("\nResta de matrices:");
        mostrarResultado(resta);

        System.out.println("\nMultiplicación de matrices:");
        mostrarResultado(multiplicacion);
    }

    // Función para ingresar los valores de las matrices
    public static void completarMatrices(int[][] A, int[][] B) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese los valores de la Matriz A:");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nIngrese los valores de la Matriz B:");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                B[i][j] = sc.nextInt();
            }
        }
    }

    // Suma de matrices
    public static int[][] sumaMatriz(int[][] A, int[][] B) {
        int[][] resultado = new int[FILAS][COLUMNAS];
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                resultado[i][j] = A[i][j] + B[i][j];
            }
        }
        return resultado;
    }

    // Resta de matrices
    public static int[][] restaMatriz(int[][] A, int[][] B) {
        int[][] resultado = new int[FILAS][COLUMNAS];
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                resultado[i][j] = A[i][j] - B[i][j];
            }
        }
        return resultado;
    }

    // Multiplicación de matrices (elemento a elemento)
    public static int[][] multiplicacionMatriz(int[][] A, int[][] B) {
        int[][] resultado = new int[FILAS][COLUMNAS];
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                resultado[i][j] = A[i][j] * B[i][j];
            }
        }
        return resultado;
    }

    // Mostrar matriz
    public static void mostrarResultado(int[][] matriz) {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
