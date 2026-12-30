# Sprint 2 Acceptance Criteria

This checklist contains the acceptance criteria selected for Sprint 2.
It will be updated as the corresponding behaviour is implemented and verified.

## Selected Product Backlog acceptance criteria

### Create household tasks

- [ ] An authorized tenant can create a household task inside their flat.
- [x] A household task can include a due date and time.
- [x] A household task must include at least a title and a description.
- [x] A created task is stored by the system and belongs to the flat where it was created.
- [ ] A user cannot create a household task for a flat they do not belong to or manage.

### Join and belong to a flat

- [ ] A tenant can belong to only one flat at a time.

## Sprint 2 domain foundation

- [x] The system represents users with an assigned role.
- [x] The system represents shared flats.
- [x] A user can be associated with a flat.
- [x] A flat can contain multiple users.
- [x] User-flat relationships are stored persistently.
- [x] Household tasks are stored persistently.
- [x] A household task is associated with its creator.
- [x] A household task is associated with the flat where it was created.

## Stretch goal — task assignment

- [ ] A household task can be assigned only after it has been created.
- [ ] A tenant can assign a task to themselves or to another tenant belonging to the same flat.
- [ ] A task cannot be assigned to a tenant who does not belong to the same flat.
- [ ] The system stores the tenant assigned to the task.

## Implementation notes

Task creation and flat membership validation have been implemented
and demonstrated using a temporary demo profile. Full authentication
and user authorization remain pending.

The domain model allows a tenant to reference one flat, but the
complete membership and invitation workflow still needs to enforce
consistent relationships when changing flats.

Task assignment was kept as a stretch goal and will remain in the
Product Backlog for Sprint 3.

The main task creation flow was verified through unit tests,
persistence tests, REST controller tests and manual end-to-end testing.
