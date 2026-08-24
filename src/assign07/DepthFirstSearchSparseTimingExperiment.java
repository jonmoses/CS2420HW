package assign07;

import java.util.Random;

import timing.TimingExperiment;

/**
 * Experiment to measure the running time of depth first search for random
 * sparse graphs with a range of vertex counts.
 *
 * Unlike topological sort, depth first search does not require the graph to be
 * acyclic, so edges are added between any two random vertices (the source is
 * not constrained to be smaller than the destination, and cycles may form).
 *
 * @author Jon Moses and Jaron Burton
 * @version 2026-06-25
 */
public class DepthFirstSearchSparseTimingExperiment extends TimingExperiment {
    private static String problemSizeDescription = "vertexCount";
    private static int problemSizeMin = 5000;
    private static int problemSizeCount = 11;
    private static int problemSizeStep = 3000;
    private static int experimentIterationCount = 100;

    private final Random rng = new Random();

    private Graph<Integer> randomGraph;
    private int searchSource;
    private int searchDestination;

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new DepthFirstSearchSparseTimingExperiment();
        timingExperiment.printResults();
    }

    public DepthFirstSearchSparseTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    /**
     * Setup experiment for problemSize by generating a sparse random graph that
     * is not required to be acyclic.
     *
     * @param problemSize - number of vertices
     */
    protected void setupExperiment(int problemSize) {
        // V = {0, 1, ..., problemSize - 1}
        randomGraph = new Graph<Integer>();

        // |E| = 2 * problemSize
        for (int i = 0; i < 2 * problemSize; i++) {
            // Add a random edge between two random vertices (cycles allowed).
            int sourceVertexData = rng.nextInt(problemSize);
            int destinationVertexData = rng.nextInt(problemSize);
            randomGraph.addEdge(sourceVertexData, destinationVertexData);

            // Remember endpoints that are guaranteed to exist in the graph so
            // the timed search actually traverses rather than returning early.
            if (i == 0) {
                searchSource = sourceVertexData;
            }
            searchDestination = destinationVertexData;
        }
    }

    /**
     * Run the depthFirstSearch method.
     */
    protected void runComputation() {
        randomGraph.depthFirstSearch(searchSource, searchDestination);
    }
}
