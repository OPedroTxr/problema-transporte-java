package com.mycompany.problemadetransporte.Classes;

import java.util.Arrays;

/**
 *
 * @author 15512921657
 */
public class OptimalityTest {

    private double[] u;
    private double[] v;
    private double[][] reducedCosts;
    private boolean isOptimal;
    private int enteringRow = -1;
    private int enteringCol = -1;
    private double maxReducedCost;

    public OptimalityTest(BasicSolution solution) {
        int numSuppliers = solution.getProblem().getNumSuppliers();
        int numConsumers = solution.getProblem().getNumConsumers();

        u = new double[numSuppliers];
        v = new double[numConsumers];
        reducedCosts = new double[numSuppliers][numConsumers];

        performTest(solution);
    }

    private void performTest(BasicSolution solution) {
        calculateMultipliers(solution);
        calculateReducedCosts(solution);
        checkOptimality();
    }

    private void calculateMultipliers(BasicSolution solution) {
        int numSuppliers = solution.getProblem().getNumSuppliers();
        int numConsumers = solution.getProblem().getNumConsumers();
        int[][] costs = solution.getProblem().getCosts();
        boolean[][] isBasic = solution.getIsBasic();

        // Inicializar arrays
        Arrays.fill(u, Double.NaN);
        Arrays.fill(v, Double.NaN);

        // Fixar u₁ = 0 (arbitrariamente)
        u[0] = 0;

        boolean changed;
        int iterations = 0;
        int maxIterations = numSuppliers * numConsumers;

        // Resolver sistema uᵢ + vⱼ = cᵢⱼ para variáveis básicas
        while (iterations < maxIterations) {
            changed = false;

            for (int i = 0; i < numSuppliers; i++) {
                for (int j = 0; j < numConsumers; j++) {
                    if (isBasic[i][j]) {
                        if (!Double.isNaN(u[i]) && Double.isNaN(v[j])) {
                            v[j] = costs[i][j] - u[i];
                            changed = true;
                        } else if (Double.isNaN(u[i]) && !Double.isNaN(v[j])) {
                            u[i] = costs[i][j] - v[j];
                            changed = true;
                        }
                    }
                }
            }

            if (!changed) {
                break;
            }
            iterations++;
        }
    }

    private void calculateReducedCosts(BasicSolution solution) {
        int numSuppliers = solution.getProblem().getNumSuppliers();
        int numConsumers = solution.getProblem().getNumConsumers();
        int[][] costs = solution.getProblem().getCosts();
        boolean[][] isBasic = solution.getIsBasic();

        maxReducedCost = Double.NEGATIVE_INFINITY;
        enteringRow = -1;
        enteringCol = -1;

        for (int i = 0; i < numSuppliers; i++) {
            for (int j = 0; j < numConsumers; j++) {
                if (!isBasic[i][j]) {
                    // τᵢⱼ = uᵢ + vⱼ - cᵢⱼ
                    reducedCosts[i][j] = u[i] + v[j] - costs[i][j];

                    // Encontrar o maior custo reduzido positivo
                    if (reducedCosts[i][j] > maxReducedCost) {
                        maxReducedCost = reducedCosts[i][j];
                        enteringRow = i;
                        enteringCol = j;
                    }
                } else {
                    reducedCosts[i][j] = 0; // Custos reduzidos das básicas são zero
                }
            }
        }
    }

    private void checkOptimality() {
        // Para problema de minimização: solução é ótima se todos τᵢⱼ ≤ 0
        isOptimal = (maxReducedCost <= 0);
    }

    public boolean isOptimal() {
        return isOptimal;
    }

    public int getEnteringRow() {
        return enteringRow;
    }

    public int getEnteringCol() {
        return enteringCol;
    }

    public double getMaxReducedCost() {
        return maxReducedCost;
    }

    public double[] getU() {
        return u;
    }

    public double[] getV() {
        return v;
    }

    public double[][] getReducedCosts() {
        return reducedCosts;
    }

    public void printResults() {
        System.out.println("\n=== TESTE DE OTIMALIDADE ===");

        System.out.println("\nMultiplicadores uᵢ:");
        for (int i = 0; i < u.length; i++) {
            System.out.printf("u%d = %.1f%n", i + 1, u[i]);
        }

        System.out.println("\nMultiplicadores vⱼ:");
        for (int j = 0; j < v.length; j++) {
            System.out.printf("v%d = %.1f%n", j + 1, v[j]);
        }

        System.out.println("\nCustos Reduzidos τᵢⱼ (apenas não básicas):");
        for (int i = 0; i < reducedCosts.length; i++) {
            for (int j = 0; j < reducedCosts[i].length; j++) {
                if (reducedCosts[i][j] != 0) {
                    System.out.printf("τ(%d,%d) = %.1f%n", i + 1, j + 1, reducedCosts[i][j]);
                }
            }
        }

        System.out.println("\nResultado do Teste:");
        if (isOptimal) {
            System.out.println("✓ SOLUÇÃO ÓTIMA ENCONTRADA");
            System.out.println("Todos os custos reduzidos são não positivos");
        } else {
            System.out.println("✗ SOLUÇÃO NÃO ÓTIMA");
            System.out.printf("Variável a entrar na base: x(%d,%d)%n", enteringRow + 1, enteringCol + 1);
            System.out.printf("Custo reduzido: %.1f%n", maxReducedCost);
        }
    }
}
