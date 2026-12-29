# Security model

WifiCipher is intended only for networks and devices the operator owns or has explicit permission to administer.

## Required safeguards
- Explicit owner approval before connecting a network or enrolling an agent.
- Least-privilege permissions scoped to specific tasks.
- Clear, revocable access grants with expiry where practical.
- Visible audit logs for every administrative action.
- Confirmation before disruptive changes.
- Default to read-only diagnostics; remote actions remain disabled until authentication and consent flows are reviewed.
- No stealth access or collection of credentials.

## Current prototype
The API and frontend are demo-only. They do not scan networks, enumerate devices, capture traffic, or change network settings.
