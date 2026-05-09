package com.github.mako321.knapsack;

import java.util.Random;

public class Mutation {

    private final double probabilityPerBit;
    private final Random random;

    public Mutation(double probabilityPerBit, Random random) {
        if (probabilityPerBit < 0.0 || probabilityPerBit > 1.0) {
            throw new IllegalArgumentException("Probability must be in [0, 1]");
        }
        this.probabilityPerBit = probabilityPerBit;
        this.random = random;
    }

    public void mutate(Individual individual) {
        for (int i = 0; i < individual.chromosomeLength(); i++) {
            if (random.nextDouble() < probabilityPerBit) {
                individual.flipGene(i);
            }
        }
    }
}
