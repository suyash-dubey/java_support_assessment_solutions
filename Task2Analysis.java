
//1->What is the exact cause of ConcurrentModificationException in Java?
// 1. Cause:
// ConcurrentModificationException occurs when a collection is modified
// (add/remove) while it is being iterated. Internally, the iterator detects
// that the collection was changed during iteration and throws this exception
// (fail-fast behavior).
//2->What code pattern at line 142 most likely triggered this error?
// 2. Most likely the issue at line 142:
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
