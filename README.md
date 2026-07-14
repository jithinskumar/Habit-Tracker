# Habit Tracker

An offline Android habit tracker. Add as many habits as you like; each one has a
name, a weekly target (e.g. 3 times a week) and a duration (e.g. 6 months). The
app tracks your check-ins and shows week-by-week and overall progress.

Everything is stored locally on the phone in a Room database. No account, no
internet permission, no data leaves the device.

---

## Getting an APK without installing anything

1. Go to <https://github.com> and sign in (create a free account if needed).
2. Click **+** (top right) -> **New repository**. Name it `habit-tracker`,
   keep it Private if you like, and click **Create repository**.
3. On the empty repo page click **uploading an existing file**.
4. Unzip the project folder, then drag the *contents* of the `HabitTracker`
   folder into the browser window (the `app` folder, `.github` folder,
   `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties`, `README.md`).
   Make sure `.github` is included — that folder is what does the building.
5. Click **Commit changes**.
6. Open the **Actions** tab. A run called **Build APK** starts on its own.
   Wait ~3-5 minutes for the green tick.
7. Click the finished run, scroll to **Artifacts**, and download
   `habit-tracker-apk`. Unzip it to get `app-debug.apk`.
8. Copy the APK to your phone, tap it, and allow "install from unknown sources"
   when Android asks. Done.

If the build fails, open the failed step in the Actions log and send me the red
error text — I will fix it.

## Or build it locally

Open the project folder in Android Studio (Hedgehog or newer), let it sync, then
**Build -> Build Bundle(s) / APK(s) -> Build APK(s)**. The APK lands in
`app/build/outputs/apk/debug/`.

## How the app works

- **Home** — one card per habit. The seven circles are the current week
  (Monday to Sunday); tap any day up to today to mark it done, tap again to
  undo. The pill on the right shows this week's count against your target, and
  the bar shows progress through the whole journey.
- **New habit** — name, times per week (1-7), duration (1 / 3 / 6 / 12 months),
  and a colour.
- **Habit detail** — tap a card. Shows week streak, total sessions, days left,
  overall percentage, and a dot chart of the last 8 weeks. Delete lives here.

A "week streak" counts consecutive weeks where you hit your weekly target. The
current, still-running week never breaks the streak — it only adds to it once
you hit the target.

## Project layout

```
app/src/main/java/com/habittracker/app/
  MainActivity.kt          app entry point + navigation
  data/
    Entities.kt            Habit and HabitCheck tables
    HabitDao.kt            database queries
    HabitDatabase.kt       Room database
    HabitRepository.kt     add / delete / toggle a check-in
  ui/
    HabitStats.kt          all progress maths (streaks, %, weeks)
    HabitViewModel.kt      state for the screens
    screens/               Home, AddHabit, HabitDetail
    theme/                 colours and typography
```

## Ideas for next time

Daily reminder notifications, editing an existing habit, a monthly calendar
heatmap, notes on a check-in, and CSV export are all easy additions from here.
