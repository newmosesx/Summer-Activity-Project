package org.example;

import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

        Activity archeryBeginner = new Activity(
                "Archery for Beginners",
                "Madrid",
                "Mon, Wed, Fri",
                "10am-12pm",
                50.50);

        System.out.println(archeryBeginner.getTitle());

        Activity swimmingInflatables = new Activity(
                "Inflatable Pool",
                "Barcelona",
                "Mon, Fri",
                "8am-3pm",
                8.32);

        System.out.println(swimmingInflatables);


        User user = new User("Newlife", "newmos@12.com");
        Child child = new Child("Diego", LocalDate.now(), "35232", "Perfectly Healthy");

        //user.addChild(child);

        Booking book = new Booking(archeryBeginner, user, child);

        System.out.println();
        System.out.println(user);
        System.out.println();
        System.out.println(child);
        System.out.println();
        System.out.println(book);
        System.out.println();
        System.out.println(book.confirmationMessage());
        System.out.println();

        MusicActivity music = new MusicActivity("Piano club", "Dundee", "Thur", "4-5pm", 18.00, "Piano", 2);
        System.out.println(music);
        System.out.println();

        ArrayList<Activity> activities = new ArrayList<>();
        activities.add(archeryBeginner);
        activities.add(swimmingInflatables);
        activities.add(music);

        for (Activity obj: activities){
            System.out.println(obj);
        }

        System.out.println();
        System.out.println(new Activity().matches(activities, music));
        System.out.println();
        System.out.println(new Activity().matches(-98.077));
        System.out.println();
        System.out.println(archeryBeginner.matches("Barcelona", -98.077));
    }
}
