import edu.princeton.cs.algs4.BreadthFirstDirectedPaths;
import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.DirectedCycle;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

public class ShortestCommonAncestor {

    private Digraph G;

    //  constructor takes a rooted DAG as argument
    public ShortestCommonAncestor(Digraph G) {
        if (G == null) {
            throw new IllegalArgumentException("Argument cannot be null.");
        }
        DirectedCycle findCycle = new DirectedCycle(G);
        if (findCycle.hasCycle()) {
            throw new IllegalArgumentException("Digraph must be acyclic.");
        }

        this.G = new Digraph(G);
        int nRoot = 0;
        for (int vertex = 0; vertex < G.V(); vertex++) {
            if (G.outdegree(vertex) == 0) {
                nRoot++;
            }
        }
        if (nRoot != 1) {
            throw new IllegalArgumentException("DAG must have one root.");
        }
    }

    //  length of shortest ancestral path between v and w
    public int length(int v, int w) {
        isVertex(v);
        isVertex(w);

        BreadthFirstDirectedPaths vBFS = new BreadthFirstDirectedPaths(G, v);
        BreadthFirstDirectedPaths wBFS = new BreadthFirstDirectedPaths(G, w);

        return findSCA(vBFS, wBFS)[0];
    }

    //  a shortest common ancestor of vertices v and w
    public int ancestor(int v, int w) {
        isVertex(v);
        isVertex(w);

        BreadthFirstDirectedPaths vBFS = new BreadthFirstDirectedPaths(G, v);
        BreadthFirstDirectedPaths wBFS = new BreadthFirstDirectedPaths(G, w);

        return findSCA(vBFS, wBFS)[1];
    }

    //  length of shortest ancestral path of vertex subsets A and B
    public int lengthSubset(Iterable<Integer> subsetA, Iterable<Integer> subsetB) {
        if (subsetA == null || subsetB == null) {
            throw new IllegalArgumentException("Argument(s) cannot be null.");
        }
        else if (!subsetA.iterator().hasNext() || !subsetB.iterator().hasNext()) {
            throw new IllegalArgumentException("At least one subset is empty.");
        }

        int minPath = Integer.MAX_VALUE;
        for (Integer vertexA : subsetA) {
            if (vertexA == null) {
                throw new IllegalArgumentException("A vertex in subset A is null.");
            }
            isVertex(vertexA);
            for (Integer vertexB : subsetB) {
                if (vertexB == null) {
                    throw new IllegalArgumentException("A vertex in subset B is null.");
                }
                isVertex(vertexB);
                int dist = vertexA.distTo(vertexB);
            }
        }

        return minPath;
    }

    //  a shortest common ancestor of vertex subsets A and B
    public int ancestorSubset(Iterable<Integer> subsetA, Iterable<Integer> subsetB) {

    }

    private void isVertex(int vertex) {
        if (vertex < 0 || vertex >= G.V()) {
            throw new IllegalArgumentException("Invalid vertex.");
        }
    }

    private int[] findSCA(BreadthFirstDirectedPaths vBFS, BreadthFirstDirectedPaths wBFS) {
        int minLength = Integer.MAX_VALUE;
        int minAncestor = -1;

        for (int vertex = 0; vertex < G.V(); vertex++) {
            int currentDistance = vBFS.distTo(vertex) + wBFS.distTo(vertex);
            if (currentDistance < minLength) {
                minLength = currentDistance;
                minAncestor = vertex;
            }
        }

        int[] results = { minLength, minAncestor };
        return results;
    }

    //  test client (see below)
    public static void main(String[] args) {
        In in = new In(args[0]);
        Digraph G = new Digraph(in);
        ShortestCommonAncestor sca = new ShortestCommonAncestor(G);
        while (!StdIn.isEmpty()) {
            int v = StdIn.readInt();
            int w = StdIn.readInt();
            int length = sca.length(v, w);
            int ancestor = sca.ancestor(v, w);
            StdOut.printf("length = %d, ancestor = %d\n", length, ancestor);
        }
    }

}
