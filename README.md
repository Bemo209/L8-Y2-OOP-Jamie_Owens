# L8-Y2-OOP-Jamie_Owens
OOP Help desk project

### **Overview**
This project is an IT help desk ticketing system in Java. It uses a sealed class hierarchy and interfaces with methods and java collections.

There are three ticket types used in this system so far, bug reports, feature requests and incident reports.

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

Ticket is a sealed abstract class that implements comparable and summarisable, and permits 3 subclasses: Bug report, feature request, and incident reports. each class has its own effortAdjustment method for the effortestimate method and Incident also overrides baseeffort.

Agent exists independantly to  any ticket and implements summarisable. Each ticket has one priority, status and an optional agent.

## Workflow diagram

```mermaid
stateDiagram-v2
    accTitle: Help desk ticket status workflow
    accDescr: A new ticket starts as OPEN. From OPEN it can move to IN_PROGRESS or DONE. From IN_PROGRESS it can move to BLOCKED, DONE, or back to OPEN. A BLOCKED ticket can return to IN_PROGRESS. A DONE ticket is final.

    [*] --> OPEN
    OPEN --> IN_PROGRESS : start work
    OPEN --> DONE : close immediately
    IN_PROGRESS --> BLOCKED : blocker found
    IN_PROGRESS --> DONE : resolve
    IN_PROGRESS --> OPEN : unassign
    BLOCKED --> IN_PROGRESS : unblock
    DONE --> [*]
```

A new ticket starts with an open status. an open ticket can move to being in progress when work starts or it can go directly to done if resolved immediately.

An in progress ticket can become blocked, move to done when completed or return to open if unassigned.

A blocked ticket can return to being in progress once unblocked, but cant skip directly to done without manual  verification.

A finished ticket is final and its status is locked.