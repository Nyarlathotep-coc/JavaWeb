package com.ticket.model;

public class Event {
    private int id;
    private String name;
    private String eventDate; // 用 String 简化日期处理，和 JSP 输入类型 date 兼容
    private String location;
    private double price;
    private String description;

    public Event() {}

    public Event(int id, String name, String eventDate, String location, double price, String description) {
        this.id = id;
        this.name = name;
        this.eventDate = eventDate;
        this.location = location;
        this.price = price;
        this.description = description;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEventDate() { return eventDate; }
    public void setEventDate(String eventDate) { this.eventDate = eventDate; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
