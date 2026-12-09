package ica2.model;

import java.time.LocalDateTime;
import java.util.Set;

public final class BugReport extends Ticket implements Summarisable, Escalatable {

    private final int dangerRating;
    private int escalationLevel;

//primary constructor
    public BugReport(int dangerRating, int id, Priority priority, Status status, LocalDateTime postTime, Set<String> tags)
    {
        super(id, priority, status, postTime, tags);

        if (dangerRating < 1 || dangerRating > 10)
        {
            throw new IllegalArgumentException("dangerRating: " + dangerRating);
        }
        this.dangerRating = dangerRating;
        this.escalationLevel = 0;
    }

    //secondary constructor (with an agent)
    public BugReport(int dangerRating, int id, Priority priority, Status status, LocalDateTime postTime, Set<String> tags, Agent agent)
    {
        this(dangerRating, id, priority, status, postTime, tags);
        setAgent(agent);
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
        return super.label() + " | " + Escalatable.super.label();
    }

    @Override
    public String toString()
    {
        return "BugReport{" + super.toString() + ", dangerRating=" + dangerRating + ", escalationLevel=" + escalationLevel + "}";
    }
}