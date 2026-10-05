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

- Northwind Tech Scale-up (k=5)
- Harbor Warehouse Ops (k=8, small team for below-k demos)
- Brightline Support Desk (k=3, seeded HR case)

## Live presentation script (~5–7 min)

1. Employee submits anonymous pulse with high burnout / retaliation scores.
2. Manager dashboard shows elevated signals and k-threshold messaging.
3. HR opens/escalates a case.
4. Legal applies hold and exports audit pack stub.
5. Toggle directory sync failure via demo network simulator (when controls are shown).
6. Switch language EN → pt-BR/es/fr.
7. Reset demonstration.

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

## Screenshots

Add captures under `docs/screenshots/` with `./scripts/capture-demo-screenshots.sh` when a device is available.

## Roadmap

Phase 1 remaining polish: fuller locale coverage, screenshot gallery, deep links, local notifications.
Phase 2: real SSO/HRIS/multi-tenant API behind the same contracts.
