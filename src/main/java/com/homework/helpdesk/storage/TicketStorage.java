package com.homework.helpdesk.storage;

import com.homework.helpdesk.model.Ticket;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class TicketStorage {
    // Baza - bo chce przechowywać zgłoszenia posortowane po id
    private final Map<Long, Ticket> ticketMap = new HashMap<>();

    //  Licznik - Zaczyna od 1, a nie jak konkuter od 0
    private Long nextId = 1L;

    public Ticket save(Ticket ticket) {
        if (ticket.getId() == null) {
            // Przypisanie numery + inkrementacja
            ticket.setId(nextId++);
        }
        ticketMap.put(ticket.getId(), ticket);
        return ticket;
    }

    public Optional<Ticket> findById(Long id) {
        return Optional.ofNullable(ticketMap.get(id));

    }

    public void clear() {
        ticketMap.clear();
        nextId = 1L; // Resetowanie licznika przy czyszczeniu
    }
}
