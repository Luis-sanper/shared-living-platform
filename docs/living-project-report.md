# Shared Living Platform - Living Project Report

## 1. Project Overview

**Shared Living Platform** is a semester project developed for the Software Development Methodologies course.

The project is being developed individually.

Its main goal is to help people living in shared accommodation organize household responsibilities, manage shared information, communicate with the landlord, report maintenance issues, and participate in social activities.

The main users are:

- Tenants living in shared flats.
- Students and international students.
- Landlords or property managers with limited access.

The project repository is available at:

https://github.com/Luis-sanper/shared-living-platform

This report is a living document and will be updated during the following development sprints.

---

## 2. Initial Project Definition

During Sprint 0, the original project idea was refined into a more realistic scope for an individual semester project.

The system currently focuses on:

- Flat and room management.
- Tenant invitations and room assignment.
- Household tasks.
- Shared and private household storage.
- Maintenance issues.
- Communication between tenants and landlords.
- Public social activities.

Some functionality was intentionally kept out of scope for the first version, including real-time chat, payments, real-time maps, AI recommendations, and advanced social-network features.

More detailed information can be found in:

- [README](../README.md)
- [Features by role](features-by-role.md)
- [Project assumptions](assumptions.md)
- [Project glossary](glossary.md)

---

## 3. Requirements and Backlog

The initial product backlog was divided into high, medium, and low priority items.

High-priority functionality mainly covers the core flat workflow, including authentication, flat and room management, invitations, household tasks, and maintenance issues.

Medium-priority functionality includes storage, task reminders, photo evidence, and tenant-landlord communication.

Low-priority functionality focuses mainly on social activities and location filtering.

Detailed requirements were also defined through acceptance criteria.

These documents are available at:

- [Initial Product Backlog](backlog/Initial-product-backlog.md)
- [Acceptance Criteria](backlog/acceptance-criteria.md)
- [Measurable Quality Scenarios](measurable-quality-scenario.md)

The quality scenarios currently focus mainly on performance, security, and privacy.

---

## 4. Development Approach

The project follows a **Scrumban** approach.

This method was selected because Scrum provides broader sprint goals while Kanban makes it easier to divide the work into small tasks and visualize their progress.

The basic workflow is:

**Todo → In Progress → Done**

Whenever possible, only one task should be in progress at a time.

The project also uses a Definition of Done to determine when work can be considered completed.

Relevant documents:

- [Scrumban Rationale](Scrumban%20Rationale.md)
- [Development Workflow](Development-workflow.md)
- [Individual Project Agreement](inidividual-proyect-agreement.md)
- [Definition of Done](definition-of-done.md)

---

## 5. Initial Architecture

The initial architecture separates the system into several basic layers:

**User → Authentication / Role → Tenant or Landlord UI → REST API → Business Logic → Database**

Tenant and landlord interfaces will provide different functionality while using the same backend.

The REST API will connect the user interfaces with the backend logic, while the business logic will handle system rules, permissions, and validation.

The complete architecture sketch is available at:

[Initial Architecture](architecture.md)

---

## 6. Sprint 0 Technical Setup

During Sprint 0, the first technical foundation of the application was created.

The backend currently uses:

- Java 21.
- Spring Boot.
- Maven.
- Spring Boot Test / JUnit.
- GitHub Actions.

A basic Spring Boot application was created together with a test that verifies that the application context can start correctly.

Continuous Integration was also configured using GitHub Actions.

The CI workflow automatically creates a clean Ubuntu environment, configures Java 21, and executes the backend tests whenever relevant backend or workflow changes are pushed.

The first complete CI execution failed because the Maven Wrapper did not have execution permission in the Linux environment. The workflow was corrected by adding execution permission before running the tests.

After this correction, the CI workflow completed successfully.

Project setup instructions are available at:

[Project Setup Instructions](project-setup-instructions.md)

---

## 7. Git and Pull Request Workflow

Branches and Pull Requests were introduced during Sprint 0.

The first Pull Request was used to test the workflow while adding the Work In Progress rule to the individual project agreement.

**Pull Request #18:**  
https://github.com/Luis-sanper/shared-living-platform/pull/18

A second Pull Request was used to introduce the Spring Boot backend, automated test, and CI workflow.

**Pull Request #19:**  
https://github.com/Luis-sanper/shared-living-platform/pull/19

This established the basic development process that will be used during implementation:

**Branch → implementation → commit → Pull Request → test/CI → merge**

---

## 8. Sprint 0 Review and Retrospective

Sprint 0 was mainly focused on preparing the project before implementation.

The most important results were:

- Refining the original project idea.
- Defining users, roles, scope, assumptions, and risks.
- Creating and prioritizing the product backlog.
- Defining detailed acceptance criteria.
- Selecting Scrumban.
- Defining the workflow and Definition of Done.
- Creating the initial architecture.
- Preparing the Spring Boot backend.
- Adding automated testing and CI.
- Introducing branches and Pull Requests.

One of the main lessons from Sprint 0 was that changing a requirement often affects several related documents, so keeping the documentation consistent requires additional attention.

