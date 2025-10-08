package com.mycompany.problemadetransporte.Classes;

/**
 *
 * @author 15512921657
 */
public class MatrixPrinter {
    
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%6d", val);
            }
            System.out.println();
        }
    }

    public static void printSolution(TransportSolution solution) {
        System.out.println("\nMatriz de Alocação Resultante:");
        printMatrix(solution.getAllocation());
        System.out.printf("\nCusto Total de Transporte: %.1f%n", solution.getTotalCost());
    }

    public static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("      " + title);
        System.out.println("=".repeat(50));
    }
}
