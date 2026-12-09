# ICA2 Progress Log

## Show and Tell 1

### Done
- Set up private GitHub repository L8-Y2-OOP-Jamie-Owens, added asifa Quoreshi as a collaborator, configured Maven with JUnit 5, and kept the three starter interfaces (HelpDesk, TicketFilter, DeskCommand) unchanged in ica2.api.
- Implemented Priority and Status enums, Summarisable and Escalatable interfaces, and Agent (with normalised skills and name-based equals/hashCode).
- Implemented sealed abstract Ticket with the effortEstimate() template method, defensive tag copying, constructor validation, Comparable<Ticket>, Optional<Agent> getAgent()`, and final ID-based equals/hashCode.
- Implemented final subclasses BugReport, FeatureRequest, and Incident, resolving the label() default method clash in BugReport and Incident.
- Wrote 12 passing JUnit 5 tests in TicketTest verifying validation, effort calculation, equality, natural ordering, Agent equality, escalation sorting, label() clash resolution, and summaryLine() width formatting (70% line coverage across ica2.model).
- Added initial Mermaid classDiagram, stateDiagram-v2, collection choice table, and design decisions to README.md.

### Next(will do)
- Implement my 4th ticket type (Ticket -> SecurityAudit -> InternalAudit and ExternalAudit) and add unit tests for all.
- Implement TicketFilter and at least three DeskCommand classes.
- Implement the Core HelpDesk methods (intake queue, ID lookup, filtering, undo/redo, workflow transitions, tagging, date search, triage, and escalation report).
- Build SeedData, Demo, and the remaining JUnit 5 test classes (InterfacesTest, ChangesTest, QuestionsTest) to reach >= 75% line coverage, and capture debugger screenshots for README.md.

### Stuck on
Nothing currently.

### Feedback received
(To be filled in after Show and Tell 1.)