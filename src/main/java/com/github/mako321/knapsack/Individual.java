package com.github.mako321.knapsack;

import java.util.Random;

public class Individual {

    private final boolean[] genes;
    private int fitness;
    private int totalValue;
    private int totalWeight;

    public Individual(int chromosomeLength) {
        if (chromosomeLength <= 0) {
            throw new IllegalArgumentException("Chromosome length must be positive");
        }
        this.genes = new boolean[chromosomeLength];
    }

    public Individual(int chromosomeLength, Random random) {
        this(chromosomeLength);
        for (int i = 0; i < chromosomeLength; i++) {
            genes[i] = random.nextBoolean();
        }
    }

    public Individual(Individual other) {
        this.genes = other.genes.clone();
        this.fitness = other.fitness;
        this.totalValue = other.totalValue;
        this.totalWeight = other.totalWeight;
    }

    public int chromosomeLength() {
        return genes.length;
    }

    public boolean gene(int index) {
        return genes[index];
    }

    public void setGene(int index, boolean value) {
        genes[index] = value;
    }

    public void flipGene(int index) {
        genes[index] = !genes[index];
    }

    public void evaluate(KnapsackProblem problem) {
        if (genes.length != problem.size()) {
            throw new IllegalArgumentException(
                    "Chromosome length %d does not match problem size %d"
                            .formatted(genes.length, problem.size()));
        }
        int value = 0;
        int weight = 0;
        for (int i = 0; i < genes.length; i++) {
            if (genes[i]) {
                Item item = problem.itemAt(i);
                value += item.value();
                weight += item.weight();
            }
        }
        this.totalValue = value;
        this.totalWeight = weight;
        // kara za nadwagę: osobnik niedopuszczalny dostaje fitness 0 i przegrywa każdy turniej
        this.fitness = weight > problem.capacity() ? 0 : value;
    }

    public int fitness() {
        return fitness;
    }

    public int totalValue() {
        return totalValue;
    }

    public int totalWeight() {
        return totalWeight;
    }
}
