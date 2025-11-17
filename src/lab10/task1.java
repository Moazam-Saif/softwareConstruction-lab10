package lab10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class task1 {

    // Helper method to create a fresh empty graph instance
    private graph<String> emptyInstance() {
        return new graph<>();
    }

    // 1. Creating a New graph
    @Test
    public void testCreateNewgraph() {
        graph<String> graph = emptyInstance();
        assertTrue(graph.vertices().isEmpty(), "New graph should have no vertices.");
    }

    // 2. Adding Vertices
    @Test
    public void testAddVertex() {
        graph<String> graph = emptyInstance();
        assertTrue(graph.add("A"), "Adding vertex 'A' should return true.");
        assertFalse(graph.add("A"), "Adding vertex 'A' again should return false.");
    }

    // 3. Preventing Duplicates
    @Test
    public void testPreventDuplicateVertices() {
        graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        assertFalse(graph.add("A"), "Adding duplicate vertex 'A' should fail.");
    }

    // 4. Removing Vertices
    @Test
    public void testRemoveVertex() {
        graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        assertTrue(graph.remove("A"), "Removing vertex 'A' should return true.");
        assertFalse(graph.remove("A"), "Removing vertex 'A' again should return false.");
        assertFalse(graph.remove("C"), "Removing non-existent vertex should return false.");
    }

    // 5. Adding and Updating Edges
    @Test
    public void testAddEdge() {
        graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        int prevWeight = graph.set("A", "B", 5);
        assertEquals(0, prevWeight, "Edge from 'A' to 'B' should have initial weight 0.");
        assertEquals(5, graph.getEdgeWeight("A", "B"), "Edge weight should be updated to 5.");
    }

    @Test
    public void testUpdateEdge() {
        graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        graph.set("A", "B", 5);  // Add edge with weight 5
        int prevWeight = graph.set("A", "B", 10);  // Update edge weight to 10
        assertEquals(5, prevWeight, "Previous weight should be 5.");
        assertEquals(10, graph.getEdgeWeight("A", "B"), "Edge weight should be updated to 10.");
    }

    @Test
    public void testRemoveEdge() {
        graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        
        // Add an edge with weight 5 from A to B
        graph.set("A", "B", 5);
        
        // Ensure the edge exists before removal
        assertTrue(graph.hasEdge("A", "B"), "Edge from 'A' to 'B' should exist.");

        // Remove the edge by setting the weight to 0
        graph.set("A", "B", 0);
        
        // Ensure the edge no longer exists
        assertFalse(graph.hasEdge("A", "B"), "Edge from 'A' to 'B' should be removed.");
    }


   
    @Test
    public void testVerticesList() {
        graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        
        // Get the set of vertices
        Set<String> vertices = graph.vertices();
        
        // Check if vertices contain 'A' and 'B'
        assertTrue(vertices.contains("A"), "Vertices should contain 'A'.");
        assertTrue(vertices.contains("B"), "Vertices should contain 'B'.");
        assertEquals(2, vertices.size(), "There should be exactly 2 vertices.");
    }


    
   		@Test
   		public void testEdgeSourcesAndTargets() {
    		    graph<String> graph = emptyInstance();
    		    graph.add("A");
    		    graph.add("B");
    		    graph.set("A", "B", 5);
    		    
    		    // Retrieve sources and targets
    		    Map<String, Integer> sources = graph.sources("B");
    		    Map<String, Integer> targets = graph.targets("A");

    		    // Check if the source 'A' exists for target 'B'
    		    assertTrue(sources.containsKey("A"), "Source 'A' should exist for target 'B'.");
    		    assertEquals(5, sources.get("A"), "Weight from 'A' to 'B' should be 5.");

    		    // Check if the target 'B' exists for source 'A'
    		    assertTrue(targets.containsKey("B"), "Target 'B' should exist for source 'A'.");
    		    assertEquals(5, targets.get("B"), "Weight from 'A' to 'B' should be 5.");
    		}

}
