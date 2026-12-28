// Thaddeus Tagoe | 22487349 | Question 4
import java.util.Locale;

public class NotificationTest {
    private static void check(boolean passed, String label) {
        if (!passed) throw new AssertionError(label);
    }

    private static boolean close(double actual, double expected) {
        return Math.abs(actual - expected) < 0.000001;
    }

    public static void main(String[] args) {
        String phone = "0241234567";
        SmsNotification sms = new SmsNotification(phone, "Room 4 is open.");
        EmailNotification email = new EmailNotification("level200@example.org", "Check the lab timetable.");
        Notification push = new PushNotification("tok_12345678", "Your seat is ready.");
        SmsNotification badSms = new SmsNotification("12345", "This should not be billed.");
        EmailNotification badEmail = new EmailNotification("lab.team@campus", "Meeting notice.");
        PushNotification badPush = new PushNotification("tok_1234567", "Short token.");
        String longMessage = "The programming lab starts at nine. ".repeat(5).trim();
        SmsNotification longSms = new SmsNotification("0209876543", longMessage);

        check(sms.getRecipient().equals(phone) && sms.getMessage().equals("Room 4 is open."), "Getters");
        check(sms.isValidRecipient() && email.isValidRecipient() && push.isValidRecipient(), "Valid recipients");
        check(!badSms.isValidRecipient() && !badEmail.isValidRecipient() && !badPush.isValidRecipient(), "Invalid recipients");
        check(!new SmsNotification("1241234567", "x").isValidRecipient(), "SMS must start with 0");
        check(!new EmailNotification("campus.org", "x").isValidRecipient(), "Missing @");
        check(!new PushNotification("dev_12345678", "x").isValidRecipient(), "Wrong token prefix");
        check(!(push instanceof Schedulable), "Push cannot be scheduled");
        int[] lengths = {0, 160, 161, 320, 321};
        double[] costs = {0, 0.05, 0.10, 0.10, 0.15};
        for (int i = 0; i < lengths.length; i++) {
            SmsNotification sample = new SmsNotification(phone, "x".repeat(lengths[i]));
            check(close(sample.getCost(), costs[i]), "Cost at length " + lengths[i]);
        }
        String thirty = "x".repeat(30);
        check(new SmsNotification(phone, thirty).send().equals("SMS to " + phone + ": " + thirty + " | GHS 0.05"), "30 characters");
        check(new SmsNotification(phone, thirty + "y").send().equals("SMS to " + phone + ": " + thirty + "... | GHS 0.05"), "31 characters");
        check(longMessage.length() > 160 && close(longSms.getCost(), 0.10), "Long SMS");
        check(email.getCost() == 0 && push.getCost() == 0 && badSms.send().startsWith("Failed SMS"), "Free channels and failure");
        System.out.println("OK: recipient rules, 30/31 character previews and SMS billing boundaries");

        NotificationService service = new NotificationService();
        for (Notification notice : new Notification[] {sms, email, push, badSms, badEmail, badPush, longSms}) {
            service.add(notice);
        }
        double total = service.sendAll();
        check(close(total, 0.15), "Only valid notices count towards the total");
        System.out.printf(Locale.ROOT, "Total cost: GHS %.2f%n", total);
        System.out.println("Scheduling valid SMS and email:");
        service.scheduleAll("2027-01-12 09:00");
    }
}
