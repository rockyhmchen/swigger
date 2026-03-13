# Swigger Snack Security — Template Repository

## Purpose

This is an assessment template repository maintained by PortSwigger. Assessors create candidate repos from this template
using GitHub's "Use this template" feature. Candidates then implement a snack security system based on the requirements
in README.md.

## Repository Structure

- `README.md` — Assessment brief and requirements (do not modify)
- `INSTRUCTIONS.md` — Candidates add build/run instructions here
- `REFLECTIONS.md` — Candidates answer reflection questions here
- `seed_data.json` — Initial data for the application (do not modify)

## Constraints

- **Do not modify `seed_data.json`** — candidates must use it as-is for initialisation
- **Do not modify `README.md`** — it contains the assessment brief
- **Do not add language/framework-specific entries to `.gitignore`** — candidates configure their own

## Seed Data Overview

`seed_data.json` contains:

- **snackTypes**: Fruit, Coffee, Doughnut, Other
- **snacks**: 7 items with id, name, type, quantity, minQuantity, maxQuantity
- **roles**: Intern (Fruit only), Developer (Coffee + Fruit), Elder (all types, can restock), Culture (Fruit + Coffee +
  Other, can restock)
- **users**: 5 users with plaintext passwords (this is seed data, not production)
- **consumptionLog**: 4 sample log entries

## Making Template Changes

1. Create a branch and open a PR against `main`
2. Use the PR template — describe impact on candidates
3. Ensure no internal management artifacts leak into candidate repos
4. The template-cleanup workflow (`.github/workflows/template-cleanup.yml`) auto-removes management files when a repo is
   created from this template

## Files Auto-Removed from Candidate Repos

The template-cleanup workflow removes these files so candidates get a clean starting point:

- `CLAUDE.md` (this file)
- `.github/CODEOWNERS`
- `.github/PULL_REQUEST_TEMPLATE.md`
- `.github/ISSUE_TEMPLATE/`
- `.github/workflows/template-cleanup.yml`
