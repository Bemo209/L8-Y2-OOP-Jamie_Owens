package ica2.model;

import java.time.LocalDateTime;
import java.util.OptionalInt;
import java.util.Set;

public final class FeatureRequest extends Ticket {

    private final int votes;
    private final Integer sourceIncidentId;

    public FeatureRequest(int id, Priority priority, Status status, LocalDateTime postTime, Set<String> tags, int votes)
    {
        this(id, priority, status, postTime, tags, votes, null);
    }

    /**
     * Creates a feature request, optionally linked as a follow-up to a finished incident.
     */
    public FeatureRequest(int id, Priority priority, Status status, LocalDateTime postTime, Set<String> tags, int votes, Integer sourceIncidentId)
    {
        super(id, priority, status, postTime, tags);
        if (votes < 0)
        {
            throw new IllegalArgumentException("votes: " + votes);
        }
        if (sourceIncidentId != null && sourceIncidentId <= 0)
        {
            throw new IllegalArgumentException("sourceIncidentId: " + sourceIncidentId);
        }
        this.votes = votes;
        this.sourceIncidentId = sourceIncidentId;
    }

    public int getVotes() {
        return votes;
    }

    public OptionalInt getSourceIncidentId()
    {
        return sourceIncidentId == null ? OptionalInt.empty() : OptionalInt.of(sourceIncidentId);
    }

    @Override
    protected int effortAdjustment()
    {
        return votes / 10;
    }

    @Override
    public String summary()
    {
        return "FeatureRequest #" + getId() + " [votes=" + votes + ", " + getStatus() + "]";
    }

    @Override
    public String toString()
    {
        return "FeatureRequest{" + super.toString() + ", votes=" + votes + ", sourceIncidentId=" + (sourceIncidentId == null ? "none" : sourceIncidentId) + "}";
    }
}