# Call Guard

A lightweight Android app that silently blocks spam and promotional calls before your phone even rings.

## What it does

- Incoming calls from saved contacts ring normally
- Unknown numbers are automatically rejected before the phone rings
- Numbers starting with known spam prefixes (140, 1800, 1860, 1900) are blocked instantly
- The caller hears a busy tone — no notification, no disturbance

Built for Android 10+ using the native `CallScreeningService` API.
