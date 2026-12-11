# शिवराय: स्वराज्य योद्धा

A standalone, offline-friendly 2D mobile action game prototype inspired by the forts and Swarajya campaign of Chhatrapati Shivaji Maharaj.

## Play
- Open the Android app in landscape mode.
- Use ◀ / ▶ to move, ⬆ to jump and ⚔ to attack.
- Complete the Shivneri, Torna and Pratapgad stages.
- Collect gold and avoid enemy contact.

## Build APK
The dedicated GitHub Actions workflow is at `.github/workflows/build-shivray-apk.yml`.
A push to the `shivray-game` branch builds a debug APK and uploads it as the artifact `shivray-swarajya-yoddha-apk`.

The APK size target of 50–60 MB is not forced by adding filler data. The current prototype is intentionally lightweight; size will be reported by the build and can grow naturally when original art, music and voice assets are added.
