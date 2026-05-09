package com.github.mako321.knapsack;

import org.junit.jupiter.api.Test;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GeneticAlgorithmTest {

    private static final PrintStream SILENT = new PrintStream(OutputStream.nullOutputStream());

    private static KnapsackProblem smallProblem() {
        return new KnapsackProblem(List.of(
                new Item("A", 15, 4),
                new Item("B", 25, 5),
                new Item("C", 10, 3),
                new Item("D", 30, 6)),
                10);
    }

    @Test
    void findsKnownOptimumOnSmallInstance() {
        var problem = smallProblem();
        var config = new GaConfig(20, 50, 3, 0.85, 0.05, 42L);

        Individual best = new GeneticAlgorithm(problem, config, SILENT).run();

        assertEquals(45, best.fitness());
        assertEquals(10, best.totalWeight());
        assertTrue(best.gene(0));
        assertTrue(best.gene(3));
        assertFalse(best.gene(1));
        assertFalse(best.gene(2));
    }

    @Test
    void bestSolutionRespectsCapacity() {
        var problem = smallProblem();
        var config = new GaConfig(30, 40, 3, 0.8, 0.04, 7L);

        Individual best = new GeneticAlgorithm(problem, config, SILENT).run();

        assertTrue(best.totalWeight() <= problem.capacity());
        assertTrue(best.fitness() > 0);
    }

    @Test
    void runIsDeterministicForFixedSeed() {
        var problem = smallProblem();
        var config = new GaConfig(20, 30, 3, 0.85, 0.05, 123L);

        Individual first = new GeneticAlgorithm(problem, config, SILENT).run();
        Individual second = new GeneticAlgorithm(problem, config, SILENT).run();

        assertEquals(first.fitness(), second.fitness());
        for (int i = 0; i < problem.size(); i++) {
            assertEquals(first.gene(i), second.gene(i));
        }
    }
}
