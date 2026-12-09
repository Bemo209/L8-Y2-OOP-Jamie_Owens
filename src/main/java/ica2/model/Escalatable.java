package ica2.model;

import java.util.Comparator;

public interface Escalatable {

    int escalationLevel();

    void escalate();

    default boolean needsManager()
    {
        return escalationLevel() >= 2;
    }

    default String label()
    {
        return "Escalation L" + escalationLevel();
    }

    static Comparator<Escalatable> byEscalationDesc() {
        return Comparator.comparingInt(Escalatable::escalationLevel).reversed();
    }

}