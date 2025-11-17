package lab10;
import java.util.*;

public class graph<L> {
    private Map<String, Set<edge>> adjacencyList = new HashMap<>();
    
    // Add a vertex
    public boolean add(String vertex) {
        if (adjacencyList.containsKey(vertex)) {
            return false;
        }
        adjacencyList.put(vertex, new HashSet<>());
        return true;
    }

    // Set or update an edge
    public int set(String source, String target, int weight) {

        // handle weight = 0 → remove edge
        if (weight == 0) {
            Integer prev = getEdgeWeight(source, target);
            removeEdge(source, target);
            return prev == null ? 0 : prev;
        }

        // ensure source exists
        if (!adjacencyList.containsKey(source)) {
            add(source);
        }

        // ensure target exists
        if (!adjacencyList.containsKey(target)) {
            add(target);
        }

        Set<edge> edges = adjacencyList.get(source);

        // if edge exists, remove and return previous weight
        for (edge e : edges) {
            if (e.getTarget().equals(target)) {
                int prev = e.getWeight();
                edges.remove(e);
                edges.add(new edge(source, target, weight));
                return prev;
            }
        }

        // no previous edge
        edges.add(new edge(source, target, weight));
        return 0;
    }


    private void removeEdge(String source, String target) {
        Set<edge> edges = adjacencyList.get(source);
        if (edges != null) {
            edges.removeIf(e -> e.getTarget().equals(target));
        }
    }


	// Remove a vertex
    public boolean remove(String vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            return false;
        }
        adjacencyList.remove(vertex);
        for (Set<edge> edges : adjacencyList.values()) {
            edges.removeIf(e -> e.getTarget().equals(vertex));
        }
        return true;
    }

    // Get the vertices
    public Set<String> vertices() {
        return Collections.unmodifiableSet(adjacencyList.keySet());
    }

    // Get the sources of a target
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> sources = new HashMap<>();
        for (String vertex : adjacencyList.keySet()) {
            for (edge edge : adjacencyList.get(vertex)) {
                if (edge.getTarget().equals(target)) {
                    sources.put(edge.getSource(), edge.getWeight());
                }
            }
        }
        return sources;
    }

    // Get the targets of a source
    public Map<String, Integer> targets(String source) {
        Map<String, Integer> targets = new HashMap<>();
        for (edge edge : adjacencyList.get(source)) {
            targets.put(edge.getTarget(), edge.getWeight());
        }
        return targets;
    }

    // Check the graph's representation invariant
    public void checkRep() {
        for (String vertex : adjacencyList.keySet()) {
            for (edge edge : adjacencyList.get(vertex)) {
                if (!adjacencyList.containsKey(edge.getTarget())) {
                    throw new IllegalStateException("Invalid edge: target vertex does not exist");
                }
            }
        }
    }

    // toString representation of the graph
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String vertex : adjacencyList.keySet()) {
            sb.append(vertex).append(": ");
            for (edge edge : adjacencyList.get(vertex)) {
                sb.append(edge).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public Integer getEdgeWeight(String source, String target) {
        Set<edge> edges = adjacencyList.get(source);
        if (edges != null) {
            for (edge e : edges) {
                if (e.getTarget().equals(target)) {
                    return e.getWeight();
                }
            }
        }
        return null;
    }

    
 // Method to check if an edge exists between two vertices
    public boolean hasEdge(String source, String target) {
        Set<edge> edges = adjacencyList.get(source);
        if (edges != null) {
            for (edge e : edges) {
                if (e.getTarget().equals(target)) {
                    return true; // Edge exists
                }
            }
        }
        return false; // Edge does not exist
    }


}
