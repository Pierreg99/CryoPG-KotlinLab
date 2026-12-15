# Wave 04 — reproducible engineering
[Roadmap](README.md) · [Deutsch](wave-04-de.md) · [Evidence](../docs/wave-04-evidence.md)

- Run `./gradlew -PlockDependencies=true jvmChecks`. Explain why a child coroutine failure cancels its sibling, then add a transform with a different result type.
- Run `./gradlew -PlockDependencies=true resolveJvmLocks` and repeat with `--offline` after online resolution. Review any lockfile diff; never regenerate to hide a failure.
- Run `docker compose up --build` and check /health and /square/7. Stop the container afterward.
- Native iOS simulator task succeeded at baseline; Android debug APK exists. Installation, rotation and Studio graphical smoke tests require actual authorized devices or display sessions.
- To pass the phase, record exact SHA, command, status and output. A prior success does not verify a later commit.
