# StrangeMath 🧠➕

StrangeMath is a fast-paced Android math game where you decide if a shown equation is **right or wrong** before the timer runs out. It is designed to be simple, addictive, and great for quick brain training. 🚀

## Features ✨
- True/false math gameplay with addition and subtraction.
- Speed timer bar that ends the round when time runs out.
- Dynamic difficulty that ramps up as you play.
- High-score tracking stored locally.
- Sound effects with a mute toggle.
- Random background colors and animations for a lively UI.
- Share your score and rate the app from the game over screen.
- Interstitial ads (AdMob) support.

## How to Play 🎮
1. Tap **Start** on the home screen.
2. Decide if the equation is correct.
3. Tap **Right** or **Wrong** before the timer bar finishes.
4. Your score grows with each correct answer.
5. Miss one or run out of time and the game ends.

## What This Game Can Do ✅

| Capability | Details | Notes |
| --- | --- | --- |
| Generate random equations | Builds addition/subtraction equations on the fly | Difficulty scales over time |
| True/false decision gameplay | Player chooses right/wrong | Fast, single-tap controls |
| Score tracking | Tracks session score and best score | Stored in SharedPreferences |
| Sound effects | Button, correct, and wrong sounds | Can be muted in settings |
| Animated UI | Smooth transitions and timer bar animation | Custom animation class |
| Share score | Share via Android share sheet | Uses Play Store link |
| Rate app | Opens Play Store rating page | Market intent |
| Ads | Shows interstitial ads on start screen | Requires internet |

## Project Overview 🧩
StrangeMath is built with Java and Android SDK. The app has three main screens:
- **StartScreen**: home screen, sound toggle, ads initialization.
- **GameScreen**: core gameplay with timer bar and score updates.
- **GameOverActivity**: final score, share, replay, and menu actions.

Core logic like difficulty scaling and random equation generation lives in `DataHandler`, while settings and high score are stored via `PrefClass`.

## Tech Stack 🛠️
- **Language**: Java
- **Build System**: Gradle
- **Min SDK**: 16
- **Target SDK**: 29
- **Libraries**: Glide, AdMob, Apache HTTP

## Permissions 🔒
- `INTERNET` (ads and network features)
- `ACCESS_NETWORK_STATE`
- `ACCESS_WIFI_STATE`

## Project Structure 📁
- `app/src/main/java/com/strangemath/` – Activities and game logic
- `app/src/main/res/layout/` – UI layouts
- `app/src/main/res/drawable*/` – UI assets
- `app/src/main/res/raw/` – Sound effects
- `app/src/main/assets/` – Custom font (`walkway.ttf`)

## Screenshots 📸
![Screenshot 1](market-logo/1.png)
![Screenshot 2](market-logo/2.png)
![Screenshot 3](market-logo/3.png)
![Screenshot 4](market-logo/4.png)

## Build & Run 🏁
1. Open the project in **Android Studio**.
2. Let Gradle sync finish.
3. Run the `app` module on an emulator or device.

---

Have fun and challenge your brain! 🧮💥
