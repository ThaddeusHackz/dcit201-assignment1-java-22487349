// Thaddeus Tagoe | 22487349 | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "SMS"; }

    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        return phone != null && phone.matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        return 0.05 * Math.ceil(getMessage().length() / 160.0);
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS for " + getRecipient() + " at " + dateTime;
    }
}
