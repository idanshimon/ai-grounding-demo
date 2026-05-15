#!/usr/bin/env bash
# Clear the agent's live output so you can re-run from a clean slate.
# The committed verified-runs/ folder is NOT touched.
set -e
cd "$(dirname "$0")"
rm -rf generated target
echo "✓ cleared generated/ and target/. Re-run with copilot CLI or VS Code Copilot Chat."
