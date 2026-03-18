package com.orquest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.Random;

import org.junit.jupiter.api.Test;

class TicketDispenserTest {

    @Test
    void should_return_the_first_value() {
        // given
        TicketDispenser dispenser = new TicketDispenser();
        TurnTicket previous = dispenser.getTurnTicket();

        // when
        TurnTicket ticket = dispenser.getTurnTicket();

        // then
        assertEquals(TurnTicketMother.of(previous.getTurnNumber() + 1), ticket);
    }

    @Test
    void should_return_consecutive_values() {
        // given
        TicketDispenser dispenser = new TicketDispenser();
        TurnTicket previous = dispenser.getTurnTicket();
        int end = new Random().nextInt(100);
        for (int i = 0; i < end; i++) {
            dispenser.getTurnTicket();
        }

        // when
        TurnTicket ticket = dispenser.getTurnTicket();

        // then
        assertEquals(TurnTicketMother.of(previous.getTurnNumber() + end + 1), ticket);
    }

    @Test
    void concurrent_access() {
        // given
        TicketDispenser dispenser1 = new TicketDispenser();
        TicketDispenser dispenser2 = new TicketDispenser();

        // when
        TurnTicket turnTicket1 = dispenser1.getTurnTicket();
        TurnTicket turnTicket2 = dispenser2.getTurnTicket();

        // then
        assertNotEquals(turnTicket1, turnTicket2);
    }

    @Test
    void concurrent_access_with_threads() {
        // given
        TicketRunnable run1 = new TicketRunnable();
        TicketRunnable run2 = new TicketRunnable();

        // when
        run1.run();
        run2.run();

        // then
        TurnTicket ticket1 = run1.getValue();
        TurnTicket ticket2 = run2.getValue();
        assertNotEquals(ticket1, ticket2);
    }

    public class TicketRunnable implements Runnable {
        private volatile TurnTicket ticket;

        @Override
        public void run() {
            ticket = new TicketDispenser().getTurnTicket();
        }

        public TurnTicket getValue() {
            return ticket;
        }
    }
}
