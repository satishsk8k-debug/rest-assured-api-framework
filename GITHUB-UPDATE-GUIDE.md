# Automation Portfolio — Showcase v2

This package contains two separate Maven projects:
1. `selenium-ui-framework` — UI automation for https://automationexercise.com
2. `rest-assured-api-framework` — API automation for the same practice platform's published API catalogue

## What changed from the starter projects
- Feature-based packages and separated test classes.
- Test IDs in test method names and descriptions.
- Reusable base classes, page objects / API client, config and constants.
- Meaningful OOP implementations (encapsulation, inheritance, abstraction, composition, polymorphism).
- TestNG lifecycle, DataProviders, groups, listeners and suite XML.
- `.gitignore` and expanded README in each repository.
- No company-owned WIOM code or credentials included.

## Before pushing
1. Extract this ZIP.
2. Open each project folder separately in IntelliJ.
3. Set JDK 17 and Maven.
4. Run `mvn clean test` from each folder.
5. Fix any environment-dependent failures and only then push.
6. Review `git status`; ensure `.idea/`, `target/`, logs and credentials are not tracked.

## Update your existing GitHub repositories
The instructions in `GITHUB-UPDATE-GUIDE.md` show how to merge these files into your existing repositories without deleting the remote history.

See the root ZIP guide for the exact Git commands.
