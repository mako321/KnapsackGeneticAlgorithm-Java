package com.github.mako321.knapsack;

public record GaConfig(
        int populationSize,
        int generations,
        int tournamentSize,
        double crossoverProbability,
        double mutationProbability,
        long randomSeed) {

    public GaConfig {
        if (populationSize < 2) {
            throw new IllegalArgumentException("Population size must be at least 2");
        }
        if (populationSize % 2 != 0) {
            throw new IllegalArgumentException("Population size must be even");
        }
        if (generations < 1) {
            throw new IllegalArgumentException("Generations must be at least 1");
        }
        if (tournamentSize < 2 || tournamentSize > populationSize) {
            throw new IllegalArgumentException("Tournament size must be in [2, populationSize]");
        }
        if (crossoverProbability < 0.0 || crossoverProbability > 1.0) {
            throw new IllegalArgumentException("Crossover probability must be in [0, 1]");
        }
        if (mutationProbability < 0.0 || mutationProbability > 1.0) {
            throw new IllegalArgumentException("Mutation probability must be in [0, 1]");
        }
    }
}
