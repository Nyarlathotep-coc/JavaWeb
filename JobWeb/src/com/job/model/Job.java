package com.job.model;

public class Job {

    private int id;
    private String title;
    private String company;
    private String salary;
    private String description;

    public Job() {
    }

    public Job(String title, String company, String salary, String description) {
        this.title = title;
        this.company = company;
        this.salary = salary;
        this.description = description;
    }

    public int getId() {
        return id;
    }
 
    public void setId(int id) {
        this.id = id;
    }
 
    public String getTitle() {
        return title;
    }
 
    public void setTitle(String title) {
        this.title = title;
    }
 
    public String getCompany() {
        return company;
    }
 
    public void setCompany(String company) {
        this.company = company;
    }
 
    public String getSalary() {
        return salary;
    }
 
    public void setSalary(String salary) {
        this.salary = salary;
    }
 
    public String getDescription() {
        return description;
    }
 
    public void setDescription(String description) {
        this.description = description;
    }
}
