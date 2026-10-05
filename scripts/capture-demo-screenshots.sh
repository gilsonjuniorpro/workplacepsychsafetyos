#!/usr/bin/env bash
set -euo pipefail
# Capture helper for Workplace Psych Safety OS demo screens.
# Requires an attached device/emulator (API 34+) and adb.
OUT_DIR="docs/screenshots"
mkdir -p "$OUT_DIR"
echo "Install debug build, then capture screens manually or extend this script with uiautomator flows."
echo "Expected outputs:"
echo "  01-profile-selection.png"
echo "  02-employee-home.png"
echo "  03-pulse-checkin.png"
echo "  04-manager-dashboard.png"
echo "  05-hr-inbox.png"
echo "  06-legal-queue.png"
echo "  07-about.png"
