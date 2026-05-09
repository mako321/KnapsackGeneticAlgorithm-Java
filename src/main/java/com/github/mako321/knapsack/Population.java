package com.github.mako321.knapsack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Population {

    private final List<Individual> individuals;

    public Population(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Population size must be positive");
        }
        this.individuals = new ArrayList<>(size);
    }

    public static Population randomized(int size, int chromosomeLength, Random random) {
        var population = new Population(size);
        for (int i = 0; i < size; i++) {
            population.add(new Individual(chromosomeLength, random));
        }
        return population;
    }

    public void add(Individual individual) {
        individuals.add(individual);
    }

    public Individual get(int index) {
        return individuals.get(index);
    }

    public int size() {
        return individuals.size();
    }

    public List<Individual> asList() {
        return List.copyOf(individuals);
    }

    public void evaluate(KnapsackProblem problem) {
        for (Individual individual : individuals) {
            individual.evaluate(problem);
        }
    }

    public Individual bestIndividual() {
        return individuals.stream()
                .max(Comparator.comparingInt(Individual::fitness))
                .orElseThrow(() -> new IllegalStateException("Population is empty"));
    }

    public double averageFitness() {
        return individuals.stream()
                .mapToInt(Individual::fitness)
                .average()
                .orElse(0.0);
    }
}
