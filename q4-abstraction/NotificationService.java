// Thaddeus Tagoe | 22487349 | Question 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        if (notification == null) throw new IllegalArgumentException("Notification cannot be null.");
        notifications.add(notification);
    }

    public double sendAll() {
        double total = 0;
        for (Notification notice : notifications) {
            System.out.println(notice.send());
            if (notice.isValidRecipient()) total += notice.getCost();
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notice : notifications) {
            if (notice instanceof Schedulable item && notice.isValidRecipient()) {
                System.out.println(item.schedule(dateTime));
            }
        }
    }
}
