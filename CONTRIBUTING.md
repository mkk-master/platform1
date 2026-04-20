# Contributing Guide

This repository uses a lightweight GitHub Flow with branch protection and PR reviews.

## 1) Branch Strategy

- `main`: always deployable and stable.
- `dev`: integration branch for daily collaboration.
- Feature branches:
  - `feat/<module>-<short-desc>`
  - `fix/<module>-<short-desc>`
  - `docs/<short-desc>`
  - `refactor/<module>-<short-desc>`

Examples:

- `feat/auth-login-jwt`
- `fix/course-list-pagination`
- `docs/api-auth-endpoints`

## 2) Commit Convention

Use conventional commit format:

`<type>(<scope>): <subject>`

Types:

- `feat`: new feature
- `fix`: bug fix
- `docs`: documentation
- `refactor`: refactor without behavior change
- `test`: tests
- `chore`: tooling/build/maintenance

Examples:

- `feat(auth): add login and logout endpoints`
- `fix(frontend): handle token expiration redirect`
- `docs(project): add collaboration rules`

## 3) Pull Request Rules

Before opening PR:

1. Rebase or merge latest `dev`.
2. Ensure local run is successful:
   - Backend: `mvn spring-boot:run` (or tests where available)
   - Frontend: `npm install && npm run dev`
3. Self-check code style, naming, and API contract impact.

PR requirements:

- Keep PR focused (single topic).
- Add clear description and test steps.
- Link issue/task if available.
- At least 1 reviewer approval before merge.

## 4) Code Review Checklist

Reviewer should verify:

- Business logic correctness.
- No obvious security risks (auth, input validation, secrets).
- API/contract compatibility.
- Error handling and edge cases.
- Readability and maintainability.

## 5) Merge Policy

- Merge target: usually `dev`.
- Merge method: `Squash and merge`.
- `main` only receives reviewed release PRs from `dev`.

## 6) Environment & Secrets

- Never commit `.env` or credentials.
- Keep environment-specific configs outside repository or in secure secret manager.

## 7) Recommended Workflow

1. Create issue (bug/feature).
2. Create branch from `dev`.
3. Implement and self-test.
4. Open PR to `dev` with template.
5. Review + fix comments.
6. Squash merge.
