package com.bank.api.service;

import com.bank.api.model.Transaction;
import com.bank.api.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.util.List;

@Service
public class ReportService {

    private final TransactionRepository transactionRepository;

    public ReportService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public ByteArrayInputStream loadCsvReport() {
        List<Transaction> transactions = transactionRepository.findAll();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(out);

        // Header
        writer.println("Id,Type,Amount,FromAccount,ToAccount,Date");

        for (Transaction t : transactions) {
            writer.printf("%d,%s,%s,%s,%s,%s\n",
                    t.getId(),
                    t.getType(),
                    t.getAmount(),
                    t.getFromAccount() != null ? t.getFromAccount().getAccountNumber() : "N/A",
                    t.getToAccount() != null ? t.getToAccount().getAccountNumber() : "N/A",
                    t.getTimestamp());
        }
        writer.flush();
        return new ByteArrayInputStream(out.toByteArray());
    }
}
