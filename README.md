# ZWA

ZWA is an independent Android WhatsApp companion client with a native WhatsApp-inspired interface, local-first storage, and configurable privacy and appearance settings.

## Project status

This branch is the ZWA rebrand and release-engineering baseline of the existing Wupp-derived Android client. It is not a claim that the requested contact activity analytics are complete or validated. Presence analytics must be implemented only for contacts who explicitly consent and only from presence signals legitimately exposed to the linked account.

## Planned ZWA modules

- Native linked-device messaging client.
- WhatsApp-inspired chats, groups, updates, channels and calls interface.
- Privacy and appearance controls, app lock and per-chat settings.
- Local encrypted contact-activity history.
- Consent-gated online/offline event timeline, daily summaries and alerts where the connected protocol legitimately exposes presence.
- No hidden presence bypass, no location or contact telemetry upload, and no server-side tracking.

## Build

See [CI](.github/workflows/ci.yml) and [Release](.github/workflows/release.yml). Release signing uses the configured GitHub Actions signing secrets when provided. A release artifact must be verified on a physical device before it is described as a final working release.

## Compatibility and account safety

ZWA is an unofficial third-party companion client and is not affiliated with or endorsed by WhatsApp or Meta. Linking an unofficial client may carry account restrictions and compatibility risks. Keep the official WhatsApp app installed and use at your own discretion.

## Licensing

This repository retains the upstream MIT license and required notices. See [LICENSE](LICENSE). ZWA branding does not imply affiliation with WhatsApp or Meta.
