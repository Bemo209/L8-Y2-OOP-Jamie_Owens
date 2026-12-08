package ica2.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Ticket {

    private final int id;
    private final Priority priority;
    private Status status;
    private final LocalDate postTime;
    private final Set<String> tags;







    //constructor
    public Ticket(int id, Priority priority, Status status, LocalDate postingDate, Set<String> tags)
    {

        if (id <= 0)
        {
            throw new IllegalArgumentException("id: " + id);
        }

        if (this.priority == null)
        {
            throw new IllegalArgumentException("priority: null");
        }

        if (this.status == null)
        {
            throw new IllegalArgumentException("status: null");
        }

        if (postTime == null)
        {
            throw new IllegalArgumentException("postingDate: null");
        }

        if (this.tags == null)
        {
            throw new IllegalArgumentException("tags: null");
        }

        for (String tag : this.tags)
        {
            if (tag == null || tag.isBlank())
            {
                throw new IllegalArgumentException("tags: " + tag);
            }
        }

        this.id = id;
        this.priority = this.priority;
        this.status = this.status;
        this.postTime = postTime;
        this.tags = new HashSet<>(this.tags);
    }
    //getter
    public final int getId()
    {
        return id;
    }

    public Priority getPriority()
    {
        return priority;
    }

    public Status getStatus()
    {
        return status;
    }

    public LocalDate getPostingDate()
    {
        return postTime;
    }

    public Set<String> getTags()
    {
        return new HashSet<>(tags);
    }

    // Equality method overrides and returns if the compared objects aee equal (true/false)
    @Override
    public final boolean equals(Object obj)
    {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Ticket))
        {
            return false;
        }
        Ticket other = (Ticket) obj;

        return id == other.id;
    }

    @Override
    public final int hashCode()
    {
        return Objects.hash(id);
    }

    // toString
    @Override
    public String toString()
    {
        return "Ticket {" + "id=" + id + ", priority=" + priority + ", status=" + status + ", postingDate=" + postTime + ", tags=" + tags + '}';
    }

    public final int effortEstimate()
    {
        return baseEffort() + effortAdjustment();
    }

    protected int baseEffort() {
        return 1;
    }

    protected abstract double effortAdjustment();








}
