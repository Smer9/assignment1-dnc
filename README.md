# Assignment 1 — Divide and Conquer Algorithms


- Implement classic divide-and-conquer algorithms with safe recursion patterns.
- Analyze running-time recurrences using **Master Theorem** (3 cases) and **Akra–Bazzi intuition**; validate with measurements.
- Collect metrics (time, recursion depth, comparisons/allocations) and communicate results via a short report and clean Git history.

---


### 1. MergeSort (Θ(n log n), Master Case 2)
- Linear merge procedure.
- Reusable buffer to avoid repeated allocations.
- Small-n cut-off to insertion sort.

### 2. QuickSort (expected Θ(n log n))
- Randomized pivot selection.
- Always recurse on the smaller partition, iterate over the larger one (bounded stack depth).

### 3. Deterministic Select (Median-of-Medians, Θ(n))
- Grouping by 5 and selecting the median of medians as pivot.
- In-place partitioning.
- Recurse only into the required side (prefer smaller side).

### 4. Closest Pair of Points in 2D (Θ(n log n))
- Sort points by x-coordinate, recursive split.
- “Strip” check by y-order with 7–8 neighbor scan.

---

## Architecture Notes (Report 30%)
- Recursion depth is bounded by design:
    - QuickSort uses smaller-side recursion to ensure depth ≈ O(log n).
    - MergeSort reuses buffers and switches to insertion sort at small sizes.
    - Deterministic Select reduces the problem by ~30% each step.
    - Closest Pair leverages divide-and-conquer with controlled merge steps.
- Allocations are minimized with buffer reuse and in-place partitioning.

### Recurrence Analyses
- **MergeSort**: T(n) = 2T(n/2) + Θ(n) → Θ(n log n) (Master Case 2).
- **QuickSort**: T(n) = T(αn) + T((1−α)n) + Θ(n); expected depth ≈ O(log n).
- **Deterministic Select**: T(n) = T(n/5) + T(7n/10) + Θ(n) → Θ(n).
- **Closest Pair**: T(n) = 2T(n/2) + Θ(n) → Θ(n log n).

---

## Metrics and Results
- Collected **time, recursion depth, number of comparisons/allocations**.
- Results written into **CSV files** for analysis.
- Plots (time vs n, depth vs n) demonstrate alignment with theoretical complexity.
- Discussion includes constant-factor effects (e.g., cache locality, JVM GC impact).
<img src="chart.png">
<img src="chart (1).png">
---


### Branching Strategy
- **main** — only stable releases (`v0.1`, `v1.0`).
- **feature/mergesort**, **feature/quicksort**, **feature/select**, **feature/closest**, **feature/metrics**.

### Commit Storyline
- `init`: maven, junit5, ci, readme
- `feat(metrics)`: counters, depth tracker, CSV writer
- `feat(mergesort)`: baseline + reuse buffer + cutoff + tests
- `feat(quicksort)`: smaller-first recursion, randomized pivot + tests
- `refactor(util)`: partition, swap, shuffle, guards
- `feat(select)`: deterministic select (MoM5) + tests
- `feat(closest)`: divide-and-conquer implementation + tests
- `feat(cli)`: parse args, run algos, emit CSV
- `bench(jmh)`: harness for select vs sort
- `docs(report)`: master cases & AB intuition, initial plots
- `fix`: edge cases (duplicates, tiny arrays)
- `release`: v1.0

---


- **Sorting**: correctness checked on random and adversarial arrays. Verified recursion depth: QuickSort depth ≤ ~2·⌊log₂ n⌋ + O(1).
- **Select**: compared results with `Arrays.sort(a)[k]` across 100 random trials.
- **Closest Pair**: validated against O(n²) brute force for n ≤ 2000; fast D&C used for large n.

---

## Summary
The experimental results align well with theoretical predictions:
- MergeSort and QuickSort both show Θ(n log n) scaling.
- Deterministic Select runs in linear time with slightly larger constants.
- Closest Pair validates the O(n log n) bound with practical performance benefits.  
