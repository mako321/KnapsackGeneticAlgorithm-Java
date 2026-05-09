package com.github.mako321.knapsack;

import java.util.Random;

public class Selection {

    private final int tournamentSize;
    private final Random random;

    public Selection(int tournamentSize, Random random) {
        if (tournamentSize < 2) {
            throw new IllegalArgumentException("Tournament size must be at least 2");
        }
        this.tournamentSize = tournamentSize;
        this.random = random;
    }

    public Individual select(Population population) {
        if (tournamentSize > population.size()) {
            throw new IllegalArgumentException(
                    "Tournament size %d is greater than population size %d"
                            .formatted(tournamentSize, population.size()));
        }
        Individual best = population.get(random.nextInt(population.size()));
        for (int i = 1; i < tournamentSize; i++) {
            Individual candidate = population.get(random.nextInt(population.size()));
            if (candidate.fitness() > best.fitness()) {
                best = candidate;
            }
        }
        return best;
    }
}
