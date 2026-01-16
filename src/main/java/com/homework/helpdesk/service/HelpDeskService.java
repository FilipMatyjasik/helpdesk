package com.homework.helpdesk.service;

import com.homework.helpdesk.model.Ticket;
import com.homework.helpdesk.model.TicketStatus;
import com.homework.helpdesk.storage.TicketStorage;
import org.springframework.stereotype.Service;

@Service
class HelpDeskService {

    private final TicketStorage storage;

    // Wstrzykiwanie zależności przez konstruktor
    public HelpDeskService(TicketStorage storage) {
        this.storage = storage;
    }

    public Ticket createTicket(String description, String reporter) {
        Ticket ticket = new Ticket();
        ticket.setDescription(description);
        ticket.setReporter(reporter);
        ticket.setStatus(TicketStatus.NEW); // Domyślny status
        return storage.save(ticket);
    }

    public Ticket getTicket(Long id) {
        return storage.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono zgłoszenia o ID: " + id));
    }

    public Ticket changeStatus(Long id, TicketStatus newStatus) {
        Ticket ticket = getTicket(id);
        ticket.setStatus(newStatus);
        return storage.save(ticket);
    }
    public Ticket assignEmployee(Long id, String employeeName) {
        Ticket ticket = getTicket(id);
        ticket.setAssignee(employeeName);
        return storage.save(ticket);
    }
}
