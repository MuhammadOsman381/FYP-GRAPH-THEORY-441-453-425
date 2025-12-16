# Operations Panel Usage Guide

## How the Operations Panel Works

The **Operations Panel** allows you to select and execute operations on your loaded collection. The parameter field automatically enables/disables based on the selected operation.

## Step-by-Step Usage

### 1. Load Data First
- Click "Browse..." to select a CSV file
- Click "Load CSV" button
- Select a collection type (Stack, Queue, LinkedList, Array, Tree, or Graph)

### 2. Select an Operation
- Choose an operation from the dropdown menu
- The parameter field will automatically enable if needed

### 3. Enter Parameters (if required)
- If the parameter field is enabled (not grayed out), enter the required value
- If disabled (grayed out), no parameter is needed

### 4. Execute
- Click the "Execute" button
- View results in the Output area

---

## Operations by Collection Type

### Stack, Queue, LinkedList, Array

#### Operations that DON'T need parameters:
- **Display** - Shows all elements
- **Remove** - Removes an element (from top/front)
- **Sort Ascending** - Sorts the collection (leave parameter empty for default)
- **Sort Descending** - Sorts the collection (leave parameter empty for default)
- **Reverse** - Reverses the order
- **Find Duplicates** - Finds duplicate elements

#### Operations that NEED parameters:

**1. Add**
- Parameter: Data (comma-separated)
- Example: `John,25,New York`
- Usage: Adds a new record to the collection

**2. Search**
- Parameter: Search Value
- Example: `John` or `25`
- Usage: Searches for elements containing this value

**3. Statistics**
- Parameter: Field Index (number)
- Example: `0` (for first column), `1` (for second column)
- Usage: Calculates min, max, average, sum for numeric fields
- Leave empty for general collection statistics

**4. Sort Ascending/Descending (Array/LinkedList only)**
- Parameter: Field Index (optional)
- Example: `1` to sort by second column
- Leave empty to sort by first field

---

### Tree

#### Operations that DON'T need parameters:
- **Display** - Shows tree structure (level-order)
- **In-Order Traversal** - Left, Root, Right
- **Pre-Order Traversal** - Root, Left, Right
- **Post-Order Traversal** - Left, Right, Root
- **Get Height** - Returns tree height
- **Count Nodes** - Counts total nodes
- **Count Leaves** - Counts leaf nodes

#### Operations that NEED parameters:

**1. Search**
- Parameter: Search Value
- Example: `M` or `Alice`
- Usage: Searches for a value in the tree

---

### Graph

#### Operations that DON'T need parameters:
- **Display** - Shows graph structure (adjacency list)
- **Topological Sort** - Sorts vertices (for directed graphs)
- **Connected Components** - Finds all connected components

#### Operations that NEED parameters:

**1. BFS (Breadth-First Search)**
- Parameter: Start Vertex
- Example: `A`
- Usage: Performs BFS starting from vertex A

**2. DFS (Depth-First Search)**
- Parameter: Start Vertex
- Example: `A`
- Usage: Performs DFS starting from vertex A

**3. Shortest Path**
- Parameter: Start,End (comma-separated)
- Example: `A,D` or `A, F`
- Usage: Finds shortest path from start to end vertex

---

## Common Scenarios

### Scenario 1: Display All Data
1. Load CSV file
2. Select collection type
3. Select "Display" operation
4. Click "Execute"
5. **No parameter needed** (field is disabled)

### Scenario 2: Add New Item
1. Load CSV file
2. Select collection type (Stack/Queue/LinkedList/Array)
3. Select "Add" operation
4. Parameter field becomes enabled
5. Enter data: `NewItem,Value1,Value2`
6. Click "Execute"

### Scenario 3: Search for Data
1. Load CSV file
2. Select collection type
3. Select "Search" operation
4. Parameter field becomes enabled
5. Enter search term: `John`
6. Click "Execute"

### Scenario 4: Graph BFS
1. Load graph CSV file (format: `A,B,5`)
2. Select "Graph" collection type
3. Select "BFS" operation
4. Parameter field becomes enabled
5. Enter start vertex: `A`
6. Click "Execute"

### Scenario 5: Calculate Statistics
1. Load CSV with numeric data
2. Select "Array" or "LinkedList"
3. Select "Statistics" operation
4. Parameter field becomes enabled
5. Enter field index: `1` (for second column)
6. Click "Execute"

### Scenario 6: Tree Traversal
1. Load tree CSV file (one value per line)
2. Select "Tree" collection type
3. Select "In-Order Traversal" (or Pre/Post)
4. **No parameter needed**
5. Click "Execute"

---

## Tips

1. **Parameter field is grayed out?** → Operation doesn't need parameters, just click Execute
2. **Parameter field is enabled?** → Enter the required value before clicking Execute
3. **Not sure what to enter?** → Check the label next to "Parameter:" - it tells you what's expected
4. **Error message?** → Make sure you've loaded a CSV file first
5. **Wrong operation list?** → Operations change based on selected collection type

---

## CSV File Formats

### For Stack/Queue/LinkedList/Array:
```
Name,Age,City
John,25,New York
Alice,30,London
```

### For Tree:
```
M
D
Q
B
F
```
(One value per line)

### For Graph:
```
A,B,5
B,C,3
C,D,2
```
(Format: source,destination,weight)

