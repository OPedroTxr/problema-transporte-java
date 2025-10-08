package com.mycompany.problemadetransporte.Classes;

import java.util.Arrays;

/**
 *
 * @author 15512921657
 */

public class TransportSolver {

    public static TransportSolution solveNorthwestCorner(TransportProblem problem) {
        int numSuppliers = problem.getNumSuppliers();
        int numConsumers = problem.getNumConsumers();
        int[][] costs = problem.getCosts();
        
        int[] supply = Arrays.copyOf(problem.getSupply(), problem.getSupply().length);
        int[] demand = Arrays.copyOf(problem.getDemand(), problem.getDemand().length);
        int[][] allocation = new int[numSuppliers][numConsumers];

        int i = 0, j = 0;
        while (i < numSuppliers && j < numConsumers) {
            int quantity = Math.min(supply[i], demand[j]);
            allocation[i][j] = quantity;
            supply[i] -= quantity;
            demand[j] -= quantity;

            if (supply[i] == 0) i++;
            else j++;
        }

        double totalCost = calculateTotalCost(costs, allocation);
        return new TransportSolution(allocation, totalCost, "MÉTODO DO CANTO NOROESTE", problem);
    }

    public static TransportSolution solveMinimumCost(TransportProblem problem) {
        int numSuppliers = problem.getNumSuppliers();
        int numConsumers = problem.getNumConsumers();
        int[][] costs = problem.getCosts();
        
        int[] supply = Arrays.copyOf(problem.getSupply(), problem.getSupply().length);
        int[] demand = Arrays.copyOf(problem.getDemand(), problem.getDemand().length);
        int[][] allocation = new int[numSuppliers][numConsumers];
        
        boolean[] supplyDone = new boolean[numSuppliers];
        boolean[] demandDone = new boolean[numConsumers];
        
        int cellsToFill = numSuppliers * numConsumers;
        
        for (int k = 0; k < cellsToFill; k++) {
            int minCost = Integer.MAX_VALUE;
            int bestRow = -1, bestCol = -1;

            for (int i = 0; i < numSuppliers; i++) {
                if (!supplyDone[i]) {
                    for (int j = 0; j < numConsumers; j++) {
                        if (!demandDone[j] && costs[i][j] < minCost) {
                            minCost = costs[i][j];
                            bestRow = i;
                            bestCol = j;
                        }
                    }
                }
            }
            
            if (bestRow == -1) break;

            int quantity = Math.min(supply[bestRow], demand[bestCol]);
            allocation[bestRow][bestCol] = quantity;
            supply[bestRow] -= quantity;
            demand[bestCol] -= quantity;
            
            if (supply[bestRow] == 0) supplyDone[bestRow] = true;
            if (demand[bestCol] == 0) demandDone[bestCol] = true;
        }

        double totalCost = calculateTotalCost(costs, allocation);
        return new TransportSolution(allocation, totalCost, "MÉTODO DO CUSTO MÍNIMO", problem);
    }

    public static TransportSolution solveVogelsApproximation(TransportProblem problem) {
        int numSuppliers = problem.getNumSuppliers();
        int numConsumers = problem.getNumConsumers();
        int[][] costs = problem.getCosts();
        
        int[] supply = Arrays.copyOf(problem.getSupply(), problem.getSupply().length);
        int[] demand = Arrays.copyOf(problem.getDemand(), problem.getDemand().length);
        int[][] allocation = new int[numSuppliers][numConsumers];
        
        boolean[] supplyDone = new boolean[numSuppliers];
        boolean[] demandDone = new boolean[numConsumers];
        int allocationsMade = 0;

        while (allocationsMade < numSuppliers + numConsumers - 1) {
            int[] rowPenalty = new int[numSuppliers];
            int[] colPenalty = new int[numConsumers];
            Arrays.fill(rowPenalty, -1);
            Arrays.fill(colPenalty, -1);

            // Calcular penalidades para linhas ativas
            for (int i = 0; i < numSuppliers; i++) {
                if (supplyDone[i]) continue;
                
                int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
                for (int j = 0; j < numConsumers; j++) {
                    if (!demandDone[j]) {
                        if (costs[i][j] < min1) {
                            min2 = min1;
                            min1 = costs[i][j];
                        } else if (costs[i][j] < min2) {
                            min2 = costs[i][j];
                        }
                    }
                }
                rowPenalty[i] = (min2 == Integer.MAX_VALUE) ? min1 : min2 - min1;
            }

            // Calcular penalidades para colunas ativas
            for (int j = 0; j < numConsumers; j++) {
                if (demandDone[j]) continue;
                
                int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
                for (int i = 0; i < numSuppliers; i++) {
                    if (!supplyDone[i]) {
                        if (costs[i][j] < min1) {
                            min2 = min1;
                            min1 = costs[i][j];
                        } else if (costs[i][j] < min2) {
                            min2 = costs[i][j];
                        }
                    }
                }
                colPenalty[j] = (min2 == Integer.MAX_VALUE) ? min1 : min2 - min1;
            }

            // Encontrar a maior penalidade
            int maxPenalty = -1;
            int penaltyRow = -1, penaltyCol = -1;
            boolean isRowPenalty = false;

            for (int i = 0; i < numSuppliers; i++) {
                if (rowPenalty[i] > maxPenalty) {
                    maxPenalty = rowPenalty[i];
                    penaltyRow = i;
                    isRowPenalty = true;
                }
            }
            for (int j = 0; j < numConsumers; j++) {
                if (colPenalty[j] > maxPenalty) {
                    maxPenalty = colPenalty[j];
                    penaltyCol = j;
                    isRowPenalty = false;
                }
            }

            if (maxPenalty == -1) break;

            // Alocar na célula de menor custo
            int allocRow = -1, allocCol = -1;
            int minCost = Integer.MAX_VALUE;

            if (isRowPenalty) {
                for (int j = 0; j < numConsumers; j++) {
                    if (!demandDone[j] && costs[penaltyRow][j] < minCost) {
                        minCost = costs[penaltyRow][j];
                        allocCol = j;
                    }
                }
                allocRow = penaltyRow;
            } else {
                for (int i = 0; i < numSuppliers; i++) {
                    if (!supplyDone[i] && costs[i][penaltyCol] < minCost) {
                        minCost = costs[i][penaltyCol];
                        allocRow = i;
                    }
                }
                allocCol = penaltyCol;
            }

            // Realizar a alocação
            int quantity = Math.min(supply[allocRow], demand[allocCol]);
            allocation[allocRow][allocCol] = quantity;
            supply[allocRow] -= quantity;
            demand[allocCol] -= quantity;

            if (supply[allocRow] == 0) supplyDone[allocRow] = true;
            if (demand[allocCol] == 0) demandDone[allocCol] = true;
            allocationsMade++;
        }

        double totalCost = calculateTotalCost(costs, allocation);
        return new TransportSolution(allocation, totalCost, "MÉTODO DE APROXIMAÇÃO DE VOGEL", problem);
    }

    private static double calculateTotalCost(int[][] costs, int[][] allocation) {
        double totalCost = 0.0;
        for (int i = 0; i < costs.length; i++) {
            for (int j = 0; j < costs[i].length; j++) {
                if (allocation[i][j] > 0) {
                    totalCost += allocation[i][j] * costs[i][j];
                }
            }
        }
        return totalCost;
    }
}
