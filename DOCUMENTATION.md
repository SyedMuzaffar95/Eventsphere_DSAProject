# EventSphere - Smart Event Planning & Management System
## Advanced Data Structures & Algorithms Implementation

### Project Overview
EventSphere is a comprehensive Java application that demonstrates the implementation of 6 modules of Data Structures and Algorithms (DSA) through a practical event management system. The project showcases how advanced algorithmic techniques can solve real-world problems in event planning and management.

---

## 📋 System Architecture

### Core Components
1. **Event Management** - Manages events with all properties
2. **Participant Management** - Handles participant registrations
3. **Venue Management** - Manages event venues and their connections
4. **Advanced DSA Modules** - Implements 6 comprehensive modules

---

## 🎯 Module Descriptions

### **Module 1: Trees & Balanced Search Structures (CO1)**
**Topic:** Binary Search Trees and AVL Trees

**Algorithms Implemented:**
- **Binary Search Tree (BST)**
  - Insert, Search, Delete operations
  - Tree traversals: Inorder, Preorder, Postorder
  - Find events in price ranges
  - Use Case: Quick event lookups by EventID

- **AVL Tree**
  - Self-balancing binary search tree
  - 4 rotation cases: LL, RR, LR, RL
  - Maintains O(log n) operations
  - Use Case: Maintains balanced event database for O(log n) insertion/deletion

**Applications:**
- Index events by EventID with guaranteed O(log n) search
- Efficient insertion and deletion of event records
- Sorted event traversal for scheduling

---

### **Module 2: Multiway Trees & Range Query Structures (CO2)**

**Algorithms Implemented:**

1. **B-Tree**
   - Multi-way search tree with order = 3
   - Range queries on event prices
   - Split and merge operations
   - Use Case: Index event booking database

2. **Fenwick Tree (Binary Indexed Tree)**
   - Prefix sum queries in O(log n)
   - Point update in O(log n)
   - Cumulative statistics on registrations
   - Use Case: Cumulative participant statistics across time intervals

3. **Segment Tree**
   - Range sum queries
   - Point updates
   - Used for analytics and interval queries
   - Use Case: Registrations analysis across time periods

**Applications:**
- Range queries on event prices: "Find all events between $2000-$5000"
- Cumulative registration statistics
- Interval analytics and trend analysis

---

### **Module 3: Graph Algorithms for Event Networks (CO3)**

**Algorithms Implemented:**

1. **Graph Representation**
   - Adjacency list representation
   - Support for weighted and unweighted edges
   - Venue connectivity network

2. **BFS (Breadth-First Search)**
   - Analyze venue accessibility
   - Find shortest path (unit weights)
   - Connectivity analysis
   - Use Case: Check accessibility between venues

3. **DFS (Depth-First Search)**
   - Detect scheduling conflicts
   - Find connected components
   - Cycle detection
   - Use Case: Identify isolated venue networks

4. **Prim's Minimum Spanning Tree**
   - Optimize venue network connections
   - Minimize connection costs
   - Use Case: Build minimal cost logistics network

**Applications:**
- Venue network analysis
- Logistics optimization
- Scheduling conflict detection
- Accessibility analysis

---

### **Module 4: Shortest Path Optimization (CO4)**

**Algorithms Implemented:**

1. **Dijkstra's Algorithm**
   - Single-source shortest path
   - All positive weights
   - O(E log V) with priority queue
   - Use Case: Find shortest routes to event venues

2. **Bellman-Ford Algorithm**
   - Handles negative weights
   - Detects negative cycles
   - O(VE) complexity
   - Use Case: Travel cost optimization with discounts

3. **Floyd-Warshall Algorithm**
   - All-pairs shortest paths
   - O(V³) complexity
   - Use Case: Venue connectivity analysis matrix

4. **Topological Sort**
   - Dependency ordering
   - Kahn's algorithm for cycle detection
   - Use Case: Schedule event activities in order

**Applications:**
- Optimize delivery routes
- Event activity scheduling with dependencies
- Travel cost calculations
- Network connectivity analysis

---

### **Module 5: Advanced Sorting & Data Ranking (CO5)**

**Algorithms Implemented:**

1. **Merge Sort** - O(n log n)
   - Stable sorting
   - Used for: Sorting large event schedules

2. **Quick Sort** - O(n log n) average
   - Fast in-place sorting
   - Used for: Ranking events by popularity

3. **Heap Sort** - O(n log n)
   - Consistent performance
   - Used for: Identify most attended events

4. **Counting Sort** - O(n + k)
   - Linear time for integer ranges
   - Used for: Sort registrations

5. **Radix Sort** - O(d × n)
   - Non-comparative sorting
   - Used for: Sort ticket numbers and event IDs

**Applications:**
- Sort events by various criteria
- Rank events by popularity/attendance
- Sort participant lists
- Ticket numbering systems

---

### **Module 6: Greedy Algorithms & Dynamic Programming (CO6)**

**Algorithms Implemented:**

1. **Activity Selection** (Greedy)
   - Schedule non-overlapping events
   - Maximize number of activities
   - O(n log n) complexity
   - Use Case: Schedule multiple event sessions

2. **Fractional Knapsack** (Greedy)
   - Maximize value with capacity constraint
   - Items can be divided
   - O(n log n) with sorting
   - Use Case: Allocate venue capacity efficiently

3. **0/1 Knapsack** (Dynamic Programming)
   - Maximize value within weight limit
   - Items cannot be divided
   - O(n × W) complexity
   - Use Case: Select events for optimal resource usage

