package org.example;


public class Booking {
    private final Activity activity;
    private User user;
    private Child child;
    private boolean isActive;

    public Booking(Activity activity, User user, Child child) {
        if (user.isResponsibleFor(child)){
            throw new IllegalArgumentException("Booking Failed: The child is not yet registered with your user.");
        }

        this.activity = activity;
        this.user = user;
        this.child = child;
        this.isActive = true;
    }

    public void cancelBooking(){
        this.isActive = false;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Child getChild() {
        return child;
    }

    public void setChild(Child child) {
        this.child = child;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String confirmationMessage() {
        return this.user.getName() + ", your booking for " +
                this.child.getName() + " is confirmed. Activity Details are: " + '\n' +
                this.activity.toString();
    }

    @Override
    public String toString() {
        return "Booking{" +
                "user=" + user + '\n' +
                ", child=" + child + '\n' +
                ", isActive=" + isActive +
                '}';
    }
}
