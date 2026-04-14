import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class Task3Test {

    @Test
    void shouldProcessAllRecordsCorrectly() throws InterruptedException {
        BankStatementBatchProcessor processor = new BankStatementBatchProcessor();

        List<StatementRecord> records = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            records.add(new StatementRecord());
        }

        processor.process(records);

        // After fix: count should match exactly
        assertEquals(1000, processor.getProcessedCount());
    }
}
