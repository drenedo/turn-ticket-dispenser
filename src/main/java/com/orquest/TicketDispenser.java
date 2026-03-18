package com.orquest;

public class TicketDispenser {

    private static TurnNumberSequence sequence = new TurnNumberSequence();

    public TurnTicket getTurnTicket() {
        return sequence.getNextTurnNumber();
    }
}
