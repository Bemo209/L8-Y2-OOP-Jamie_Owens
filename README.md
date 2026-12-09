# L8-Y2-OOP-Jamie_Owens
OOP Help desk project

Overview

Class Diagram
## Class diagram

```mermaid
classDiagram
    accTitle: Help desk model and API class diagram
    accDescr: Ticket is a sealed abstract class implementing Comparable and Summarisable, with three subclasses BugReport, FeatureRequest, and Incident. BugReport and Incident also implement Escalatable. Each ticket holds a priority, status, and optional agent.

    class Ticket {
        <<sealed abstract>>
        -int id
        -Priority priority
        -Status status
        -LocalDateTime postTime
        -Set~String~ tags
        -Agent agent
        +getId() int
        +getPriority() Priority
        +getStatus() Status
        +getPostTime() LocalDateTime
        +getTags() Set~String~
        +getAgent() Optional~Agent~
        +setAgent(Agent agent) void
        +effortEstimate() int
        #baseEffort() int
        #effortAdjustment() int*
        +compareTo(Ticket other) int
    }

    class BugReport {
        <<final>>
        -int dangerRating
        -int escalationLevel
        #effortAdjustment() int
        +escalationLevel() int
        +escalate() void
        +summary() String
        +label() String
    }

    class FeatureRequest {
        <<final>>
        -int votes
        #effortAdjustment() int
        +summary() String
    }

    class Incident {
        <<final>>
        -int affectedUsers
        -int escalationLevel
        #baseEffort() int
        #effortAdjustment() int
        +escalationLevel() int
        +escalate() void
        +summary() String
        +label() String
    }

    class Agent {
        -String name
        -Set~String~ skills
        +getName() String
        +getSkills() Set~String~
        +summary() String
    }

    class Summarisable {
        <<interface>>
        +summary() String*
        +summaryLine(int width) String
        +label() String
    }

    class Escalatable {
        <<interface>>
        +escalationLevel() int*
        +escalate() void*
        +needsManager() boolean
        +label() String
        +byEscalationDesc() Comparator~Escalatable~$
    }

    class Priority {
        <<enumeration>>
        LOW
        MEDIUM
        HIGH
        CRITICAL
    }

    class Status {
        <<enumeration>>
        OPEN
        IN_PROGRESS
        BLOCKED
        DONE
    }

    class HelpDesk {
        <<interface>>
        +canTransition(Status from, Status to) boolean
        +redo() boolean
    }

    class TicketFilter {
        <<interface>>
        +matches(Ticket ticket) boolean*
    }

    class DeskCommand {
        <<interface>>
        +execute() boolean*
        +undo() boolean*
    }

    Ticket <|-- BugReport
    Ticket <|-- FeatureRequest
    Ticket <|-- Incident

    Summarisable <|.. Ticket
    Summarisable <|.. Agent
    Summarisable <|.. BugReport
    Summarisable <|.. Incident

    Escalatable <|.. BugReport
    Escalatable <|.. Incident

    Ticket "*" o-- "0..1" Agent : agent
    Ticket --> Priority : priority
    Ticket --> Status : status
```

iopj
