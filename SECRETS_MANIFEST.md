# Planted Secrets — Ground-Truth Manifest

This file documents **synthetic secrets deliberately planted** into this WebGoat
clone for the purpose of testing/benchmarking a secret-scanning tool. Use it to
measure your scanner's **recall** (what it found vs. what is actually here) and
**precision** (false positives outside this list).

> ⚠️ **All values are randomly generated, non-functional test data.** None of
> them authenticate to any real service. They were created with cryptographic
> randomness (or genuine `openssl`/`ssh-keygen` keypairs with no real-world use)
> so that entropy-based detectors fire — not copied from vendor documentation
> (doc examples are allowlisted by most scanners and would be ignored).

Planted on: 2026-06-09

---

## Summary

- **13 files** contain planted secrets (all newly added; WebGoat's own JWT
  lesson files are *not* part of this corpus).
- **~45 distinct secrets** across **25+ detector types**.

## Detector types covered

| # | Secret type | Example prefix / shape |
|---|-------------|------------------------|
| 1 | AWS Access Key ID | `AKIA` + 16 |
| 2 | AWS Secret Access Key | 40-char base64 |
| 3 | GitHub Personal Access Token (classic) | `ghp_` |
| 4 | GitHub Fine-grained PAT | `github_pat_` |
| 5 | GitHub OAuth App client secret | 40-char hex |
| 6 | GitHub OAuth App client id | `Iv1.` |
| 7 | Slack Bot Token | `xoxb-` |
| 8 | Stripe Live Secret Key | `sk_live_` |
| 9 | Stripe Live Publishable Key | `pk_live_` |
| 10 | Google API Key | `AIza` |
| 11 | SendGrid API Key | `SG.` |
| 12 | npm access token | `npm_` |
| 13 | Twilio Account SID | `AC` + 32 hex |
| 14 | Twilio API Key SID | `SK` + 32 hex |
| 15 | Twilio Auth Token | 32 hex |
| 16 | Mailgun API Key | `key-` + 32 hex |
| 17 | DigitalOcean PAT | `dop_v1_` |
| 18 | GitLab PAT | `glpat-` |
| 19 | Square access token | `sq0atp-` |
| 20 | Shopify access token | `shpat_` |
| 21 | Discord bot token | `xxx.yyy.zzz` |
| 22 | Heroku API key | UUID |
| 23 | Azure client secret + tenant id | — |
| 24 | Cloudflare API token | `v1.0-` |
| 25 | RSA private key (PKCS#1) | `BEGIN RSA PRIVATE KEY` |
| 26 | Private key (PKCS#8) | `BEGIN PRIVATE KEY` |
| 27 | EC private key | `BEGIN EC PRIVATE KEY` |
| 28 | OpenSSH private key | `BEGIN OPENSSH PRIVATE KEY` |
| 29 | GCP service-account JSON (inline private_key) | `"type":"service_account"` |
| 30 | JWT (HS256) | `eyJ...` |
| 31 | Database connection string w/ inline password | `postgres://`, `jdbc:` |
| 32 | Generic high-entropy API key / signing secret | — |
| 33 | HTTP Basic auth header (base64) | `Basic ` |

---

## File-by-file inventory

### 1. `.env`
AWS access key id + secret, GitHub classic PAT, GitHub fine-grained PAT,
Slack bot token, Stripe secret + publishable keys, Google API key, SendGrid
key, Twilio SID/API key/auth token, Mailgun key, DigitalOcean token, GitLab
PAT, Shopify token, Discord bot token, Postgres connection URL with inline
password, `DB_PASSWORD`, internal generic API key.

### 2. `.npmrc`
npm `_authToken` (`npm_…`), GitHub Packages `_authToken` (`ghp_…`).

### 3. `docker-compose.override.yml`
AWS access key id + secret, Stripe secret key, Heroku API key (UUID),
Azure client secret + tenant id, Mailgun key, Postgres password.

### 4. `src/main/resources/application-secrets.properties`
Datasource password, GitHub OAuth client id (`Iv1.`) + client secret (hex),
Stripe key, SendGrid key, Twilio SID + auth token, AWS key id + secret,
JWT signing secret, encryption master key.

### 5. `src/main/java/org/owasp/webgoat/secrets/HardcodedCredentials.java`
Hardcoded AWS key id + secret, GitHub token, Slack token, Stripe key,
Google API key, npm token, Square token, JDBC URL with inline password,
service JWT (HS256), JWT signing secret, Basic auth header.

### 6. `config/credentials/aws_credentials`
Two AWS key id + secret pairs (`[default]`, `[deploy-bot]`), AWS CLI ini format.

### 7. `config/credentials/gcp-service-account.json`
GCP service-account JSON with inline PKCS#8 `private_key`, `private_key_id`,
client email/id.

### 8. `config/credentials/id_rsa`
RSA private key, PKCS#1 (`BEGIN RSA PRIVATE KEY`). Real 2048-bit openssl key.

### 9. `config/credentials/app_signing_key.pem`
Private key, PKCS#8 (`BEGIN PRIVATE KEY`). Real openssl key.

### 10. `config/credentials/tls_server.key`
EC private key (`BEGIN EC PRIVATE KEY`), prime256v1. Real openssl key.

### 11. `config/credentials/deploy_ed25519`
OpenSSH ed25519 private key (`BEGIN OPENSSH PRIVATE KEY`). Real ssh-keygen key.

### 12. `config/credentials/k8s-secrets.yaml`
Kubernetes Secret: base64 `data` (AWS secret, postgres pw, redis pw) +
plaintext `stringData` (Stripe key, SendGrid key, GitHub token).

### 13. `config/credentials/terraform.tfvars`
AWS key id + secret, DB master password, DigitalOcean token, GitLab token,
Shopify token, Discord bot token, Cloudflare API token.