The initial Git workflow was also less structured, since some early changes were committed directly to `main`. During the sprint, branches and Pull Requests became the preferred workflow.

The CI setup also showed the importance of testing changes in an independent environment instead of relying only on local execution.

The complete review and retrospective is available at:

[Sprint 0 Review and Retrospective](Sprint0-review-retrospective.md)

---

## 9. Current Status and Next Sprint

Sprint 0 is now considered complete.

The project has:

- A defined scope.
- A prioritized backlog.
- Detailed acceptance criteria.
- Quality scenarios.
- A development methodology and workflow.
- An initial architecture.
- A Spring Boot backend skeleton.
- A basic automated test.
- Working Continuous Integration.
- A branch and Pull Request workflow.

Sprint 1 will move from project preparation into implementation.

Development will begin with high-priority functionality, using the acceptance criteria and documentation created during Sprint 0 as a reference.

---

## 10. Sprint 1 Implementation

Sprint 1 focused on creating the first working vertical slice of the Shared Living Platform.

The Sprint Goal was to allow household tasks to be created and viewed through a simple user interface connected to the backend.

During the sprint, the following technical elements were implemented:

- Spring Web support was added to the backend.
- A basic household task domain model was created.
- Basic task business logic was implemented.
- Temporary in-memory storage was added.
- REST endpoints were created for creating and retrieving tasks.
- Automated tests were added for the task service.
- A simple web interface was created.
- The interface was connected to the REST API.

The resulting flow is:

**Web interface → REST API → business logic → temporary storage → REST API → web interface**

The implementation was reviewed through Pull Request #47 and successfully passed the existing GitHub Actions Continuous Integration workflow before being merged into `main`.

The current implementation represents only the first part of the household task functionality. The complete Product Backlog item is not yet finished because several acceptance criteria still depend on future functionality such as users, flats, permissions, due dates and task visibility.

A more detailed Sprint 1 review and retrospective is available at:

[Sprint 1 Review and Retrospective](Sprint1-review-and-retrospective.md)

---

## 11. Current Status and Next Sprint

At the end of Sprint 1, the project now has both the technical foundation created during Sprint 0 and its first working product functionality.

The application can currently create basic household tasks using a web interface, send them to the backend, store them temporarily and retrieve them for display.

The project is still in an early implementation stage. The next sprints will progressively extend the existing architecture instead of creating a new structure from scratch.

Future development will focus on completing more of the high-priority backlog, including:

- More complete household task functionality.
- Users and roles.
- Flat membership and permissions.
- Task assignment and completion.
- Persistent storage.

The updated Product Backlog and the lessons from Sprint 1 will be used to plan Sprint 2.

---

## 12. Sprint 2 Implementation

Sprint 2 focused on extending the initial vertical slice developed during Sprint 1 and establishing the main technical foundation of the application.

The main developments were:

- Creation of the user, tenant, landlord, flat and room domain models.
- Introduction of relationships between the domain entities.
- Implementation of persistent storage using JPA and H2.
- Extension of household tasks with due dates, creators and flat relationships.
- Extension of the REST API and introduction of DTOs.
- Implementation of validation and HTTP error handling.
- Addition of unit, persistence and REST controller tests.
- Redesign of the web interface into a tenant dashboard.

The current implementation follows this flow:

**Web interface → REST API → Business logic → JPA repositories → Database**

A temporary demo profile is currently used to demonstrate the household task functionality until real authentication is implemented.

---

## 13. Domain and Architecture Evolution

During Sprint 2, the domain model was refined to separate user accounts from tenant and landlord profiles.

Composition was selected instead of inheritance because a single user could potentially have both profiles. This approach separates account information from role-specific responsibilities and provides greater flexibility for future development.

Services were introduced to coordinate operations involving multiple domain entities.

Persistent storage was introduced to replace the temporary in-memory approach used during Sprint 1. JPA and H2 were selected because they provide a relatively simple persistence solution appropriate for the current project scale.

The REST API was also extended using DTOs to separate internal domain entities from the information exchanged with the client.

---

## 14. Sprint 2 Review and Lessons Learned

Sprint 2 showed the importance of testing the communication between different application layers incrementally.

Problems involving JSON serialization and HTTP error handling were identified through manual API testing and corrected before the final interface was completed.

The increment was tested through automated tests and manual end-to-end testing.

The application now has a more developed technical foundation and persistent household task creation. However, the complete task management workflow and authentication system remain unfinished.

The full review, feedback, backlog changes and retrospective are available in:

[Sprint 2 Review and Retrospective](Sprint%202%20Review%20and%20Retrospective.md)

---

## 15. Current Status and Next Sprint

The main priority for Sprint 3 will be to improve the practical functionality of the application by building on the existing domain model and architecture.

Future development will prioritize:

- User registration, authentication and profile selection.
- Flat membership and invitations.
- Task assignment, editing, deletion and completion.
- User authorization and task visibility.

Secondary features will remain in the Product Backlog and will be considered according to the available development time.

The objective is to complete smaller end-to-end user stories and verify their acceptance criteria before considering them finished.

