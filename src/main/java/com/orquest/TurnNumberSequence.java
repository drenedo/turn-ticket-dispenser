package com.orquest;

public class TurnNumberSequence {

    private static TurnTicket last = new TurnTicket(-1);

    public synchronized TurnTicket getNextTurnNumber() {
        int turnNumber = last.getTurnNumber() + 1;
        last = new TurnTicket(turnNumber);
        return last;
    }
}
