package com.ticket.model;

public class Order {
    private int id;
    private int userId;
    private int ticketId;
    private int eventId;
    private int amount;
    private double totalPrice;
    private String orderDate; // 简化处理成 String

    public Order() {}

    public Order(int id, int userId, int ticketId, int eventId, int amount, double totalPrice, String orderDate) {
        this.id = id;
        this.userId = userId;
        this.ticketId = ticketId;
        this.eventId = eventId;
        this.amount = amount;
        this.totalPrice = totalPrice;
        this.orderDate = orderDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }

    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getOrderDate() { return orderDate; }
    public void setOrderDate(String orderDate) { this.orderDate = orderDate; }
}
