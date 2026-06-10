# weighted-directed-graph

A generic, mutable weighted directed graph ADT implemented in Java, backed by an adjacency list. Includes a full JUnit 5 test suite covering all core graph operations.

## Overview

This project provides a clean graph abstraction where vertices are labeled strings and edges carry non-negative integer weights. The design follows standard ADT principles — a well-documented rep invariant, defensive programming, and a clear separation between the `edge` data carrier and the `graph` container.

## Suggested Name

`weighted-directed-graph` — replacing the uninformative `lab10` label.

## Project Structure

```
src/lab10/
├── edge.java    # Immutable directed edge with source, target, and weight
├── graph.java   # Mutable weighted directed graph (adjacency list)
└── task1.java   # JUnit 5 test suite for all graph operations
```

## Core API

### `graph<L>`

| Method | Description |
|---|---|
| `add(String vertex)` | Adds a vertex; returns `false` if already present |
| `remove(String vertex)` | Removes a vertex and all its incident edges |
| `set(String src, String tgt, int weight)` | Adds/updates an edge; weight `0` removes it. Returns previous weight |
| `vertices()` | Returns an unmodifiable view of all vertex labels |
| `sources(String target)` | Returns a map of `{source → weight}` for all edges into `target` |
| `targets(String source)` | Returns a map of `{target → weight}` for all edges out of `source` |
| `hasEdge(String src, String tgt)` | Returns `true` if the edge exists |
| `getEdgeWeight(String src, String tgt)` | Returns edge weight, or `null` if absent |
| `checkRep()` | Throws `IllegalStateException` if any edge references a missing target |

### `edge`

Immutable data carrier holding `source`, `target`, and a non-negative `weight`. Throws `IllegalArgumentException` on construction if any parameter is invalid.

## Usage

```java
graph<String> g = new graph<>();

g.add("A");
g.add("B");
g.add("C");

g.set("A", "B", 5);   // add edge A→B with weight 5
g.set("A", "C", 3);   // add edge A→C with weight 3
g.set("A", "B", 10);  // update A→B to weight 10; returns 5 (old weight)
g.set("A", "C", 0);   // remove edge A→C; returns 3

g.targets("A");         // {B=10}
g.sources("B");         // {A=10}
g.hasEdge("A", "B");    // true
g.remove("B");          // removes vertex B and the A→B edge
```

## Representation Invariant

- All edges in the adjacency list reference vertices that exist in the map.
- Edge weights are strictly positive (zero weight means "no edge").
- No duplicate edges between the same source/target pair.

Call `checkRep()` at any point to verify the invariant holds.

## Running Tests

The project uses **JUnit 5** and targets **Java 21**.

In Eclipse: right-click `task1.java` → *Run As* → *JUnit Test*.

Via Maven/Gradle or command line with JUnit Platform:
```bash
javac -cp .:junit-platform.jar src/lab10/*.java
java  -cp .:junit-platform.jar org.junit.platform.console.ConsoleLauncher \
      --select-class=lab10.task1
```

## Requirements

- Java 21+
- JUnit 5 (Jupiter)
- Eclipse IDE (optional — `.classpath` / `.project` included)

## Possible Improvements

- Make the vertex label type truly generic (currently typed as `graph<L>` but uses `String` internally — the type parameter `L` is unused).
- Add `indegree()` / `outdegree()` helpers.
- Implement `toString()` with deterministic ordering for easier debugging.
