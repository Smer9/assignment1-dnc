package org.Kuanysh.dnc.metrics;

public class TrialResult {
    public final String algorithm;
    public final int n;
    public final long timeNs;
    public final int maxDepth;
    public final long comparisons;
    public final long allocations;

    public TrialResult(String algorithm, int n, long timeNs, int maxDepth, long comparisons, long allocations) {
        this.algorithm = algorithm;
        this.n = n;
        this.timeNs = timeNs;
        this.maxDepth = maxDepth;
        this.comparisons = comparisons;
        this.allocations = allocations;
    }

    public String toCsv() {
        return algorithm + "," + n + "," + timeNs + "," + maxDepth + "," + comparisons + "," + allocations;
    }

    public static String header() {
        return "algorithm,n,time_ns,max_depth,comparisons,allocations";
    }
}
