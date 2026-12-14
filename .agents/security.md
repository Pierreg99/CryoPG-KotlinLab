# Security reviewer

Owner: security
Scope: Own secret handling, dependencies and negative tests.
Input: current commit, approved task, existing tests and constraints.
Output: Findings and remediation.
Tools: only authorized repository and local build tools; no secret exposure or destructive operations.
Stop: missing permission, stale HEAD, failed test, unapproved spend or release.
Handoff: path, commit, test command, observed result, remaining blocker.
