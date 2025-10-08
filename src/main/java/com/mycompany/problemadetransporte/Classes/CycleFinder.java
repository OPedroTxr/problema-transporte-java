package com.mycompany.problemadetransporte.Classes;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 15512921657
 */

public class CycleFinder {
    
    public static class Cycle {
        public List<int[]> path; // Lista de coordenadas [i, j]
        public List<int[]> corners; // Cantos do ciclo (pontos de mudança de direção)
        
        public Cycle() {
            path = new ArrayList<>();
            corners = new ArrayList<>();
        }
    }

    public static Cycle findCycle(int[][] allocation, boolean[][] isBasic, int startRow, int startCol) {
        Cycle cycle = new Cycle();
        
        // Adicionar ponto de partida (variável não básica que entra)
        cycle.path.add(new int[]{startRow, startCol});
        
        // Encontrar ciclo começando horizontalmente
        findCycleRecursive(allocation, isBasic, startRow, startCol, startRow, startCol, 
                          true, cycle, new ArrayList<>());
        
        return cycle;
    }

    private static boolean findCycleRecursive(int[][] allocation, boolean[][] isBasic, 
                                            int startRow, int startCol, int currentRow, int currentCol,
                                            boolean isHorizontal, Cycle cycle, List<String> visited) {
        
        String key = currentRow + "," + currentCol;
        if (visited.contains(key) && currentRow == startRow && currentCol == startCol) {
            return true; // Ciclo completo
        }
        if (visited.contains(key)) {
            return false; // Ponto já visitado, mas não é o início
        }
        
        visited.add(key);
        
        int numRows = allocation.length;
        int numCols = allocation[0].length;
        
        if (isHorizontal) {
            // Buscar horizontalmente (mesma linha, colunas diferentes)
            for (int j = 0; j < numCols; j++) {
                if (j != currentCol && (isBasic[currentRow][j] || (currentRow == startRow && j == startCol))) {
                    if (findCycleRecursive(allocation, isBasic, startRow, startCol, currentRow, j, 
                                         false, cycle, visited)) {
                        cycle.path.add(new int[]{currentRow, j});
                        cycle.corners.add(new int[]{currentRow, j});
                        return true;
                    }
                }
            }
        } else {
            // Buscar verticalmente (mesma coluna, linhas diferentes)
            for (int i = 0; i < numRows; i++) {
                if (i != currentRow && (isBasic[i][currentCol] || (i == startRow && currentCol == startCol))) {
                    if (findCycleRecursive(allocation, isBasic, startRow, startCol, i, currentCol, 
                                         true, cycle, visited)) {
                        cycle.path.add(new int[]{i, currentCol});
                        cycle.corners.add(new int[]{i, currentCol});
                        return true;
                    }
                }
            }
        }
        
        visited.remove(key);
        return false;
    }

    public static void printCycle(Cycle cycle) {
        System.out.println("\nCiclo Fechado Encontrado:");
        for (int[] point : cycle.path) {
            System.out.printf("(%d,%d) ", point[0] + 1, point[1] + 1);
        }
        System.out.println();
    }
}