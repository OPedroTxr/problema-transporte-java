package com.mycompany.problemadetransporte;

import com.mycompany.problemadetransporte.Classes.BasicSolution;
import com.mycompany.problemadetransporte.Classes.CycleFinder;
import com.mycompany.problemadetransporte.Classes.MatrixPrinter;
import com.mycompany.problemadetransporte.Classes.OptimalityTest;
import com.mycompany.problemadetransporte.Classes.TransportProblem;

/**
 *
 * @author 15512921657
 */
public class Main {
    public static void main(String[] args) {
        // Dados do problema do PDF
        int[][] costs = {
            {12, 22, 30},
            {18, 24, 32},
            {22, 15, 34}
        };
        int[] supply = {100, 140, 160};
        int[] demand = {120, 130, 150};

        TransportProblem problem = new TransportProblem(costs, supply, demand, "Problema de Transporte Exemplo");

        // Solução inicial pelo método do canto noroeste (do PDF)
        int[][] initialAllocation = {
            {100, 0, 0},
            {20, 120, 0},
            {0, 10, 150}
        };

        BasicSolution solution = new BasicSolution(initialAllocation, problem);
        
        System.out.println("Solução Inicial (Canto Noroeste):");
        MatrixPrinter.printMatrix(solution.getAllocation());
        System.out.printf("Custo Total: %.1f%n", solution.getTotalCost());

        // Teste de otimalidade
        OptimalityTest test = new OptimalityTest(solution);
        test.printResults();

        // Se não for ótima, encontrar ciclo
        if (!test.isOptimal()) {
            int enteringRow = test.getEnteringRow();
            int enteringCol = test.getEnteringCol();
            
            System.out.println("\n=== MELHORIA DA SOLUÇÃO ===");
            System.out.printf("Variável a entrar: x(%d,%d)%n", enteringRow + 1, enteringCol + 1);
            
            CycleFinder.Cycle cycle = CycleFinder.findCycle(
                solution.getAllocation(), 
                solution.getIsBasic(), 
                enteringRow, 
                enteringCol
            );
            
            CycleFinder.printCycle(cycle);
        }

        // Testar com solução ótima conhecida
        System.out.println("\n\n=== VERIFICANDO SOLUÇÃO ÓTIMA ===");
        int[][] optimalAllocation = {
            {100, 0, 0},
            {20, 0, 120},
            {0, 130, 30}
        };

        BasicSolution optimalSolution = new BasicSolution(optimalAllocation, problem);
        System.out.println("Solução Ótima Esperada:");
        MatrixPrinter.printMatrix(optimalSolution.getAllocation());
        System.out.printf("Custo Total: %.1f%n", optimalSolution.getTotalCost());

        OptimalityTest optimalTest = new OptimalityTest(optimalSolution);
        optimalTest.printResults();
    }
}
