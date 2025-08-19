package com.yourpackage.upialertsystem.utils;

public class BankValidator {

    /**
     * Check if message is from official bank (sender ends with -S)
     */
    public static boolean isOfficialBankMessage(String sender, String message) {
        // Check if sender ends with -S (official format)
        if (!isOfficialBankSender(sender)) {
            return false;
        }

        // Validate message content
        return isValidTransactionMessage(message);
    }

    /**
     * Check if sender ends with -S
     */
    private static boolean isOfficialBankSender(String sender) {
        if (sender == null || sender.isEmpty()) {
            return false;
        }
        return sender.endsWith("-S") || sender.endsWith("-s");
    }

    /**
     * Validate transaction message
     */
    private static boolean isValidTransactionMessage(String message) {
        if (message == null || message.isEmpty()) {
            return false;
        }

        String lowerMessage = message.toLowerCase();

        // Must contain amount
        boolean hasAmount = message.matches(".*[Rr][Ss]\\.?\\s*\\d+.*") ||
                message.matches(".*INR\\s*\\d+.*");

        // Must contain transaction type
        boolean hasTransaction = lowerMessage.contains("credited") ||
                lowerMessage.contains("debited") ||
                lowerMessage.contains("received") ||
                lowerMessage.contains("sent");

        return hasAmount && hasTransaction;
    }
}