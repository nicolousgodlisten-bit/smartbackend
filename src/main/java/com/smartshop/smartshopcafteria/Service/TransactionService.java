package com.smartshop.smartshopcafteria.Service;

import com.smartshop.smartshopcafteria.Entity.Transaction;
import com.smartshop.smartshopcafteria.Repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor

public class TransactionService {
    private final TransactionRepository transactionRepository;

    //post
    public Transaction addTransactions(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    //get
    public Transaction getTransaction(Double transactionDate) {
        return (Transaction) transactionRepository.findByTransactionDate(transactionDate)
                .orElseThrow(() -> new RuntimeException("Miamala ya hiyo siku haijapatikana" + transactionDate));

    }

    public Transaction getTransactionStudent(String studentName) {
        return (Transaction) transactionRepository.findByStudentsName(studentName)
                .orElseThrow(() -> new RuntimeException("Miamala ya mwanafunzi husika haijapatikana" + studentName));

    }

    public Transaction getTransactionProduct(String productName) {
        return (Transaction) transactionRepository.findByProductName(productName)
                .orElseThrow(() -> new RuntimeException("Miamala ya hiyo product haijapatikana" + productName));
    }

    //put
    public Transaction updateTransaction(Double Transaction, Transaction update) {
        Transaction transaction = getTransaction(Transaction);

        transaction.setTransactionDate(update.getTransactionDate());
        transaction.setStudent(update.getStudent());
        transaction.setDischargedAmount(update.getDischargedAmount());
        transaction.setProduct(update.getProduct());

        return transactionRepository.save(transaction);
    }

    //delete
    public void futaTransaction(Double id){
        Transaction transaction = getTransaction(id);
        transactionRepository.delete(transaction);
    }

    //patch
    public Transaction patchTransaction(Double id, Map<String, Object> update) {
        Transaction transaction = getTransaction(id);

        update.forEach((key, value) -> {
            switch (key) {
                case "dischargedAmount":
                    transaction.setDischargedAmount((Double) value);
                    break;
            }
        });
    return transactionRepository.save(transaction);
}





    

}
