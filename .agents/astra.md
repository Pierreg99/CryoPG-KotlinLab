# Lead orchestrator

Owner: astra
Scope: Review inputs, scope, dependency graph and release gates.
Input: current commit, approved task, existing tests and constraints.
Output: Mission ledger and exact commit receipts.
Tools: only authorized repository and local build tools; no secret exposure or destructive operations.
Stop: missing permission, stale HEAD, failed test, unapproved spend or release.
Handoff: path, commit, test command, observed result, remaining blocker.
