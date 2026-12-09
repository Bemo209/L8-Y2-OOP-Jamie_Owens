package ica2.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public sealed abstract class Ticket implements Comparable<Ticket>, Summarisable
        permits BugReport, FeatureRequest, Incident {

    private final int id;
    private final Priority priority;
    private Status status;
    private LocalDateTime postTime;
    private final Set<String> tags;
    private Agent agent;

    //constructor
    protected Ticket(int id, Priority priority, Status status, LocalDateTime postTime, Set<String> tags)
    {

        if (id <= 0)
        {
            throw new IllegalArgumentException("id: " + id);
        }

        if (priority == null)
        {
            throw new IllegalArgumentException("priority: null");
        }

        if (status == null)
        {
            throw new IllegalArgumentException("status: null");
        }

        if (postTime == null)
        {
            throw new IllegalArgumentException("postTime: null");
        }

        if (tags == null)
        {
            throw new IllegalArgumentException("tags: null");
        }

        for (String tag : tags)
        {
            if (tag == null || tag.isBlank())
            {
                throw new IllegalArgumentException("tags: " + tag);
            }
        }

        this.id = id;
        this.priority = priority;
        this.status = status;
        this.postTime = postTime;
        this.tags = new HashSet<>(tags);
        this.agent = null;
    }

    //getters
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

    public void setStatus(Status status)
    {
        if (status == null)
        {
            throw new IllegalArgumentException("status: null");
        }
        this.status = status;
    }

    public LocalDateTime getPostTime()
    {
        return postTime;
    }

    public Set<String> getTags()
    {
        return new HashSet<>(tags);
    }

    public Optional<Agent> getAgent()
    {
        return Optional.ofNullable(agent);
    }

    public void setAgent(Agent agent)
    {
        this.agent = agent;
    }

    protected int baseEffort()
    {
        return 1;
    }

    protected abstract int effortAdjustment();

    //compares tickets
    @Override
    public int compareTo(Ticket other) {
        if (other == null)
        {
            throw new IllegalArgumentException("other: null");
        }
        int byTime = this.postTime.compareTo(other.postTime);
        if (byTime != 0)
        {
            return byTime;
        }
        return Integer.compare(this.id, other.id);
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


}
