package com.homework.helpdesk.model;

public class Ticket {

    private Long id;
    private String description;
    private TicketStatus status;
    private String reporter; // Zgłaszający
    private String assignee; // Pracownik przypisany do zadania

    // Pusty Konstruktor idk???
    public Ticket() {

    }

    // Konstruktor
    public Ticket(Long id, String description, TicketStatus status, String reporter, String assignee) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.reporter = reporter;
        this.assignee = assignee;
    }
    // Gettery i settery

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public String getReporter() {
        return reporter;
    }

    public void setReporter(String reporter) {
        this.reporter = reporter;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }
}