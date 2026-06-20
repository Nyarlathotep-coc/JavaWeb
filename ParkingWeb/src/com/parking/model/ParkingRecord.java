package com.parking.model;

import java.util.Date;

public class ParkingRecord {
    private int id;
    private String carNumber;
    private Date entryTime;
    private Date exitTime;
    private double fee;
    private String status; // 未出场 / 已出场
    private String carType; // 小车/SUV/大车
    private boolean isMember; // 是否会员

    // getter/setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCarNumber() { return carNumber; }
    public void setCarNumber(String carNumber) { this.carNumber = carNumber; }

    public Date getEntryTime() { return entryTime; }
    public void setEntryTime(Date entryTime) { this.entryTime = entryTime; }

    public Date getExitTime() { return exitTime; }
    public void setExitTime(Date exitTime) { this.exitTime = exitTime; }

    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCarType() { return carType; }
    public void setCarType(String carType) { this.carType = carType; }

    public boolean isMember() { return isMember; }
    public void setMember(boolean member) { isMember = member; }
}
