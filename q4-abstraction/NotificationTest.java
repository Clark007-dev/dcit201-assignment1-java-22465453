// Name: Benn Clark Bentil  Student ID: 22465453  Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lab starts at 2pm."));
        service.add(new SmsNotification("0559876543", "A".repeat(200)));
        service.add(new SmsNotification("12345", "This should fail."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your assignment marks have been released today."));
        service.add(new PushNotification("tok_abc12345", "Lecture moved to JQB."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
