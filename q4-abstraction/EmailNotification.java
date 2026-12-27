/*
 * Name: Steilove Ohene-sabi
 * Student ID: 22469192
 * Question: 3 - Polymorphism
 */
public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {

        String email = getRecipient();

        int atIndex = email.indexOf('@');
        int dotIndex = email.indexOf('.', atIndex + 1);

        return atIndex > 0 && dotIndex > atIndex + 1
                && dotIndex < email.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + getRecipient()
                + " at " + dateTime;
    }
}