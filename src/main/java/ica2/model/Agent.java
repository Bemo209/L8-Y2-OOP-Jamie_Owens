package ica2.model;

import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public class Agent implements Summarisable {

    private final String name;
    private final Set<String> skills;

    public Agent(String name, Set<String> skills) {
        if (name == null || name.isBlank())
        {
            throw new IllegalArgumentException("name: " + name);
        }
        if (skills == null)
        {
            throw new IllegalArgumentException("skills: null");
        }

        Set<String> normalized = new HashSet<>();
        for (String skill : skills)
        {
            if (skill == null || skill.isBlank())
            {
                throw new IllegalArgumentException("skills: " + skill);
            }
            normalized.add(skill.trim().toLowerCase(Locale.ROOT));
        }

        this.name = name.trim();
        this.skills = normalized;
    }

    public String getName()
    {
        return name;
    }

    public Set<String> getSkills()
    {
        return new HashSet<>(skills);
    }

    @Override
    public String summary() {
        return name + " (skills: " + skills + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Agent other)) {
            return false;
        }
        return Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Agent{name='" + name + "', skills=" + skills + "}";
    }

}