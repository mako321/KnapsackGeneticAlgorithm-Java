package com.github.mako321.knapsack;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SelectionTest {

    private static KnapsackProblem problem() {
        return new KnapsackProblem(List.of(
                new Item("A", 10, 1),
                new Item("B", 20, 1)),
                5);
    }

    private static Individual individualWithGenes(boolean... genes) {
        var individual = new Individual(genes.length);
        for (int i = 0; i < genes.length; i++) {
            individual.setGene(i, genes[i]);
        }
        return individual;
    }

    @Test
    void selectionFavorsHigherFitness() {
        var population = new Population(4);
        population.add(individualWithGenes(false, false));
        population.add(individualWithGenes(false, false));
        population.add(individualWithGenes(false, false));
        population.add(individualWithGenes(true, true));
        population.evaluate(problem());

        var selection = new Selection(3, new Random(0L));
        int hitsOnBest = 0;
        for (int i = 0; i < 1000; i++) {
            if (selection.select(population).fitness() == 30) {
                hitsOnBest++;
            }
        }
        assertTrue(hitsOnBest > 400,
                "Tournament should clearly favor the best individual; got %d / 1000".formatted(hitsOnBest));
    }

    @Test
    void selectionIsDeterministicForFixedSeed() {
        var population = new Population(5);
        for (int i = 0; i < 5; i++) {
            population.add(new Individual(2, new Random(i)));
        }
        population.evaluate(problem());

        var first = new Selection(3, new Random(11L));
        var second = new Selection(3, new Random(11L));
        var members = population.asList();
        for (int i = 0; i < 20; i++) {
            assertEquals(
                    members.indexOf(first.select(population)),
                    members.indexOf(second.select(population)));
        }
    }

    @Test
    void selectedIndividualIsAlwaysFromPopulation() {
        var population = new Population(5);
        for (int i = 0; i < 5; i++) {
            population.add(new Individual(2, new Random(i)));
        }
        population.evaluate(problem());

        var selection = new Selection(3, new Random(99L));
        for (int i = 0; i < 50; i++) {
            Individual selected = selection.select(population);
            assertTrue(population.asList().contains(selected));
        }
    }

    @Test
    void rejectsTournamentLargerThanPopulation() {
        var population = new Population(2);
        population.add(individualWithGenes(true, false));
        population.add(individualWithGenes(false, true));
        population.evaluate(problem());

        var selection = new Selection(5, new Random(1L));
        assertThrows(IllegalArgumentException.class, () -> selection.select(population));
    }

    @Test
    void rejectsTournamentSizeBelowTwo() {
        assertThrows(IllegalArgumentException.class, () -> new Selection(1, new Random()));
    }
}
