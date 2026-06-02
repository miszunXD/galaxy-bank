package pl.kurs.java.galaxy_bank;

import java.util.Comparator;

public class TransactionAmountComparator implements Comparator<Transaction> {
    @Override
    public int compare(Transaction firstTransaction, Transaction secondTransaction) {
        return secondTransaction.getAmount().compareTo(firstTransaction.getAmount());
    }
}
