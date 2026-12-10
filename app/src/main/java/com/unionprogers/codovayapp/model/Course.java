package com.unionprogers.codovayapp.model;

/**
 * Класс модель(POJO - Plain old java object): хранит поля модели - информацию о ней
 */
public class Course {
    private String directionTitle;
    private String courseTitle;
    private String description;
    private String duration;
    private double price;

    public Course(String directionTitle, String courseTitle, String description, String duration, double price) {
        this.directionTitle = directionTitle;
        this.courseTitle = courseTitle;
        this.description = description;
        this.duration = duration;
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public String getDirectionTitle() {
        return directionTitle;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public String getDuration() {
        return duration;
    }

    public double getPrice() {
        return price;
    }
}
