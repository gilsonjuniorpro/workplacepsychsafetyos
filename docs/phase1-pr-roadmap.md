# Phase 1 PR roadmap

Ordered, dependency-aware pull requests for the Workplace Psych Safety OS demo.
Each implementation PR should stay under ~10 files (prefer ~5) and ship a verifiable behavior.
Follow each implementation PR with a stacked tests PR when new coverage is required.
Documentation and screenshot PRs stay separate when they would inflate an implementation diff.

All PR titles, bodies, commit messages, and docs in this repository are written in English.
App UI strings ship in `en` (default), `pt-BR`, `es`, and `fr`.

## Foundation

| ID | Branch | Goal | Acceptance |
|----|--------|------|------------|
| F1 | `feat/foundation-app-shell` | Material 3 theme, Hilt `Application`, typed Navigation host, placeholder home | App launches into nav host; Hilt graph builds; placeholder uses string resources |
| F1t | `test/foundation-app-shell` | Smoke coverage for shell wiring | Unit/androidTest smoke green |
| F2 | `feat/demo-profile-session` | Employee / Manager / HR / Legal profile selection + DataStore last role | Choosing a role opens its hub; relaunch restores last profile |
| F2t | `test/demo-profile-session` | Session repository + ViewModel tests | Deterministic DataStore/fake coverage |
| F3 | `feat/seeded-tenants-teams` | Seeded tenants/teams + session binding | Switch tenant/team; org snapshot fields visible |
| F3t | `test/seeded-tenants-teams` | Tenant isolation fixtures | Cross-tenant reads fail in mock |

## Employee pulse

| ID | Branch | Goal | Acceptance |
|----|--------|------|------------|
| E1 | `feat/employee-home-pulse-due` | Employee home with pulse-due card | Due/empty states from mock campaign |
| E1t | `test/employee-home-pulse-due` | Home ViewModel states | Loading/empty/ready covered |
| E2 | `feat/pulse-anonymous-submit` | Anonymous pulse form + mock API submit | Idempotent submit; Likert topics saved |
| E2t | `test/pulse-anonymous-submit` | Submit rules + error mapping | Duplicate window rejected |
| E3 | `feat/employee-pulse-history` | Personal pulse history | Only own submissions; no peer leak |
| E3t | `test/employee-pulse-history` | History repository tests | Filters by employee + tenant |

## Anonymity & risk

| ID | Branch | Goal | Acceptance |
|----|--------|------|------------|
| A1 | `feat/aggregation-k-threshold` | Aggregation engine + below/above k empty/ready | Manager never sees metrics when `responses < k` |
| A1t | `test/aggregation-k-threshold` | k=3/5/8 fixtures | Below-k → domain error |
| R1 | `feat/risk-signal-rules` | Deterministic risk rules from pulse scores | Signals created with severity enum |
| R1t | `test/risk-signal-rules` | Rule matrix coverage | Burnout / retaliation / harassment paths |

## Manager

| ID | Branch | Goal | Acceptance |
|----|--------|------|------------|
| M1 | `feat/manager-dashboard-aggregates` | Team dashboard aggregates only | No anonymous identities or free text |
| M1t | `test/manager-dashboard-aggregates` | RBAC + suppression | Anonymous respondent list refused |
| M2 | `feat/campaign-create-remind-close` | Campaign create / remind / close | Closed campaign rejects submits |
| M2t | `test/campaign-create-remind-close` | Campaign lifecycle tests | Remind shows counts only |
| M3 | `feat/manager-escalate-to-hr` | Escalate team signal → HR case draft | Reason required; audit trail entry |
| M3t | `test/manager-escalate-to-hr` | Escalation transition tests | Invalid role rejected |

## HR & employee concern

| ID | Branch | Goal | Acceptance |
|----|--------|------|------------|
| H1 | `feat/hr-case-inbox-detail` | Case inbox + detail + status transitions | Valid transitions only |
| H1t | `test/hr-case-inbox-detail` | Transition matrix | Invalid → error |
| C1 | `feat/employee-raise-concern` | Raise a concern + status timeline | Mode selection; submitter-safe timeline |
| C1t | `test/employee-raise-concern` | Concern intake tests | Investigator notes hidden |
| H2 | `feat/hr-action-plans-updates` | Action plans + employee-safe status updates | Employee sees safe status only |
| H2t | `test/hr-action-plans-updates` | Action plan + status mapping | Internal notes not exposed |

## Legal, education, platform

| ID | Branch | Goal | Acceptance |
|----|--------|------|------------|
| L1 | `feat/legal-hold-audit-pack` | Legal queue + legal hold + audit pack stub | Hold blocks retention purge |
| L1t | `test/legal-hold-audit-pack` | Hold vs purge | Purge attempt → legal hold active |
| P1 | `feat/education-playbooks-en` | Education modules + manager playbooks (EN) | Role-targeted modules load |
| P1t | `test/education-playbooks-en` | Content pack fixtures | Progress updates |
| D1 | `feat/directory-sync-sso-stub` | Directory sync chip + SSO stub + failure simulator | synced/pending/conflict/failed + 401/409 |
| D1t | `test/directory-sync-sso-stub` | Simulator states | Error → UI mapping |
| T1 | `feat/retention-simulator` | Retention purge with clock + hold gate | Closed cases purge after N days unless held |
| T1t | `test/retention-simulator` | Clock-injected tests | Hold blocks purge |
| X1 | `feat/demo-reset-about-controls` | Reset + About + presentation script + k/retention controls | Reset restores seeds; disclaimer in About |
| X1t | `test/demo-reset-about-controls` | Reset interactor coverage | Network/k/retention controls restored |

## Localization, a11y, docs

| ID | Branch | Goal | Acceptance |
|----|--------|------|------------|
| I1 | `feat/i18n-pt-br` | `values-pt-rBR` string pack | Missing keys check for pt-BR |
| I2 | `feat/i18n-es` | `values-es` string pack | Missing keys check for es |
| I3 | `feat/i18n-fr` | `values-fr` string pack | Missing keys check for fr |
| I4 | `feat/locale-picker` | In-app locale override | EN ↔ pt-BR/es/fr without leaving case |
| I4t | `test/locale-picker` | Locale preference tests | Override persists |
| A11y | `feat/accessibility-empty-states` | Content descriptions + empty/loading/error/retry | TalkBack-friendly empty states |
| S1 | `docs/screenshot-script` | Capture script + README screenshot slots | Script documents device steps |
| S2 | `docs/readme-screenshots` | README screenshots for all Phase 1 screens | Every shipped screen imaged |
| DL | `feat/deep-links` | `wpso://` case/campaign/signal deep links | Cold start navigates to target |
| N1 | `feat/local-notifications` | Local notifications for pulse due / case status | Notification center + deep link |

## Stacking policy

1. Implementation PR opens first (draft when remote available).
2. Tests PR uses the implementation branch as base until merge; then retargets to `main`.
3. Docs/screenshots PRs stay independent when possible.
4. Prefer verifying a demoable behavior over model-only diffs, unless a models-only PR keeps the file count under the soft limit.

## Phase 1 done when

- Four roles share one per-tenant mock source of truth.
- Full loop: anonymous pulse → aggregate/risk → manager escalate → HR case → Legal hold → audit pack stub.
- Explicit below-k vs above-k demonstration.
- Demo reset works.
- UI locales: `en`, `pt-BR`, `es`, `fr`.
- English README with architecture, run/test steps, presentation script, and screenshots.
- Disclaimer visible in About.
