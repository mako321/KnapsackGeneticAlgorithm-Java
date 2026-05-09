package com.github.mako321.knapsack;

import java.util.Random;

public class Crossover {

    private final double probability;
    private final Random random;

    public Crossover(double probability, Random random) {
        if (probability < 0.0 || probability > 1.0) {
            throw new IllegalArgumentException("Probability must be in [0, 1]");
        }
        this.probability = probability;
        this.random = random;
    }

    public Individual[] cross(Individual parentA, Individual parentB) {
        if (parentA.chromosomeLength() != parentB.chromosomeLength()) {
            throw new IllegalArgumentException("Parents must share chromosome length");
        }
        Individual childA = new Individual(parentA);
        Individual childB = new Individual(parentB);
        int length = parentA.chromosomeLength();
        // chromosom o długości 1 nie ma wewnętrznego punktu cięcia; brak losowania prawdopodobieństwa też zwraca kopie
        if (length < 2 || random.nextDouble() >= probability) {
            return new Individual[]{childA, childB};
        }
        // punkt cięcia z przedziału [1, length-1]; brzegi (0, length) dałyby brak wymiany
        int point = 1 + random.nextInt(length - 1);
        for (int i = point; i < length; i++) {
            childA.setGene(i, parentB.gene(i));
            childB.setGene(i, parentA.gene(i));
        }
        return new Individual[]{childA, childB};
    }
}
