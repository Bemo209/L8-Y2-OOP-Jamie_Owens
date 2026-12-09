package ica2.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TicketTest {

    //hardcoded base time
    private static final LocalDateTime BASE_TIME = LocalDateTime.of(2026, 12, 3, 14, 0);

    @Test
    void constructor_blankTagInSet_throwsIllegalArgumentException()
    {
        // Arrange
        Set<String> invalidTags = Set.of("backend", "   ");

        // Act
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Incident(101, Priority.HIGH, Status.OPEN, BASE_TIME, invalidTags, 25)
        );

        // Assert
        assertTrue(ex.getMessage().contains("tags"));
    }

    @Test
    void constructor_negativeVotesOnFeatureRequest_throwsIllegalArgumentException()
    {
        // Arrange
        int negativeVotes = -3;

        // Act
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new FeatureRequest(102, Priority.LOW, Status.OPEN, BASE_TIME, Set.of("ui"), negativeVotes)
        );

        // Assert
        assertTrue(ex.getMessage().contains("votes"));
    }

    @Test
    void constructor_zeroAffectedUsersOnIncident_throwsIllegalArgumentException()
    {
        // Arrange
        int invalidUsers = 0;

        // Act
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Incident(103, Priority.CRITICAL, Status.OPEN, BASE_TIME, Set.of("auth"), invalidUsers)
        );

        // Assert
        assertTrue(ex.getMessage().contains("affectedUsers"));
    }

    @Test
    void effortEstimate_givenTicketSubclasses_returnsExpectedEffort()
    {
        // Arrange
        Ticket bug = new BugReport(4, 201, Priority.HIGH, Status.OPEN, BASE_TIME, Set.of("ui"));
        Ticket feature = new FeatureRequest(202, Priority.LOW, Status.OPEN, BASE_TIME, Set.of("dark-mode"), 25);
        Ticket incident = new Incident(203, Priority.CRITICAL, Status.OPEN, BASE_TIME, Set.of("auth"), 150);

        // Act & Assert
        assertAll(
                () -> assertEquals(5, bug.effortEstimate()),
                () -> assertEquals(3, feature.effortEstimate()),
                () -> assertEquals(6, incident.effortEstimate())
        );
    }

    @Test
    void equals_differentTicketSubclassesWithSameId_returnsTrue()
    {
        // Arrange
        Ticket bug = new BugReport(3, 301, Priority.HIGH, Status.OPEN, BASE_TIME, Set.of("api"));
        Ticket feature = new FeatureRequest(301, Priority.LOW, Status.OPEN, BASE_TIME.plusHours(1), Set.of("ui"), 10);

        // Act & Assert
        assertEquals(bug, feature);
        assertEquals(bug.hashCode(), feature.hashCode());
    }

    @Test
    void equals_sameTicketSubclassWithDifferentIds_returnsFalse()
    {
        // Arrange
        Ticket first = new Incident(302, Priority.HIGH, Status.OPEN, BASE_TIME, Set.of("network"), 40);
        Ticket second = new Incident(303, Priority.HIGH, Status.OPEN, BASE_TIME, Set.of("network"), 40);

        // Act & Assert
        assertNotEquals(first, second);
    }

    @Test
    void compareTo_identicalPostTime_breaksTieUsingAscendingId()
    {
        // Arrange
        Ticket higherId = new BugReport(2, 50, Priority.LOW, Status.OPEN, BASE_TIME, Set.of("css"));
        Ticket lowerId = new BugReport(9, 12, Priority.CRITICAL, Status.OPEN, BASE_TIME, Set.of("sql"));

        // Act
        int result = lowerId.compareTo(higherId);

        // Assert
        assertTrue(result < 0);
    }

    @Test
    void agentEquals_sameNameWithDifferentSkills_returnsTrue()
    {
        // Arrange
        Agent beforeTraining = new Agent("Cian", Set.of("java"));
        Agent afterTraining = new Agent("Cian", Set.of("java", "docker", "security"));

        // Act & Assert
        assertEquals(beforeTraining, afterTraining);
        assertEquals(beforeTraining.hashCode(), afterTraining.hashCode());
    }

    @Test
    void byEscalationDesc_multipleEscalatableTickets_sortsHighestLevelFirst()
    {
        // Arrange
        BugReport levelOneBug = new BugReport(6, 401, Priority.HIGH, Status.OPEN, BASE_TIME, Set.of("crash"));
        levelOneBug.escalate();

        Incident levelThreeIncident = new Incident(402, Priority.CRITICAL, Status.OPEN, BASE_TIME, Set.of("outage"), 300);
        levelThreeIncident.escalate();
        levelThreeIncident.escalate();
        levelThreeIncident.escalate();

        BugReport levelZeroBug = new BugReport(2, 403, Priority.MEDIUM, Status.OPEN, BASE_TIME, Set.of("layout"));

        List<Escalatable> escalatables = new ArrayList<>(List.of(levelOneBug, levelZeroBug, levelThreeIncident));

        // Act
        escalatables.sort(Escalatable.byEscalationDesc());

        // Assert
        assertEquals(List.of(levelThreeIncident, levelOneBug, levelZeroBug), escalatables);
    }

    @Test
    void toString_leafSubclasses_includesSuperTicketFieldsAndSubclassDetails()
    {
        // Arrange
        Ticket incident = new Incident(601, Priority.HIGH, Status.IN_PROGRESS, BASE_TIME, Set.of("login"), 120);

        // Act
        String output = incident.toString();

        // Assert
        assertAll(
                () -> assertTrue(output.contains("Incident")),
                () -> assertTrue(output.contains("id=601")),
                () -> assertTrue(output.contains("affectedUsers=120"))
        );
    }

    @Test
    void label_bugReportAndIncident_combinesSummarisableAndEscalatableLabels()
    {
        // Arrange
        BugReport bug = new BugReport(5, 701, Priority.HIGH, Status.OPEN, BASE_TIME, Set.of("db"));
        Incident incident = new Incident(702, Priority.CRITICAL, Status.OPEN, BASE_TIME, Set.of("outage"), 200);
        incident.escalate();

        // Act
        String bugLabel = bug.label();
        String incidentLabel = incident.label();

        // Assert
        assertAll(
                () -> assertTrue(bugLabel.contains(bug.summary())),
                () -> assertTrue(bugLabel.contains("Escalation L0")),
                () -> assertTrue(incidentLabel.contains(incident.summary())),
                () -> assertTrue(incidentLabel.contains("Escalation L1"))
        );
    }

    @Test
    void summaryLine_ticketAndAgent_padsAndPreservesExactWidth()
    {
        // Arrange
        Ticket ticket = new FeatureRequest(703, Priority.LOW, Status.OPEN, BASE_TIME, Set.of("ux"), 4);
        Agent agent = new Agent("Aoife", Set.of("Login ", "DB"));
        int exactTicketWidth = ticket.summary().length();

        // Act
        String paddedAgent = agent.summaryLine(40);
        String exactTicketLine = ticket.summaryLine(exactTicketWidth);
        String paddedTicketLine = ticket.summaryLine(exactTicketWidth + 5);

        // Assert
        assertAll(
                () -> assertEquals(40, paddedAgent.length()),
                () -> assertTrue(paddedAgent.startsWith("Aoife")),
                () -> assertEquals(ticket.summary(), exactTicketLine),
                () -> assertEquals(exactTicketWidth + 5, paddedTicketLine.length()),
                () -> assertTrue(paddedTicketLine.startsWith(ticket.summary()))
        );
    }
}