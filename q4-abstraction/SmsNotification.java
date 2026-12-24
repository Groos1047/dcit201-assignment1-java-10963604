// Name: Dennis Groos
// Student ID: 10963604
// Question 4: Abstraction - SMS channel

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    // 10 digits starting with 0
    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    // GHS 0.05 for every 160 characters, rounded up to a full part
    @Override
    public double getCost() {
        double parts = Math.ceil(getMessage().length() / 160.0);
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
