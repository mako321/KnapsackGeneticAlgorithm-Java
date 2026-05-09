package com.github.mako321.knapsack;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class CrossoverTest {

    private static Individual filled(int length, boolean value) {
        var individual = new Individual(length);
        for (int i = 0; i < length; i++) {
            individual.setGene(i, value);
        }
        return individual;
    }

    @Test
    void childrenPreserveChromosomeLength() {
        var parentA = filled(8, false);
        var parentB = filled(8, true);
        var crossover = new Crossover(1.0, new Random(1L));

        Individual[] children = crossover.cross(parentA, parentB);

        assertEquals(8, children[0].chromosomeLength());
        assertEquals(8, children[1].chromosomeLength());
    }

    @Test
    void offspringIsExactCopyWhenProbabilityIsZero() {
        var parentA = filled(6, false);
        var parentB = filled(6, true);
        var crossover = new Crossover(0.0, new Random(42L));

        Individual[] children = crossover.cross(parentA, parentB);

        for (int i = 0; i < 6; i++) {
            assertFalse(children[0].gene(i));
            assertTrue(children[1].gene(i));
        }
    }

    @Test
    void singlePointCrossoverSwapsTailOnly() {
        var parentA = filled(10, false);
        var parentB = filled(10, true);
        var crossover = new Crossover(1.0, new Random(0L));

        Individual[] children = crossover.cross(parentA, parentB);

        int childAOnes = 0;
        int childAZeros = 0;
        for (int i = 0; i < 10; i++) {
            if (children[0].gene(i)) childAOnes++;
            else childAZeros++;
        }
        assertTrue(childAOnes >= 1 && childAOnes <= 9, "Tail must be at least one bit");
        assertTrue(childAZeros >= 1 && childAZeros <= 9, "Head must be at least one bit");
        assertEquals(10, childAOnes + childAZeros);

        for (int i = 0; i < 10; i++) {
            assertNotEquals(children[0].gene(i), children[1].gene(i));
        }
    }

    @Test
    void singleBitChromosomeReturnsCopiesWithoutThrowing() {
        var parentA = filled(1, false);
        var parentB = filled(1, true);
        var crossover = new Crossover(1.0, new Random(0L));

        Individual[] children = crossover.cross(parentA, parentB);

        assertEquals(1, children[0].chromosomeLength());
        assertFalse(children[0].gene(0));
        assertTrue(children[1].gene(0));
    }

    @Test
    void rejectsParentsOfDifferentLength() {
        var parentA = filled(4, false);
        var parentB = filled(5, true);
        var crossover = new Crossover(1.0, new Random());
        assertThrows(IllegalArgumentException.class, () -> crossover.cross(parentA, parentB));
    }

    @Test
    void rejectsProbabilityOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> new Crossover(-0.1, new Random()));
        assertThrows(IllegalArgumentException.class, () -> new Crossover(1.5, new Random()));
    }
}
