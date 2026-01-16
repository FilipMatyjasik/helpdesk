package com.homework.helpdesk.service;

import com.homework.helpdesk.model.Ticket;
import com.homework.helpdesk.storage.TicketStorage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class HelpDeskIntegrationTest {

    @Autowired
    private HelpDeskService service;

    @Autowired
    private TicketStorage storage;

    // Przed każdym testem czyścimy mapę, żeby testy nie wpływały na siebie
    @BeforeEach
    void cleanUp() {
        storage.clear();
    }

    @Test
    void shouldCreateAndProcessTicketFlow() {
        // 1. Tworzymy zgłoszenie
        Ticket ticket = service.createTicket("Internet nie działa", "Tytanowy Janusz");

        // Sprawdzamy czy dostało ID (powinno być 1, bo wyczyściliśmy bazę)
        Assertions.assertNotNull(ticket.getId());

        // 2. Przypisujemy pracownika
        service.assignEmployee(ticket.getId(), "Molibdenowy Mateusz");

        // 3. Pobieramy zgłoszenie z "bazy" i sprawdzamy czy dane się zgadzają
        Ticket fromDb = service.getTicket(ticket.getId());
        Assertions.assertEquals("Molibdenowy Mateusz", fromDb.getAssignee());
        Assertions.assertEquals("Internet nie działa", fromDb.getDescription());
    }
}
