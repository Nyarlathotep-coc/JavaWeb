package com.job.model;

public class Resume {

    private int id;
    private String username;
    private int jobId;
    private String jobTitle;
    private String content;

    public Resume() {
    }

    public Resume(String username, int jobId, String content) {
        this.username = username;
        this.jobId = jobId;
        this.content = content;
    }

    public int getId() {
        return id;
    }
 
    public void setId(int id) {
        this.id = id;
    }
 
    public String getUsername() {
        return username;
    }
 
    public void setUsername(String username) {
        this.username = username;
    }
 
    public int getJobId() {
        return jobId;
    }
 
    public void setJobId(int jobId) {
        this.jobId = jobId;
    }
 
    public String getContent() {
        return content;
    }
 
    public void setContent(String content) {
        this.content = content;
    }

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}
}
