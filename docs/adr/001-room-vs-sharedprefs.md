# ADR 001 — Use Room for local "My List" storage

- **Date:** 2026-05-27
- **Status:** Accepted
- **Sprint:** 9

## Context

Sprint 9 needs local persistence for favorites. The data must survive app
restart AND device reboot. Operations: insert, delete, exists-check, and a
reactive "stream of all favorites" so the My List screen updates without a
manual refresh.

## Options considered

### A. SharedPreferences + JSON via Moshi

Store the entire favorites list as a single JSON string under one key.

- **Pros:** zero new dependencies; trivial to implement.
- **Cons:** re-parses the entire blob on every read; no reactive queries;
  no per-row updates (always rewrite the whole blob); doesn't scale past a
  few hundred entries.

### B. Direct AndroidX SQLite (no Room)

Drop down to `SQLiteOpenHelper` / `SupportSQLiteDatabase` directly.

- **Pros:** zero code-gen tooling, so no AGP 9 / KSP risk; full SQL control.
- **Cons:** verbose; manual cursor management; no compile-time SQL check;
  no LiveData / Flow returns out of the box.

### C. Room (chosen)

Annotated entities + DAO interface; KSP generates the implementation.

- **Pros:** industry standard for Android local DB; compile-time SQL
  verification; native `LiveData<T>` / `suspend fun` return types; reactive
  queries (insert/delete updates UI automatically); test-friendly.
- **Cons:** KSP toolchain risk on AGP 9 (mitigated by an opt-in flag, see
  Consequences below); ~200 KB extra apk size.

## Decision

**Room with KSP.**

The reactive `LiveData<List<FavoriteMovie>>` query is the single biggest
factor — it means the My List screen "just works" the moment we
insert/delete in Detail, with no manual notify-of-change plumbing.

## Consequences

- New build config: KSP plugin in `libs.versions.toml`, root
  `build.gradle.kts`, and `app/build.gradle.kts`. Three Room artifacts:
  `room-runtime`, `room-ktx`, `room-compiler` (the last via `ksp(...)`).
- New `mylist/data/` package with `FavoriteMovie` entity, `FavoriteDao`,
  `AppDatabase` singleton.
- New build flag in `gradle.properties`:
  `android.disallowKotlinSourceSets=false` (AGP 9 + KSP 2.1.x escape hatch
  — AGP itself recommends this in the error message it produces otherwise).
  Remove once KSP migrates to the `android.sourceSets` DSL.
- If KSP ever breaks on a future Kotlin / AGP combination: fallback path is
  Option A (SharedPreferences + Moshi JSON) — the schema is tiny enough
  that the swap is a 1-day job.
