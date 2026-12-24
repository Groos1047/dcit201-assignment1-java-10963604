// Name: Dennis Groos
// Student ID: 10963604
// Question 4: Abstraction - email channel

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    // Must contain an @ with a . somewhere after it
    @Override
    public boolean isValidRecipient() {
        int at = getRecipient().indexOf('@');
        return at >= 0 && getRecipient().indexOf('.', at) > at;
    }

    // Email is free
    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
