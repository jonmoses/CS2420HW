package assign07;

import timing.TimingExperiment;

/**
 * Experiment to measure the running time of topological sort for acyclic dense
 * graphs with a range of vertex counts.
 *
 * A dense graph is built by connecting every vertex to every other vertex. To
 * keep the graph acyclic, an edge is added from vertex i to vertex j only when
 * i < j. This produces a complete DAG with |E| = V * (V - 1) / 2 edges, so the
 * graph is dense (|E| grows like V^2) and never contains a cycle. Such graphs
 * are not random.
 *
 * Because the number of edges grows quadratically, the program may run out of
 * memory for large vertex counts. The vertex counts here are therefore smaller
 * than in the sparse experiment, and experimentIterationCount can be smaller
 * too.
 *
 * @author Jon Moses and Jaron Burton
 * @version 2026-06-25
 */
public class TopoSortDenseTimingExperiment extends TimingExperiment {
    private static String problemSizeDescription = "vertexCount";
    private static int problemSizeMin = 1000;
    private static int problemSizeCount = 9;
    private static int problemSizeStep = 500;
    private static int experimentIterationCount = 20;

    private Graph<Integer> acyclicDenseGraph;

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new TopoSortDenseTimingExperiment();
        timingExperiment.printResults();
    }

    public TopoSortDenseTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    /**
     * Setup experiment for problemSize by generating a dense acyclic graph in
     * which every vertex is connected to every higher-numbered vertex.
     *
     * @param problemSize - number of vertices
     */
    protected void setupExperiment(int problemSize) {
        // V = {0, 1, ..., problemSize - 1}
        acyclicDenseGraph = new Graph<Integer>();

        // |E| = problemSize * (problemSize - 1) / 2
        // Every edge goes from a smaller index to a larger index, so the graph
        // is complete (dense) and acyclic.
        for (int source = 0; source < problemSize; source++) {
            for (int destination = source + 1; destination < problemSize; destination++) {
                acyclicDenseGraph.addEdge(source, destination);
            }
        }
    }

    /**
     * Run the topoSort method.
     */
    protected void runComputation() {
        acyclicDenseGraph.topoSort();
    }
}
