# Sprint 2 Review and Retrospective

## 1. Sprint Goal

The main objective of Sprint 2 was to establish the core domain model of the Shared Living Platform, introduce persistent storage and extend the household task functionality.

Most of the planned technical work was completed. However, some acceptance criteria remain incomplete because they depend on authentication, authorization and the full flat membership workflow.

---

## 2. Completed work

During Sprint 2, the following work was carried out:

- Created the user, tenant, landlord, flat and room domain models.
- Established relationships between the main domain entities.
- Implemented persistent storage using JPA and H2.
- Extended household tasks with due dates, creators and flat relationships.
- Updated the REST API and introduced request and response DTOs.
- Added validation and HTTP error handling.
- Implemented unit, persistence and REST controller tests.
- Redesigned the web interface into a tenant dashboard.

The persistence and REST API changes were integrated through Pull Requests [#69](https://github.com/Luis-sanper/shared-living-platform/pull/69) and [#70](https://github.com/Luis-sanper/shared-living-platform/pull/70).

The automated REST controller tests and the updated interface are available through Pull Requests [#71](https://github.com/Luis-sanper/shared-living-platform/pull/71) and [#72](https://github.com/Luis-sanper/shared-living-platform/pull/72), pending final CI verification and integration.

---

## 3. Demonstrated increment

The application can now create and display household tasks associated with a creator and a flat using a temporary demo profile.

Tasks can include an optional due date and time, and their data remains stored after restarting the application.

The backend also rejects invalid task information, nonexistent flats and requests where the specified tenant does not belong to the selected flat.

The updated interface provides a clearer structure for the functionalities that will be introduced in future development.

---

## 4. Incomplete work

The following functionality remains incomplete:

- User registration and authentication.
- Complete flat membership and invitation workflow.
- Full authorization and task visibility rules.
- Task assignment and completion.
- Task editing and deletion.

Task assignment was originally included as a stretch goal. It was postponed to Sprint 3 to prioritize the stability of the main implementation.

---

## 5. Testing and Continuous Integration

Testing was carried out at different levels:

- Unit tests for business logic and domain relationships.
- Integration tests for database persistence.
- Six automated REST controller tests using MockMvc.
- Manual API and end-to-end testing.

Manual testing confirmed that tasks could be created with or without a due date, retrieved after restarting the application and rejected when invalid information was submitted.

All local tests were reported as successful. The REST API Pull Request #70 also passed the GitHub Actions CI workflow.

The CI workflows for Pull Requests #71 and #72 were still queued at the time of this review.

---

## 6. Review feedback

The main feedback from testing the application was that the interface is now much clearer, more modern and better organized than the previous version.

However, the application still feels limited because many of the expected functionalities are not available yet. Being able to create tasks but not edit, delete or mark them as completed makes the current task management system feel incomplete.

### Developer response

I agree with this feedback. During Sprint 2, most of the development effort was focused on the internal structure of the application, including the domain model, persistence and REST API.

Now that this foundation has been established, Sprint 3 should focus on completing the existing features and improving the practical usefulness of the application.

---

## 7. Product Backlog changes

Authentication, flat access and household task management will remain the main priorities for Sprint 3.

Task editing and deletion have been explicitly added to the Product Backlog following the review.

Task assignment remains a priority, while secondary features such as social activities, household storage and communication will be developed once the main household workflow is more complete.

---

## 8. Process problem

During REST API testing on 29 December 2026, circular references between household tasks and flats caused incorrect JSON responses.

Validation errors also initially produced HTTP 500 responses instead of appropriate HTTP error codes.

These problems were solved by introducing response DTOs and handling specific exceptions in the controller.

The corrections are included in [Pull Request #70](https://github.com/Luis-sanper/shared-living-platform/pull/70).

On 30 December 2026, delayed CI execution also prevented the immediate integration of the final tests and interface changes.

---

## 9. Sprint 1 improvement experiment

During the Sprint 1 retrospective, I decided to introduce incremental integration testing instead of waiting until several components had been implemented.

This improvement was applied during Sprint 2 by testing persistence, the REST API and the interface as the different layers were connected.

The approach helped identify serialization and error-handling problems before the final interface was completed.

The experiment was useful and should be maintained during Sprint 3.

---

## 10. Retrospective

### Practice to keep

Continue developing through small tasks, separate branches, Pull Requests and incremental testing.

### Main impediment

The technical complexity of connecting the domain entities, persistence and REST API required more time than initially expected, reducing the time available for end-user functionality.

### Improvement for Sprint 3

Focus on completing smaller end-to-end user stories instead of implementing several technical components before finishing a complete user workflow.

**Owner:** Luis Sánchez Pérez.

**Measurement:** Each selected story should have its acceptance criteria verified through relevant tests and a working demonstration before being moved to Done.

---

## 11. Current product status

The project now has a more developed technical foundation and a working household task management prototype with persistent storage.

The main uncertainty for Sprint 3 is how authentication, permissions, invitations and task assignment will be integrated into a complete user workflow.

The priority is now to transform the existing technical foundation into a more complete and useful product.
