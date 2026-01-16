package com.homework.helpdesk.service;

import com.homework.helpdesk.model.Ticket;
import com.homework.helpdesk.model.TicketStatus;
import com.homework.helpdesk.storage.TicketStorage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// Włącza biblioteke Mockito
@ExtendWith(MockitoExtension.class)
class HelpDeskServiceTest {

    // @Mock -> fałszywa baza danych robi to co się jej każe w teście
    @Mock
    private TicketStorage storage;

    // @InjectMocks -> wstrzykiwanie mocka
    @InjectMocks
    private HelpDeskService service; // Testowany serwis

    @Test
    void createTicket() {
        // 1. Przygotowanie danych (Given)
        Ticket savedTicket = new Ticket(1L, "Awaria", TicketStatus.NEW, "User", null);
        // Gdy serwis zapyta bazę o zapis, zwróć gotowy obiekt
        when(storage.save(any(Ticket.class))).thenReturn(savedTicket);
        // 2. Wykonanie akcji (When)
        Ticket result = service.createTicket("Awaria", "User");
        // 3. Sprawdzenie wyników (Then)
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1L, result.getId());
        Assertions.assertEquals(TicketStatus.NEW, result.getStatus());
        // Upewniamy się, że baza została użyta dokładnie raz
        verify(storage, Mockito.times(1)).save(any(Ticket.class));
    }

    @Test
    void changeStatus() {
        // 1. Przygotowanie
        Ticket existingTicket = new Ticket(1L, "Stare", TicketStatus.NEW, "User", null);
        // Symulujemy, że bilet o ID 1 istnieje w bazie
        when(storage.findById(1L)).thenReturn(Optional.of(existingTicket));
        // Symulujemy zapis (zwracamy to, co wpadło)
        when(storage.save(any(Ticket.class))).thenAnswer(invocation -> invocation.getArgument(0));
        // 2. Akcja
        Ticket result = service.changeStatus(1L, TicketStatus.DONE);
        // 3. Sprawdzenie
        Assertions.assertEquals(TicketStatus.DONE, result.getStatus());
        // Czy serwis najpierw pobrał, a potem zapisał?
        verify(storage, Mockito.times(1)).findById(1L);
        verify(storage, Mockito.times(1)).save(any(Ticket.class));
    }
}