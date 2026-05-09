package com.github.mako321.knapsack;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class IndividualTest {

    private static KnapsackProblem sampleProblem() {
        return new KnapsackProblem(List.of(
                new Item("A", 10, 1),
                new Item("B", 20, 2),
                new Item("C", 30, 3)),
                4);
    }

    @Test
    void fitnessEqualsTotalValueWhenWithinCapacity() {
        var individual = new Individual(3);
        individual.setGene(0, true);
        individual.setGene(1, true);
        individual.setGene(2, false);

        individual.evaluate(sampleProblem());

        assertEquals(30, individual.totalValue());
        assertEquals(3, individual.totalWeight());
        assertEquals(30, individual.fitness());
    }

    @Test
    void fitnessIsZeroWhenOverCapacity() {
        var individual = new Individual(3);
        individual.setGene(0, true);
        individual.setGene(1, true);
        individual.setGene(2, true);

        individual.evaluate(sampleProblem());

        assertEquals(60, individual.totalValue());
        assertEquals(6, individual.totalWeight());
        assertEquals(0, individual.fitness());
    }

    @Test
    void copyDoesNotShareGenes() {
        var original = new Individual(3, new Random(1L));
        original.evaluate(sampleProblem());
        boolean originalGene0 = original.gene(0);

        var copy = new Individual(original);
        copy.flipGene(0);

        assertEquals(originalGene0, original.gene(0));
        assertNotEquals(original.gene(0), copy.gene(0));
    }

    @Test
    void reEvaluationReflectsGeneChanges() {
        var problem = sampleProblem();
        var individual = new Individual(3);
        individual.setGene(0, true);
        individual.evaluate(problem);
        assertEquals(10, individual.fitness());

        individual.flipGene(1);
        individual.evaluate(problem);

        assertEquals(30, individual.fitness());
        assertEquals(3, individual.totalWeight());
    }

    @Test
    void rejectsChromosomeLengthMismatch() {
        var individual = new Individual(2);
        assertThrows(IllegalArgumentException.class,
                () -> individual.evaluate(sampleProblem()));
    }

    @Test
    void randomConstructorIsDeterministicForFixedSeed() {
        var first = new Individual(20, new Random(123L));
        var second = new Individual(20, new Random(123L));
        for (int i = 0; i < 20; i++) {
            assertEquals(first.gene(i), second.gene(i));
        }
    }
}
