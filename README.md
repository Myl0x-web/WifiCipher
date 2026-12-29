# WifiCipher

A privacy-first security workspace for networks you own or are explicitly authorised to manage.

## Current preview

The React + TypeScript dashboard includes:
- Overview with illustrative security metrics and sample priority alerts
- Searchable threat catalogue with 12 threat patterns and response playbooks
- Non-invasive diagnostics and a copyable read-only command library
- Privacy preferences for local-only display, log redaction, VPN status reminders and cosmetic region/device labels
- Local password generator using the browser cryptographic random number generator

**Important:** the dashboard currently uses sample data. It does not discover devices, capture traffic, change public IP addresses, spoof device identity, execute shell commands, change firewall settings or control remote devices.

## Run frontend

```bash
cd frontend
npm install
npm run dev
```

## Run backend

```bash
cd backend
python -m venv .venv
pip install -r requirements.txt
uvicorn app.main:app --reload
```

See [docs/SECURITY_MODEL.md](docs/SECURITY_MODEL.md) before implementing network-facing features. Any future sensor must be explicitly enrolled by the network owner, use least-privilege credentials, and maintain a visible audit log.
