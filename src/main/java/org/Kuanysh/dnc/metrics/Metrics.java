package org.Kuanysh.dnc.metrics;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Metrics {
    private long comparisons = 0;
    private long allocations = 0;
    private int maxDepth = 0;

    public void countCompare() { comparisons++; }
    public void addAlloc(long bytes) { allocations += bytes; }
    public void enterDepth(int depth) { if (depth > maxDepth) maxDepth = depth; }

    public long getComparisons() { return comparisons; }
    public long getAllocations() { return allocations; }
    public int getMaxDepth() { return maxDepth; }

    public void reset() {
        comparisons = 0;
        allocations = 0;
        maxDepth = 0;
    }

    // Запись CSV (простая реализация)
    public static void writeCsv(List<TrialResult> results, Path out) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(TrialResult.header()).append("\n");
        for (TrialResult t : results) {
            sb.append(t.toCsv()).append("\n");
        }
        Files.write(out, sb.toString().getBytes());
    }
}
