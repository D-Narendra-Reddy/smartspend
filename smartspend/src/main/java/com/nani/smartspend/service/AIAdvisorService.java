package com.nani.smartspend.service;


import com.nani.smartspend.model.Transaction;
import com.nani.smartspend.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AIAdvisorService {

    private final ChatClient chatClient;
    private final TransactionRepository transactionRepository;

    // Answer user's natural language financial question
    public String askAdvisor(String userQuestion) {
        List<Transaction> transactions = transactionRepository.findAll();

        StringBuilder dataBuilder = new StringBuilder();
        dataBuilder.append("Here is the user's financial transaction data:\n");
        for (Transaction t : transactions) {
            dataBuilder.append(String.format(
                    "- [%s] %s | ₹%.2f | %s | %s\n",
                    t.getType(), t.getDescription(), t.getAmount(),
                    t.getCategory(), t.getDate()
            ));
        }

        String prompt = dataBuilder +
                "\nBased on this data, answer the following question as a financial advisor:\n" +
                userQuestion +
                "\nGive practical, concise advice in 3-5 sentences.";

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    // Auto-generate monthly financial summary
    public String generateMonthlySummary() {
        List<Object[]> categoryExpenses = transactionRepository.getTotalExpenseByCategory();
        Double totalIncome = transactionRepository.getTotalIncome();
        Double totalExpense = transactionRepository.getTotalExpense();

        StringBuilder sb = new StringBuilder();
        sb.append("Financial Summary:\n");
        sb.append("Total Income: ₹").append(totalIncome != null ? totalIncome : 0).append("\n");
        sb.append("Total Expense: ₹").append(totalExpense != null ? totalExpense : 0).append("\n");
        sb.append("Spending by category:\n");

        for (Object[] row : categoryExpenses) {
            sb.append("- ").append(row[0]).append(": ₹").append(row[1]).append("\n");
        }

        String prompt = sb + "\nAs a financial advisor, provide a monthly summary with:\n" +
                "1. Key observations about spending\n" +
                "2. Top 2 areas to cut costs\n" +
                "3. One saving tip\n" +
                "Keep it under 150 words.";

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}