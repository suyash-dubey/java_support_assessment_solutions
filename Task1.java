/*
T1
Fix: LoanAccountService.getOverdueLoans()
Marks: 20  |  Fix all defects, add // FIX: comments
  BUG


The method below is throwing a NullPointerException in production for some accounts. It is also returning incorrect results for accounts with zero outstanding balance. Identify and fix all defects.

public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
    List<LoanAccount> result = null;

    for (LoanAccount account : accounts) {
        if (account.getDueDate().before(new Date())) {
            if (account.getOutstandingBalance() > 0) {
                result.add(account);
            }
        }
    }
    return result;
}

// LoanAccount fields:
// Date dueDate          — may be null for restructured accounts
// double outstandingBalance
// String accountId      — always non-null

Hint: At least 3 distinct defects exist in this snippet. Full marks require all three found and fixed.
*/
public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX 1: result was null; initialise to a real ArrayList to prevent NullPointerException on result.add()
        List<LoanAccount> result = new ArrayList<>();

        for (LoanAccount account : accounts) {

            // FIX 2: account.getDueDate() can be null for restructured accounts as in field information.
            //         A null-check before calling .before() to prevent NullPointerException.
            if (account.getDueDate() != null && account.getDueDate().before(new Date())) {

              // FIX 3: Only include accounts where some amount is still pending.
              // Zero or negative balance means nothing is due, so skip those.
                if (account.getOutstandingBalance() > 0.0) {
                    result.add(account);
                }
            }
        }

        return result;
    }

}
