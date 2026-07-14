# PayNetStell Mobile — Wave Issue Board

Stack: Kotlin Multiplatform, Compose Multiplatform (`composeApp`: commonMain/androidMain/iosMain), `iosApp`.

| ID | Title | Area | Difficulty | Points |
|----|-------|------|-----------|--------|
| MB-01 | Set up shared design tokens (colors/typography) in `commonMain` | UI Foundation | Good First Issue | 5 |
| MB-02 | Build onboarding/login screen in Compose Multiplatform | Feature | Intermediate | 10 |
| MB-03 | Implement QR-code payment link scanner (androidMain camera integration) | Feature | Advanced | 15 |
| MB-04 | Wire `commonMain` networking layer (Ktor client) to backend `/auth` endpoints | Integration | Intermediate | 10 |
| MB-05 | Add biometric auth support on iOS (`iosMain`) | Feature | Advanced | 15 |
| MB-06 | Add unit tests for shared `commonMain` view models | Testing | Intermediate | 8 |
| MB-07 | Set up GitHub Actions CI to build Android debug APK on PRs | DevOps | Good First Issue | 6 |
| MB-08 | Add dark mode support across Compose theme | UI | Good First Issue | 5 |
| MB-09 | Implement push notification handling for payment confirmations | Feature | Advanced | 15 |
| MB-10 | Add offline/local caching for recent transactions list | Feature | Intermediate | 10 |

## Issue template

```
### Wave Task ID
MB-xx

### Summary
<one paragraph>

### Acceptance criteria
- [ ] Builds successfully via `./gradlew build`
- [ ] Shared logic lives in `commonMain` where possible (avoid platform duplication)
- [ ] Screenshots/recording for Android AND iOS (if UI-facing) attached to PR
- [ ] Unit tests added for new view models/use cases

### Points
<copied from table above>
```

See root [WAVE_PROGRAM.md](../../WAVE_PROGRAM.md) for the reward cycle.
