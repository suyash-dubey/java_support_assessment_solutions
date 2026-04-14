/*A PSU bank client reported the following error intermittently at peak load. Answer the three questions below the trace in ANALYSIS.md or as comments in Task2Analysis.java.

ERROR 2024-04-10 09:14:33 [http-nio-8080-exec-23]
  c.s.dlp.service.StatementProcessorService - Processing failed

java.util.ConcurrentModificationException
  at java.util.ArrayList$Itr.checkForComodification(ArrayList.java:911)
  at java.util.ArrayList$Itr.next(ArrayList.java:861)
  at c.s.dlp.service.StatementProcessorService
       .filterTransactions(StatementProcessorService.java:142)
  at c.s.dlp.service.StatementProcessorService
       .processStatement(StatementProcessorService.java:98)
  at c.s.dlp.controller.StatementController
       .upload(StatementController.java:67)

Answer the following three questions:
What is the exact cause of ConcurrentModificationException in Java?
What code pattern at line 142 most likely triggered this error?
Provide the minimal code change (one or two lines) that resolves this safely.

*/
//1->What is the exact cause of ConcurrentModificationException in Java?
// 1. Cause:
// ConcurrentModificationException happens when a collection (like ArrayList)
// is modified (add/remove) while it is being iterated using an iterator or for-each loop.
//2->What code pattern at line 142 most likely triggered this error?
// 2. Likely issue at line 142:
// A for-each loop over a list where elements are being removed inside the loop.
// Example:
// for (Transaction t : transactions) {
//     if (condition) {
//         transactions.remove(t);   // causes exception
//     }
// }
//3->Provide the minimal code change (one or two lines) that resolves this safely.
// 3. Minimal fix:
// Use iterator and remove via iterator instead of list

Iterator<Transaction> it = transactions.iterator(); // FIX
while (it.hasNext()) {
    if (condition) {
        it.remove(); // FIX: safe removal
    }
}
