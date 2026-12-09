package ica2.model;

import java.time.LocalDateTime;
import java.util.Set;

public final class Incident extends Ticket implements Summarisable, Escalatable {

    private final int affectedUsers;
    private int escalationLevel;


    public Incident(int id, Priority priority, Status status, LocalDateTime postTime, Set<String> tags, int affectedUsers)
    {
        super(id, priority, status, postTime, tags);
        if (affectedUsers < 1)
        {
            throw new IllegalArgumentException("affectedUsers: " + affectedUsers);
        }
        this.affectedUsers = affectedUsers;
        this.escalationLevel = 0;
    }

    public int getAffectedUsers()
    {
        return affectedUsers;
    }

    @Override
    protected int baseEffort()
    {
        return super.baseEffort() + 2;
    }

    /** add 1 effort point per 50 affected users. **/
    @Override
    protected int effortAdjustment()
    {
        return affectedUsers / 50;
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
        return "Incident #" + getId() + " [affectedUsers=" + affectedUsers + ", " + getStatus() + "]";
    }

    @Override
    public String label()
    {
        return super.label() + " | " + Escalatable.super.label();
    }

    @Override
    public String toString()
    {
        return "Incident{" + super.toString() + ", affectedUsers=" + affectedUsers + ", escalationLevel=" + escalationLevel + "}";
    }
}