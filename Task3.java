public class BankStatementBatchProcessor {

  // FIX: processedCount++ is not thread-safe (race condition) because multiple threads
// can update it at the same time and lose increments. AtomicInteger provides atomic
// operations, ensuring each increment is counted correctly.
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);
                // FIX: atomic increment to avoid lost updates
                processedCount.incrementAndGet();
            });
        }
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    public int getProcessedCount() {
        // FIX: return value from AtomicInteger
        return processedCount.get();
    }
}
