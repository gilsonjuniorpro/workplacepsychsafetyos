# Workplace Psych Safety OS

**Workplace Psych Safety OS** is a Jetpack Compose Android demo for workplace psychological safety: anonymous pulse check-ins, early risk signals, and coordinated **Employee → Manager → HR → Legal** response flows. One install switches between those four experiences with an offline mock backend.

Application ID: `com.workplacepsychsafetyos`

> **Phase 1 (today):** offline multi-role loop for live presentation.
> **Phase 2 (later):** swap mock repositories for real multi-tenant APIs, SSO, push, and HRIS integrations without rewriting the UI loop.

## Disclaimer

Educational demo only. Not a medical, legal, or compliance product. Not for real workplace investigations or clinical use.

## Roles

| Role | Available now |
|------|----------------|
| **Employee** | Pulse due card, anonymous check-in, personal history, raise a concern |
| **Manager** | Team aggregates with k-threshold empty/ready states, risk signals |
| **HR** | Case inbox, case detail, escalate to Legal |
| **Legal** | Escalated queue, legal hold toggle, audit pack exporter stub |

## Seeded tenants

- Northwind Tech Scale-up (k=5, seeded HR case on Platform team)
- Harbor Warehouse Ops (k=8, small team for below-k demos)
- Brightline Support Desk (k=3, additional seeded HR case)

## Screenshots

Captured on a Pixel 9 Pro XL emulator (`docs/screenshots/`). All images render at the same width in columns.

| Profile & About | Employee home | Pulse check-in |
| --- | --- | --- |
| <img src="docs/screenshots/01-profile-selection.png" width="280" alt="Profile selection"/> | <img src="docs/screenshots/03-employee-home.png" width="280" alt="Employee home"/> | <img src="docs/screenshots/04-pulse-checkin.png" width="280" alt="Anonymous pulse check-in"/> |

| Raise concern | Pulse history | About |
| --- | --- | --- |
| <img src="docs/screenshots/05-raise-concern.png" width="280" alt="Raise a concern"/> | <img src="docs/screenshots/06-pulse-history.png" width="280" alt="Personal pulse history"/> | <img src="docs/screenshots/02-about-demo.png" width="280" alt="About this demo"/> |

| Manager | HR inbox | HR case detail |
| --- | --- | --- |
| <img src="docs/screenshots/07-manager-dashboard.png" width="280" alt="Manager dashboard"/> | <img src="docs/screenshots/08-hr-inbox.png" width="280" alt="HR case inbox"/> | <img src="docs/screenshots/09-hr-case-detail.png" width="280" alt="HR case detail"/> |

| Legal queue |  |  |
| --- | --- | --- |
| <img src="docs/screenshots/10-legal-queue.png" width="280" alt="Legal queue"/> |  |  |

Refresh captures (device/emulator required):

```bash
./scripts/capture-demo-screenshots.sh
```

| File | Screen |
|------|--------|
| `docs/screenshots/01-profile-selection.png` | Demo profile selection |
| `docs/screenshots/02-about-demo.png` | About / presentation script |
| `docs/screenshots/03-employee-home.png` | Employee · pulse due |
| `docs/screenshots/04-pulse-checkin.png` | Employee · anonymous check-in |
| `docs/screenshots/05-raise-concern.png` | Employee · raise a concern |
| `docs/screenshots/06-pulse-history.png` | Employee · personal history |
| `docs/screenshots/07-manager-dashboard.png` | Manager · aggregates & signals |
| `docs/screenshots/08-hr-inbox.png` | HR · case inbox |
| `docs/screenshots/09-hr-case-detail.png` | HR · case detail |
| `docs/screenshots/10-legal-queue.png` | Legal · escalated queue |

## Live presentation script (~5–7 min)

1. Open **About / presentation script**, then choose **Employee**.
2. Submit an anonymous pulse with high burnout / retaliation scores.
3. Switch to **Manager** — aggregates stay hidden under k until enough responses; risk signals appear when elevated.
4. Switch to **HR** — open the seeded Platform case, mark in progress, escalate to Legal.
5. Switch to **Legal** — apply legal hold and export the audit pack stub.
6. Switch language EN → pt-BR/es/fr (system locale).
7. Reset demonstration from profile selection.

## Architecture

```text
app/
  feature/     # employee, manager, hr, legal, profile, about
  core/
    demo/ pulse/ anonymity/ risk/ cases/ concern/ playbook/
    directory/ retention/ tenant/ navigation/ di/ ui/
```

## Tech stack

Kotlin, Jetpack Compose, Material 3, Hilt, Navigation Compose, DataStore, Coroutines/Flow, JUnit, Truth, Compose UI tests.

## Getting started

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
./gradlew lintDebug
```

Instrumented tests (device/emulator required):

```bash
./gradlew connectedDebugAndroidTest
```

## Localization

Default English (`values/`). Additional packs: `values-pt-rBR`, `values-es`, `values-fr`.

## Roadmap

Phase 1 remaining polish: fuller locale coverage, deep-link intent filters, local notifications.
Phase 2: real SSO/HRIS/multi-tenant API behind the same contracts.
