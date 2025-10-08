package com.mycompany.problemadetransporte.Classes;

import java.util.Arrays;

/**
 *
 * @author 15512921657
 */

public class BasicSolution {
    private int[][] allocation;
    private boolean[][] isBasic;
    private double totalCost;
    private TransportProblem problem;

    public BasicSolution(int[][] allocation, TransportProblem problem) {
        this.allocation = allocation;
        this.problem = problem;
        this.isBasic = new boolean[allocation.length][allocation[0].length];
        identifyBasicVariables();
        this.totalCost = calculateTotalCost();
    }

    private void identifyBasicVariables() {
        int numSuppliers = problem.getNumSuppliers();
        int numConsumers = problem.getNumConsumers();
        
        // Marcar variáveis básicas (alocações > 0)
        for (int i = 0; i < numSuppliers; i++) {
            for (int j = 0; j < numConsumers; j++) {
                if (allocation[i][j] > 0) {
                    isBasic[i][j] = true;
                }
            }
        }
    }

    private double calculateTotalCost() {
        double cost = 0.0;
        int[][] costs = problem.getCosts();
        for (int i = 0; i < allocation.length; i++) {
            for (int j = 0; j < allocation[i].length; j++) {
                cost += allocation[i][j] * costs[i][j];
            }
        }
        return cost;
    }

    public int[][] getAllocation() {
        return allocation;
    }

    public boolean[][] getIsBasic() {
        return isBasic;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public TransportProblem getProblem() {
        return problem;
    }

    public int getNumBasicVariables() {
        int count = 0;
        for (int i = 0; i < isBasic.length; i++) {
            for (int j = 0; j < isBasic[i].length; j++) {
                if (isBasic[i][j]) count++;
            }
        }
        return count;
    }
}
