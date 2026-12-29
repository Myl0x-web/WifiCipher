# WifiCipher

A privacy-first workspace for monitoring and improving networks you own or are explicitly authorized to manage.

## Status

Early prototype. The initial app is a dashboard shell and a harmless health-check API. It does not scan networks, capture packets, change firewall settings, or control devices.

## Planned modules

- Network overview and owner-enrolled device inventory
- Security alerts and incident history
- Non-invasive diagnostics
- Local password tools
- Explicit, revocable access grants
- Owner-approved support workflows with least privilege and audit logs

## Structure

- `frontend/` — React + TypeScript + Vite
- `backend/` — FastAPI
- `docs/SECURITY_MODEL.md` — consent and safety requirements

See the security model before implementing network-facing features.