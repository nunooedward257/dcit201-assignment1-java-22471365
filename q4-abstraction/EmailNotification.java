
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 4 - Abstraction
 */

public class EmailNotification extends Notification
        implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        int atPosition = getRecipient().indexOf('@');

        return atPosition > 0
                && getRecipient().indexOf('.', atPosition + 1) > atPosition + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient()
                + " scheduled for " + dateTime;
    }
}
