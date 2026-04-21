package org.example;

import java.util.ArrayList;

public class Activity {

    private String title;
    private String location;
    private String dayRange;
    private String timeRange;
    private double pricePerWeek;

    // Constructor

    public Activity(
            String title,
            String location,
            String dayRange,
            String timeRange,
            double pricePerWeek
    ) {
        this.title = title;
        this.location = location;
        this.dayRange = dayRange;
        this.timeRange = timeRange;
        this.pricePerWeek = pricePerWeek;
    }

    public Activity(String title) {
        this.title = title;
    }

    public Activity(String title, String location) {
        this.title = title;
        this.location = location;
    }

    public Activity(
            String title,
            String location,
            String dayRange
    ) {
        this.title = title;
        this.location = location;
        this.dayRange = dayRange;
    }

    public Activity(
            String title,
            String location,
            String dayRange,
            String timeRange
    ) {
        this.title = title;
        this.location = location;
        this.dayRange = dayRange;
        this.timeRange = timeRange;
    }

    public Activity() {
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public String getDayRange() {
        return dayRange;
    }

    public String getTimeRange() {
        return timeRange;
    }

    public double getPricePerWeek() {
        return pricePerWeek;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDayRange(String dayRange) {
        this.dayRange = dayRange;
    }

    public void setTimeRange(String timeRange) {
        this.timeRange = timeRange;
    }

    public void setPricePerWeek(double pricePerWeek) {
        this.pricePerWeek = pricePerWeek;
    }

    public boolean matches(ArrayList<Activity> list, Activity obj){
        return list.contains(obj);
    }

    public boolean matches(double maxPrice){
        return this.pricePerWeek <= maxPrice;
    }

    public boolean matches(String searchLocation, double maxPrice){
        return this.location.contains(searchLocation) && this.pricePerWeek <= maxPrice;
    }

    @Override
    public String toString() {
        return "org.example.Activity{" +
                "title='" + title + '\n' +
                ", location='" + location + '\n' +
                ", dayRange='" + dayRange + '\n' +
                ", timeRange='" + timeRange + '\n' +
                ", pricePerWeek=" + pricePerWeek +
                '}';
    }
}
