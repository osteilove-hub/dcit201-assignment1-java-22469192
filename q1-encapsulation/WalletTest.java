/*
 * Name: Steilove Ohene-sabi
 * Student ID:22469192
 * Question: 1
 */ 
public class WalletTest {

    public static void main(String[] args) {

        // Creating two wallet objects
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kwame Asante", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // 1. Valid deposit
        System.out.println("\n1. Valid Deposit:");
        wallet1.deposit(7000.00);

        // 2. Invalid deposit
        System.out.println("\n2. Invalid Deposit:");
        wallet1.deposit(0);

        // 3. Withdrawal with wrong PIN
        System.out.println("\n3. Withdrawal with Wrong PIN:");
        wallet1.withdraw(500, "9999");

        // 4. Successful withdrawal
        System.out.println("\n4. Successful Withdrawal:");
        wallet1.withdraw(1000, "1234");

        // 5. Transfer between wallets
        System.out.println("\n5. Transfer Between Wallets:");
        wallet1.transfer(wallet2, 500, "1234");

        // 6. Withdrawal larger than balance
        System.out.println("\n6. Withdrawal Larger Than Balance:");
        wallet1.withdraw(10000, "1234");

        // 7. Withdrawal that breaks the daily limit
        System.out.println("\n7. Daily Withdrawal Limit Test:");
        wallet1.withdraw(3501, "1234");

        // 8. PIN change
        System.out.println("\n8. PIN Change:");
        wallet1.changePin("1234", "4321");

        // Test the new PIN
        System.out.println("\nTesting New PIN:");
        wallet1.withdraw(100, "4321");

        // 9. Invalid phone number
        System.out.println("\n9. Invalid Phone Number Test:");

        try {
            MoMoWallet invalidWallet = new MoMoWallet(
                    "John Mensah", "1234567890", "1111");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: "
                    + e.getMessage());
        }

        // Display both wallets
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        // Display transaction counts
        System.out.println("\n===== TRANSACTION COUNTS =====");

        System.out.println(wallet1.getOwnerName() + ": "
                + wallet1.getTransactionCount() + " transactions");

        System.out.println(wallet2.getOwnerName() + ": "
                + wallet2.getTransactionCount() + " transactions");
    }

    public static class MoMoWallet {
        private String ownerName;
        private String phoneNumber;
        private String pin;
        private double balance;
        private double dailyWithdrawals;
        private int transactionCount;

        public MoMoWallet(String ownerName, String phoneNumber, String pin) {
            if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
                throw new IllegalArgumentException("Invalid phone number");
            }

            this.ownerName = ownerName;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
            this.balance = 0.0;
            this.dailyWithdrawals = 0.0;
            this.transactionCount = 0;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("Invalid deposit amount.");
                return;
            }

            balance += amount;
            transactionCount++;
            System.out.printf("Deposited GHS %.2f. New balance: GHS %.2f%n", amount, balance);
        }

        public void withdraw(double amount, String enteredPin) {
            if (!pin.equals(enteredPin)) {
                System.out.println("Incorrect PIN.");
                return;
            }
            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount.");
                return;
            }
            if (amount > balance) {
                System.out.println("Insufficient balance.");
                return;
            }
            if (dailyWithdrawals + amount > 5000) {
                System.out.println("Daily withdrawal limit exceeded.");
                return;
            }

            balance -= amount;
            dailyWithdrawals += amount;
            transactionCount++;
            System.out.printf("Withdrew GHS %.2f. New balance: GHS %.2f%n", amount, balance);
        }

        public void transfer(MoMoWallet recipient, double amount, String enteredPin) {
            if (!pin.equals(enteredPin)) {
                System.out.println("Incorrect PIN.");
                return;
            }
            if (recipient == null) {
                System.out.println("Invalid recipient wallet.");
                return;
            }
            if (amount <= 0) {
                System.out.println("Invalid transfer amount.");
                return;
            }
            if (amount > balance) {
                System.out.println("Insufficient balance.");
                return;
            }
            if (dailyWithdrawals + amount > 5000) {
                System.out.println("Daily withdrawal limit exceeded.");
                return;
            }

            balance -= amount;
            recipient.balance += amount;
            dailyWithdrawals += amount;
            transactionCount++;
            recipient.transactionCount++;
            System.out.printf("Transferred GHS %.2f to %s. New balance: GHS %.2f%n",
                    amount, recipient.ownerName, balance);
        }

        public void changePin(String oldPin, String newPin) {
            if (!pin.equals(oldPin)) {
                System.out.println("Incorrect old PIN.");
                return;
            }
            if (newPin == null || !newPin.matches("\\d{4}")) {
                System.out.println("New PIN must contain exactly four digits.");
                return;
            }

            pin = newPin;
            System.out.println("PIN changed successfully.");
        }

        public String getOwnerName() {
            return ownerName;
        }

        public int getTransactionCount() {
            return transactionCount;
        }

        @Override
        public String toString() {
            return String.format("Owner: %s | Phone: %s | Balance: GHS %.2f",
                    ownerName, phoneNumber, balance);
        }
    }
}
