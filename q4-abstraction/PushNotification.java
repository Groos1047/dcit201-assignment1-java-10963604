// Name: Dennis Groos
// Student ID: 10963604
// Question 4: Abstraction - app push channel (cannot be scheduled)

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    // The device token starts with tok_ and has at least 12 characters
    @Override
    public boolean isValidRecipient() {
        return getRecipient().startsWith("tok_") && getRecipient().length() >= 12;
    }

    // Push is free
    @Override
    public double getCost() {
        return 0;
    }
}
