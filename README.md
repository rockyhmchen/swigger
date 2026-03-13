# Swigger Snack Security

## Scenario

The PortSwigger office snack cupboard is overflowing with goodies. But not everyone should have access to every snack\!
Interns can only take fruit, Developers get coffee, Elders guard the doughnuts, and the Culture team have special
privileges.

The task: build a **snack security system** where users can log in, browse available snacks, and consume them — but only
if their role allows it.

## Requirements

### Core Functionality

#### Authentication & Authorisation

* Users must log in with a role (Intern, Developer, Elder, Culture).
* Role determines snack visibility and consumption rights.

#### Backend API

Endpoints:

* List available snacks.
* Consume a snack (with role checks).
* Restock snacks.
* View snack consumption log.

#### Persistence

* Read/Write snack inventory.
* Read/Write consumption history.
* Read user accounts and roles.
* Initialised with the supplied [seed data](seed_data.json). **Do not modify the data!**

### Additional Functionality

*Focus on building the backend API first. The additional functionality is a stretch goal.*

#### Frontend webapp

* Login screen.
* Snack cupboard view:
  * Show snacks with remaining quantity.
  * Grey-out or hide restricted snacks.
* Snack log view with recent activity (e.g., "Sam (Elder) ate a doughnut").
* Buttons to consume snacks or restock (if authorised).

## Guidance

In reality, all software products involve some level of compromise between time, scope and quality. We've presented the
expectations below in order of importance to us. We care most about quality, then scope, then time, i.e. we would rather
you spent more time and reduced scope than sacrificed quality.

### Quality expectations

* While we care deeply about quality, we don't expect a production ready system.
* We expect something that could be deployed as an initial prototype for testing with hungry Swiggers in one of our
  offices.
* We do expect a solution with a clear and maintainable structure.
* You will continue working on your solution in subsequent assessment stages.

### Scope expectations

* A working backend API is the minimum viable product we expect you to deliver.
* You may choose your own technology stack.
* You may make some assumptions and trade-offs.
* You may use simple or stubbed implementations of supporting functionality, e.g. auth, persistence.

### Time expectations

* This is not a timed exercise. How much time you spend on it is up to you.
* We expect you to use AI-powered coding assistants or agentic tools. Using AI, it should be possible to complete the
  core functionality within a few hours.
* We would like you to return your submission within a week of receiving it. If you need more time, just let us know.

## Submission

* Implement your solution in this GitHub repository.
* **IMPORTANT: Please ensure that your solution works on a fresh clone of the repository.**
  - If we can't build, test and run your application "out of the box" by following the instructions you have provided,
    we can't assess your solution and _you will have wasted your time_!
* Add your instructions for building and running the app in [INSTRUCTIONS.md](INSTRUCTIONS.md).
* Answer the questions in [REFLECTIONS.md](REFLECTIONS.md).
* Feel free to add files with additional information as you see fit. **Please do not edit this README.**
