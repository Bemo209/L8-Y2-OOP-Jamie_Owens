package ica2.model;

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
}