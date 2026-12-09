package ica2.model;

import java.time.LocalDateTime;
import java.util.Set;

public final class BugReport extends Ticket implements Escalatable {

    private final int dangerRating;
    private int escalationLevel;


    public BugReport(int dangerRating, int id, Priority priority, Status status, LocalDateTime postingDate, Set<String> tags, Agent agent
    )

    {
        super(id, priority, status, postingDate, tags, agent);

        if (dangerRating < 1 || dangerRating > 10)
        {
            throw new IllegalArgumentException("dangerRating: " + dangerRating);
        }
        this.dangerRating = dangerRating;
        this.escalationLevel = 0;
    }

    //constructor
    public BugReport(int dangerRating, int id, Priority priority, Status status, LocalDateTime postingDate, Set<String> tags)
    {
        this(dangerRating, id, priority, status, postingDate, tags, null);
    }

    public int getDangerRating()
    {
        return dangerRating;
    }

    @Override
    protected int effortAdjustment()
    {
        return (baseEffort() * dangerRating) / 5;
    }

    @Override
    public int escalationLevel()
    {
        return escalationLevel;
    }

    @Override
    public void escalate()
    {
        escalationLevel++;
    }

    @Override
    public String summary()
    {
        return "BugReport #" + getId() + " [danger=" + dangerRating + ", " + getStatus() + "]";
    }

    @Override
    public String label()
    {
        return Summarisable.super.label() + " | " + Escalatable.super.label();
    }

    @Override
    public String toString()
    {
        return "BugReport{" + super.toString() + ", dangerRating=" + dangerRating + ", escalationLevel=" + escalationLevel + "}";
    }
}