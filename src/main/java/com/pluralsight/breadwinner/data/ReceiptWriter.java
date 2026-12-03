package com.pluralsight.breadwinner.data;

import com.pluralsight.breadwinner.model.Order;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public boolean saveReceipt(Order order) {

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = now.format(formatter) + ".txt";

        Path filePath = Path.of("receipts", fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardOpenOption.CREATE_NEW)) {

            writer.write("""
                    =====================================================================
                                                 BREADWINNER
                                              CUSTOMER RECEIPT
                    =====================================================================
                    
                    """);

            writer.write("Date: " + now.format(DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")));
            writer.newLine();
            writer.newLine();

            writer.write(order.getOrderSummary());

            writer.write("""
                    
                    =====================================================================
                                      THANK YOU FOR YOUR ORDER!
                                       GREATNESS BETWEEN TWO SLICES
                    =====================================================================
                    """);

            System.out.println("\nReceipt saved successfully!");

            return true;

        } catch (IOException e) {
            System.out.println("\nUnable to save receipt: " + e.getMessage());
            return false;
        }
    }
}

