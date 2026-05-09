package com.github.mako321.knapsack;

import java.io.PrintStream;
import java.util.Random;

public class GeneticAlgorithm {

    private final KnapsackProblem problem;
    private final GaConfig config;
    private final Random random;
    private final Selection selection;
    private final Crossover crossover;
    private final Mutation mutation;
    private final PrintStream log;

    public GeneticAlgorithm(KnapsackProblem problem, GaConfig config) {
        this(problem, config, System.out);
    }

    public GeneticAlgorithm(KnapsackProblem problem, GaConfig config, PrintStream log) {
        this.problem = problem;
        this.config = config;
        this.log = log;
        // jeden wspólny Random dla wszystkich operatorów; ten sam seed daje identyczny przebieg
        this.random = new Random(config.randomSeed());
        this.selection = new Selection(config.tournamentSize(), random);
        this.crossover = new Crossover(config.crossoverProbability(), random);
        this.mutation = new Mutation(config.mutationProbability(), random);
    }

    public Individual run() {
        Population current = Population.randomized(
                config.populationSize(), problem.size(), random);
        current.evaluate(problem);
        logGeneration(0, current);

        // bestEver pamięta najlepszego osobnika z całego runu, żeby wynik nigdy się nie pogorszył
        Individual bestEver = new Individual(current.bestIndividual());

        for (int generation = 1; generation <= config.generations(); generation++) {
            Population next = breed(current);
            next.evaluate(problem);
            logGeneration(generation, next);

            Individual bestOfGeneration = next.bestIndividual();
            if (bestOfGeneration.fitness() > bestEver.fitness()) {
                bestEver = new Individual(bestOfGeneration);
            }
            current = next;
        }
        return bestEver;
    }

    private Population breed(Population current) {
        var next = new Population(config.populationSize());
        while (next.size() < config.populationSize()) {
            Individual parentA = selection.select(current);
            Individual parentB = selection.select(current);
            Individual[] children = crossover.cross(parentA, parentB);
            mutation.mutate(children[0]);
            mutation.mutate(children[1]);
            next.add(children[0]);
            next.add(children[1]);
        }
        return next;
    }

    private void logGeneration(int generation, Population population) {
        log.printf("Generation %3d: best=%4d, avg=%7.2f%n",
                generation, population.bestIndividual().fitness(), population.averageFitness());
    }
}
