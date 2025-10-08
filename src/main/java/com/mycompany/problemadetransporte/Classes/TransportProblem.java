package com.mycompany.problemadetransporte.Classes;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author 15512921657
 */
public class TransportProblem {
    private int[][] costs;
    private int[] supply;
    private int[] demand;
    private String name;

    public TransportProblem(int[][] costs, int[] supply, int[] demand, String name) {
        this.costs = costs;
        this.supply = supply;
        this.demand = demand;
        this.name = name;
    }

    public int[][] getCosts() {
        return costs;
    }

    public int[] getSupply() {
        return supply;
    }

    public int[] getDemand() {
        return demand;
    }

    public String getName() {
        return name;
    }

    public int getNumSuppliers() {
        return supply.length;
    }

    public int getNumConsumers() {
        return demand.length;
    }

    @Override
    public String toString() {
        return name;
    }
}