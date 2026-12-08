package ica2.model;

import java.time.LocalDate;
import java.util.Set;

public final class BugReport extends Ticket {
    private final int dangerRating;

    public BugReport(int dangerRating,int id, Priority priority, Status status, LocalDate postingDate, Set<String> tags)
    {
        this.dangerRating = dangerRating;
        super(id, priority, status, postingDate, tags);
        if (dangerRating < 1 || dangerRating > 10)
        {
            throw new IllegalArgumentException("Severity score must be between 1 and 10: " + dangerRating);
        }

    }

    public int getDangerRating() {
        return dangerRating;
    }

    @Override
    protected double effortAdjustment() {
        /** Higher danger rating increases the base effort **/
        return baseEffort() * (dangerRating * 0.1);
    }
}