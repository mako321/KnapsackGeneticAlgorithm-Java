package com.github.mako321.knapsack;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class MutationTest {

    private static Individual filled(int length, boolean value) {
        var individual = new Individual(length);
        for (int i = 0; i < length; i++) {
            individual.setGene(i, value);
        }
        return individual;
    }

    @Test
    void probabilityOneFlipsEveryGene() {
        var individual = filled(20, false);
        var mutation = new Mutation(1.0, new Random(1L));

        mutation.mutate(individual);

        for (int i = 0; i < 20; i++) {
            assertTrue(individual.gene(i));
        }
    }

    @Test
    void probabilityZeroLeavesGenesUnchanged() {
        var individual = filled(20, true);
        var mutation = new Mutation(0.0, new Random(1L));

        mutation.mutate(individual);

        for (int i = 0; i < 20; i++) {
            assertTrue(individual.gene(i));
        }
    }

    @Test
    void deterministicForFixedSeed() {
        var first = filled(50, false);
        var second = filled(50, false);
        new Mutation(0.3, new Random(2024L)).mutate(first);
        new Mutation(0.3, new Random(2024L)).mutate(second);

        for (int i = 0; i < 50; i++) {
            assertEquals(first.gene(i), second.gene(i));
        }
    }

    @Test
    void rejectsProbabilityOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> new Mutation(-0.01, new Random()));
        assertThrows(IllegalArgumentException.class, () -> new Mutation(1.01, new Random()));
    }
}
