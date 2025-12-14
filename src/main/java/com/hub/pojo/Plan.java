package com.hub.pojo;
public class Plan {
    private Long id;
    private Long trainerId;
    private String title;
    private String description;
    private double price;
    private int durationDays;

    public Plan() {}

    public Plan(Long id, Long trainerId, String title, String description, double price, int durationDays) {
        this.id = id;
        this.trainerId = trainerId;
        this.title = title;
        this.description = description;
        this.price = price;
        this.durationDays = durationDays;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTrainerId() { return trainerId; }
    public void setTrainerId(Long trainerId) { this.trainerId = trainerId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }

    @Override
    public String toString() {
        return "Plan{id=" + id + ", trainerId=" + trainerId + ", title='" + title + "', price=" + price + ", durationDays=" + durationDays + "}";
    }
}