package com.mycompany.problemadetransporte.Classes;

/**
 *
 * @author 15512921657
 */
public class TransportSolution {
    private int[][] allocation;
    private double totalCost;
    private String methodName;
    private TransportProblem problem;

    public TransportSolution(int[][] allocation, double totalCost, String methodName, TransportProblem problem) {
        this.allocation = allocation;
        this.totalCost = totalCost;
        this.methodName = methodName;
        this.problem = problem;
    }

    public int[][] getAllocation() {
        return allocation;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public String getMethodName() {
        return methodName;
    }

    public TransportProblem getProblem() {
        return problem;
    }
}
