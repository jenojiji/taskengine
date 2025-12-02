package org.jeno.metrics;

public class TaskEngineStats {
    private final long totalSubmitted;
    private final long totalCompleted;
    private final long totalFailed;
    private final long totalExecutionTimeNanos;
    private final int activeWorkers;
    private final int queueSize;
    private final int workerCount;

    public TaskEngineStats(long totalSubmitted, long totalCompleted, long totalFailed, long totalExecutionTimeNanos, int activeWorkers, int queueSize, int workerCount) {
        this.totalSubmitted = totalSubmitted;
        this.totalCompleted = totalCompleted;
        this.totalFailed = totalFailed;
        this.totalExecutionTimeNanos = totalExecutionTimeNanos;
        this.activeWorkers = activeWorkers;
        this.queueSize = queueSize;
        this.workerCount = workerCount;
    }

    public long getTotalSubmitted() {
        return totalSubmitted;
    }

    public long getTotalCompleted() {
        return totalCompleted;
    }

    public long getTotalFailed() {
        return totalFailed;
    }

    public long getTotalExecutionTimeNanos() {
        return totalExecutionTimeNanos;
    }

    public int getActiveWorkers() {
        return activeWorkers;
    }

    public int getQueueSize() {
        return queueSize;
    }

    public int getWorkerCount() {
        return workerCount;
    }

    public double getAverageExecutionTimeMillis() {
        if (totalCompleted == 0) {
            return 0;
        }
        return (totalExecutionTimeNanos / 1_000_000.00) / (double) totalCompleted;
    }

    @Override
    public String toString() {
        return "TaskEngineStats{" +
                "totalSubmitted=" + totalSubmitted +
                ", totalCompleted=" + totalCompleted +
                ", totalFailed=" + totalFailed +
                ", totalExecutionTimeMillis=" + (totalExecutionTimeNanos / 1_000_000.0) +
                ", averageExecutionMillis=" + String.format("%.3f", getAverageExecutionTimeMillis()) +
                ", activeWorkers=" + activeWorkers +
                ", queueSize=" + queueSize +
                ", workerCount=" + workerCount +
                '}';
    }
}
