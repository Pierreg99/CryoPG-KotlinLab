#!/usr/bin/env bash
# Retry exactly once only for a Maven Central HTTP 429 observed in the command output.
set -euo pipefail
if (( $# == 0 )); then exit 64; fi
log="$(mktemp)"
trap 'rm -f "$log"' EXIT
set +e
"$@" 2>&1 | tee "$log"
rc=${PIPESTATUS[0]}
set -e
if (( rc == 0 )); then exit 0; fi
if grep -E 'repo\.maven\.apache\.org.*(status code 429|HTTP[^0-9]*429)' "$log" >/dev/null; then
    echo "Maven Central HTTP 429; one retry after 45 seconds."
    sleep 45
    "$@"
else
    exit "$rc"
fi