4. **Longest Increasing Subsequence (LIS)** (DP)
   - Find growth patterns
   - Trend analysis
   - O(n²) complexity
   - Use Case: Analyze attendance growth trends

**Applications:**
- Schedule non-overlapping event sessions
- Optimize venue capacity allocation
- Select high-value events
- Analyze attendance trends

---

## 📁 Project Structure

```
EventSphere/
├── Manager/
│   ├── Event.java
│   └── Participant.java
├── Model/
│   ├── EventManager.java
│   ├── ParticipantManager.java
│   └── Venue.java
├── Module1/
│   ├── AVLTree.java
│   └── BST.java
├── Module2/
│   ├── BTree.java
│   ├── FenwickTree.java
│   └── SegmentTree.java
├── Module3/
│   ├── Graph.java
│   ├── BFS.java
│   ├── DFS.java
│   ├── PrimMST.java
│   └── BST.java
├── Module4/
│   ├── Dijkstra.java
│   ├── BellmanFord.java
│   ├── FloydWarshall.java
│   └── TopologicalSort.java
├── Module5/
│   ├── MergeSort.java
│   ├── QuickSort.java
│   ├── HeapSort.java
│   ├── CountingSort.java
│   └── RadixSort.java
├── Module6/
│   ├── ActivitySelection.java
│   ├── FractionalKnapsack.java
│   ├── Knapsack.java
│   └── LIS.java
├── utils/
│   └── Menu.java
└── Main.java
```

---

## 🚀 How to Run

### Compilation
```bash
javac -d . EventSphere/Main.java
```

### Execution
```bash
java EventSphere.Main
```

### Interactive Menu
The application provides an interactive menu system:
1. **Manage Events** - Add, search, and display events
2. **Manage Participants** - Add and display participants
3. **Tree Structures** - Explore AVL and BST
4. **Range Queries** - Demonstrate B-Tree, Fenwick Tree, Segment Tree
5. **Graph Algorithms** - BFS, DFS, and MST
6. **Shortest Path** - Dijkstra, Bellman-Ford, Floyd-Warshall
7. **Sorting Algorithms** - All 5 sorting methods
8. **Greedy & DP** - Activity Selection, Knapsack, LIS

---

## 💡 Key Features

### 1. **Comprehensive Event Management**
- Create and manage events with full details
- Track registrations and popularity
- Organize by date, venue, and price

### 2. **Advanced Data Structures**
- Multiple indexing strategies (AVL, BST, B-Tree)
- Efficient range queries
- Cumulative statistics tracking

### 3. **Graph & Network Analysis**
- Venue connectivity analysis
- Shortest path computations
- Network optimization

### 4. **Scheduling Optimization**
- Non-overlapping event scheduling
- Resource allocation
- Activity dependency management

### 5. **Analytics & Reporting**
- Attendance trend analysis
- Popularity rankings
- Performance statistics

---

## 📊 Complexity Analysis

| Operation | Data Structure | Time Complexity | Space Complexity |
|-----------|----------------|-----------------|------------------|
| Search Event | AVL Tree | O(log n) | O(n) |
| Range Query | Segment Tree | O(log n) | O(n) |
| Activity Select | Greedy | O(n log n) | O(n) |
| Shortest Path | Dijkstra | O(E log V) | O(V) |
| Sort Events | Merge Sort | O(n log n) | O(n) |
| Knapsack | DP | O(n × W) | O(n × W) |

---

## 🔍 Sample Use Cases

### Use Case 1: Event Scheduling
1. Load all events into AVL Tree for quick lookup
2. Use Activity Selection to schedule non-overlapping sessions
3. Display final schedule using sorted output

### Use Case 2: Venue Network Optimization
1. Build graph of venues and connections
2. Use Prim's MST to find minimum cost network
3. Use Dijkstra to find shortest routes

### Use Case 3: Resource Allocation
1. Use B-Tree for range queries on event prices
2. Apply Fractional Knapsack to allocate venue capacity
3. Track cumulative statistics with Fenwick Tree

### Use Case 4: Analytics
1. Use LIS to identify growth trends
2. Use Segment Tree for interval statistics
3. Rank events using Heap Sort

---

## ✨ Quality Features

- **Modular Design**: Each module is independent and reusable
- **Clear Documentation**: Well-commented code with explanations
- **User-Friendly Interface**: Interactive menu system
- **Comprehensive Testing**: Demo functions for all algorithms
- **Error Handling**: Input validation and exception handling
- **Performance Metrics**: Complexity analysis for each algorithm

---

## 📚 Learning Outcomes

By studying this project, you will understand:

✅ Advanced tree structures (AVL, B-Tree, Segment Tree)
✅ Graph algorithms and network analysis
✅ Shortest path optimization techniques
✅ Efficient sorting and searching
✅ Greedy vs. Dynamic Programming approaches
✅ Real-world DSA applications
✅ Algorithm complexity analysis
✅ System design using DSA concepts

---

## 🎓 Educational Value

This project demonstrates:
- How theoretical DSA concepts apply to real-world problems
- Proper implementation of complex algorithms
- Integration of multiple DSA techniques
- Software design with data structures
- Performance optimization strategies

---

## 👨‍💻 Author Notes

This EventSphere system showcases the power of Data Structures and Algorithms in solving practical problems. Each module builds upon previous knowledge, creating a comprehensive learning journey through advanced algorithmic concepts.

---

**Last Updated:** 2024
**Version:** 1.0
**Status:** Complete and Fully Documented
