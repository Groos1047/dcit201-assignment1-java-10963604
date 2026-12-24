// Name: Dennis Groos
// Student ID: 10963604
// Question 4: Test program for the notification service

public class NotificationTest {
    public static void main(String[] args) {
        // 200 characters, so it is charged as 2 parts
        String longMessage = "Exam notice. ".repeat(16).substring(0, 200);

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lab moved to 2pm"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This number is not valid"));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment is due on Friday at midnight"));
        service.add(new EmailNotification("ama.ug", "This address has no @ sign"));
        service.add(new PushNotification("tok_abc12345", "New lecture slides uploaded"));
        service.add(new PushNotification("tok_1", "This token is too short"));

        System.out.println("Long SMS length: " + longMessage.length() + " characters");

        System.out.println("\n--- Send all ---");
        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n", total);

        // Push and invalid notifications are left out
        System.out.println("\n--- Schedule all ---");
        service.scheduleAll("2027-01-15 08:00");
    }
}
