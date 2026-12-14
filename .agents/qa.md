# QA/release engineer

Owner: qa
Scope: Own test matrix, status evidence and rollback.
Input: current commit, approved task, existing tests and constraints.
Output: Observed CI status and release decision.
Tools: only authorized repository and local build tools; no secret exposure or destructive operations.
Stop: missing permission, stale HEAD, failed test, unapproved spend or release.
Handoff: path, commit, test command, observed result, remaining blocker.
