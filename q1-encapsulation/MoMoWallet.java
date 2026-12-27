/*
 * Name: Steilove Ohene-sabi
 * Student ID:22469192
 * Question: 1
 */
public class MoMoWallet {

    // Constant for the maximum daily withdrawal limit
    public static final double DAILY_LIMIT = 5000.0;

    // Private fields
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number!");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits!");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;

        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // Deposit method
    public boolean deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Deposit failed: Amount must be greater than zero.");
            return false;
        }

        balance += amount;
        transactionCount++;

        System.out.println("Deposit successful: GHS " + amount);
        return true;
    }

    // Withdrawal method
    public boolean withdraw(double amount, String pin) {

        if (!this.pin.equals(pin)) {
            System.out.println("Withdrawal failed: Incorrect PIN.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Withdrawal failed: Invalid amount.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Withdrawal failed: Insufficient balance.");
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("Withdrawal failed: Daily limit exceeded.");
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        System.out.println("Withdrawal successful: GHS " + amount);
        return true;
    }

    // Transfer method
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null) {
            System.out.println("Transfer failed: Receiver does not exist.");
            return false;
        }

        if (to == this) {
            System.out.println("Transfer failed: Cannot transfer to the same wallet.");
            return false;
        }

        if (withdraw(amount, pin)) {
            to.deposit(amount);

            System.out.println("Transfer successful!");
            return true;
        }

        return false;
    }

    // Change PIN method
    public boolean changePin(String oldPin, String newPin) {

        if (!this.pin.equals(oldPin)) {
            System.out.println("PIN change failed: Incorrect old PIN.");
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            System.out.println("PIN change failed: New PIN must be exactly 4 digits.");
            return false;
        }

        this.pin = newPin;

        System.out.println("PIN changed successfully.");
        return true;
    }

    // Getter methods
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****"
                + phoneNumber.substring(7);
    }

    // toString method
    @Override
    public String toString() {
        return String.format(java.util.Locale.US,
                "%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}
