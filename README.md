# weighted-directed-graph

A generic, mutable weighted directed graph ADT in Java, backed by an adjacency list. Includes a JUnit 5 test suite covering all core operations.

## Overview

Vertices are string-labeled; edges carry non-negative integer weights. Adding an edge with weight `0` removes it, making `set()` the single method for add, update, and delete. The design separates the `edge` value object from the `graph` container cleanly.

---

## File Guide

### Read these — they define the code

| File | Why it matters |
|---|---|
| `src/lab10/edge.java` | Immutable value object for a directed edge. Holds source, target, and weight; validates all three at construction. Read this before `graph.java`. |
| `src/lab10/graph.java` | The core ADT. Adjacency list built on `HashMap<String, Set<edge>>`. Contains all graph operations, `checkRep()`, and `toString()`. The main file to study. |
| `src/lab10/task1.java` | JUnit 5 test suite. Covers vertex add/remove, edge add/update/remove, `vertices()`, `sources()`, `targets()`. Shows expected behaviour for every operation. |

### Ignore these — generated or IDE-only

| File / Folder | Reason to ignore |
|---|---|
| `bin/` | Compiled `.class` files. Regenerated on every build. |
| `.classpath` | Eclipse build-path descriptor. References local JRE paths; not meaningful outside Eclipse. |
| `.project` | Eclipse project metadata. IDE bookkeeping only. |
| `.settings/org.eclipse.core.resources.prefs` | Workspace encoding preference (`UTF-8`). No effect on the code or build. |
| `.settings/org.eclipse.jdt.core.prefs` | Eclipse compiler flags (target platform, debug info). Affects only the IDE compiler, not `javac` directly. |

---

## Core API — `graph<L>`

| Method | Description |
|---|---|
| `add(String vertex)` | Adds a vertex; returns `false` if already present |
| `remove(String vertex)` | Removes vertex and all its incident edges |
| `set(String src, String tgt, int weight)` | Add/update/delete edge. Weight `0` = remove. Returns previous weight (0 if new). |
| `vertices()` | Unmodifiable view of all vertex labels |
| `sources(String target)` | `{source → weight}` for every edge pointing into `target` |
| `targets(String source)` | `{target → weight}` for every edge out of `source` |
| `hasEdge(String src, String tgt)` | `true` if edge exists |
| `getEdgeWeight(String src, String tgt)` | Edge weight, or `null` if absent |
| `checkRep()` | Throws `IllegalStateException` if any edge references a non-existent target |

---

## Representation Invariant

- Every edge in the adjacency list points to a vertex that exists in the map.
- Edge weights are strictly positive integers (zero is used externally to signal deletion, not stored).
- No two edges share the same source/target pair.

---

## Usage

```java
graph<String> g = new graph<>();

g.add("A"); g.add("B"); g.add("C");

g.set("A", "B", 5);   // add A→B weight 5; returns 0 (was absent)
g.set("A", "B", 10);  // update to weight 10; returns 5 (old weight)
g.set("A", "C", 3);
g.set("A", "C", 0);   // remove A→C; returns 3

g.targets("A");        // {B=10}
g.sources("B");        // {A=10}
g.remove("B");         // removes B and the A→B edge
```

---

## Running Tests

Uses **JUnit 5**, targets **Java 21**.

In Eclipse: right-click `task1.java` → *Run As* → *JUnit Test*.

```bash
javac -cp .:junit-platform.jar src/lab10/*.java
java  -cp .:junit-platform.jar org.junit.platform.console.ConsoleLauncher \
      --select-class=lab10.task1
```

---

## Requirements

- Java 21+
- JUnit 5 (Jupiter)

---

## Known Issues

- The class is declared `graph<L>` with a generic type parameter, but the implementation hardcodes `String` everywhere. The type parameter `L` is unused and misleading — it should either be applied consistently or removed.
- `toString()` uses `HashMap` iteration order, which is non-deterministic. Output varies between runs.
