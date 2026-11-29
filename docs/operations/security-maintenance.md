# Security maintenance candidate — 29 November 2026

This dependency-only candidate preserves Java17, Spring Boot3.5, API/security behavior and applied migrations. It requires successful full CI, image/dependency audits and independent review before promotion. Package presence in an advisory range does not establish exploitation of an unused feature.

## Selected corrections

- Tomcat10.1.55 to10.1.62: released 10.1 patch for request/response mix-up, HTTP/2/upgrade resource issues and other upstream fixes. See https://tomcat.apache.org/security-10.html . CVE-2026-133325 concerns Tomcat cluster TLS-PSK1.3 in10.1.62; VulnFlow does not configure clustering, Tribes or that connector. No downgrade of TLS is introduced.
- Jackson BOM and Agent Jackson2.21.9: includes fixes for CVE-2026-18401,68494,89407,89425. Netty4.1.141.Final includes HTTP/2 fixes CVE-2026-56819/59900. Commons Lang3.18.0 fixes CVE-2025-48924. Agent Logback1.5.38 includes CVE-2026-1225,9828,10532 fixes. Assess affected code paths separately; no exploit test is part of maintenance.
- Vite8.2.4 and Vitest4.1.12 plus compatible locked transitives resolve the npm advisory response checked29November. These are build/development tools; the deployed web service serves static files from Nginx. See https://github.com/vitejs/vite/security/advisories/GHSA-rq7h-c2jc-7f22 and https://github.com/vitest-dev/vitest/security/advisories/GHSA-qxg6-89mg-rqv8 .
- Fresh immutable Java17, Node22, Trivy0.76.2, stable Nginx1.30.6 and PostgreSQL16.16 bases. Nginx fixes are feature-dependent; current web configuration does not enable HTTP/3, TLS termination, SSI, MP4 or DAV. See https://nginx.org/en/security_advisories.html .
- Roles Anywhere signing helper1.8.6 includes upstream security fixes. Its official LinuxAmzn2023 binary is SHA2563553fdc515e5682541a9ebdd37031ec7f461169aa13ccbb6fbd5b7259644113d, checked against bytes from the fixed official HTTPS release endpoint. No AWS profile, certificate, role or permission change is made. See https://github.com/aws/rolesanywhere-credential-helper/releases/tag/v1.8.6 .

## Separate promotion components

API/shared Jackson and Netty updates change the Lambda shaded artifact as well as the API. Require exact final-main JAR checksum, old-code rollback and fresh permitted AWS identity before Lambda promotion. Agent/web updates do not independently require changing Lambda. PostgreSQL is a separate data-service window: do not run the full-stack deployment script as an implicit database upgrade. Automatic deployment must stay effectively disabled throughout preparation and coordinated promotion.

## PostgreSQL16.4 to16.16 prerequisites

Use the pinned16.16 image in Compose and all existing PostgreSQL integration tests. Same-major compatibility does not establish existing-index integrity or backward image safety. Read https://www.postgresql.org/docs/16/release-16-16.html and cumulative16.15/16.10 notes. Before touching production, collect read-only schema metadata for extensions/C-language modules, index access methods/operator classes/types, invalid indexes and collation versions.

Review unconstrained bpchar btree indexes (CHAR(n), including existingCHAR36 session columns, is excluded from that specific issue), GIN indexes, gist_trgm_ops, btree_gist/ltree extensions, TOAST/index-corruption symptoms and relevant prior REINDEX CONCURRENTLY history. Rebuild affected C extensions when required by16.16 composite-type checks. Never disable composite_type_mismatch protections to force an upgrade. Source migrations alone cannot establish absence of runtime extensions/custom indexes. Decide any required REINDEX from observed metadata and reviewed notes; do not issue blanket data corrections.

Require a fresh private same-VPS backup and bounded isolated restore check, preserve volumes/configuration/previous images and retain recovery material at least30days. PostgreSQL may accept writes after startup, so application-image rollback does not imply safe physical database downgrade. Stop on uncertainty; no production restore, schema downgrade or prune is included. Report existing startup schedules: restarting the Agent starts its configured scanning cycle immediately.

## Validation gates

Full wrapper verify, actual PostgreSQL integration suites, frontend unit/build/browser tests and immutable image builds remain required. CI additionally runs npm audit and Trivy0.76.2 vulnerability-only scans of built images and Lambda, failing on fixable HIGH/CRITICAL findings and retaining JSON evidence plus scanner version for14days. Unfixed and lower-severity findings are not proven absent by that gate. Scanner/database timestamp and applicability review must accompany delivery; no historical Sonar disposition is reused for new findings.

No production mutation is authorized merely by a passing package audit. Root coordinates the actual component window and fresh backup/rollback/health checks.
