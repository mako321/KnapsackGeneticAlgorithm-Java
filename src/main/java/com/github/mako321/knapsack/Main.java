package com.github.mako321.knapsack;

import java.util.List;

public class Main {

    static void main() {
        KnapsackProblem problem = exampleProblem();
        GaConfig config = new GaConfig(
                100,   // populationSize: liczba osobników w populacji (musi być parzysta)
                100,   // generations: liczba pokoleń ewolucji
                3,     // tournamentSize: ilu kandydatów walczy w turnieju selekcji
                0.85,  // crossoverProbability: szansa na krzyżowanie pary rodziców
                0.02,  // mutationProbability: szansa odwrócenia pojedynczego bitu
                42L);  // randomSeed: ziarno generatora losowego (gwarantuje powtarzalność)

        System.out.println("Knapsack Genetic Algorithm");
        System.out.println("==========================");
        System.out.printf("Items: %d, capacity: %d%n", problem.size(), problem.capacity());
        System.out.printf("Population: %d, generations: %d, tournament: %d, p_cross: %.2f, p_mut: %.2f, seed: %d%n%n",
                config.populationSize(), config.generations(), config.tournamentSize(),
                config.crossoverProbability(), config.mutationProbability(), config.randomSeed());

        Individual best = new GeneticAlgorithm(problem, config).run();

        System.out.println();
        printSolution(problem, best);
    }

    private static KnapsackProblem exampleProblem() {
        List<Item> items = List.of(
                new Item("Laptop",      1200,  3),
                new Item("Camera",       800,  2),
                new Item("Headphones",   300,  1),
                new Item("Watch",        450,  1),
                new Item("Tablet",       700,  2),
                new Item("Phone",        900,  1),
                new Item("Book",          50,  1),
                new Item("Speaker",      250,  2),
                new Item("Sunglasses",   150,  1),
                new Item("Backpack",     100,  3),
                new Item("Charger",       40,  1),
                new Item("Notebook",      30,  2));
        int capacity = 10;
        return new KnapsackProblem(items, capacity);
    }

    private static void printSolution(KnapsackProblem problem, Individual best) {
        System.out.println("Best solution found:");
        for (int i = 0; i < problem.size(); i++) {
            if (best.gene(i)) {
                Item item = problem.itemAt(i);
                System.out.printf("  - %-12s value=%4d weight=%2d%n",
                        item.name(), item.value(), item.weight());
            }
        }
        System.out.printf("Total value:  %d%n", best.totalValue());
        System.out.printf("Total weight: %d / %d%n", best.totalWeight(), problem.capacity());
        System.out.printf("Fitness:      %d%n", best.fitness());
    }
}
