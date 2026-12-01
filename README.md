# PostFlow

A demo Android app written in Kotlin. It shows a simple feed of posts stored on the device. No account required.

This project is used in the **Publish on Google Play** tutorial series on [Atelc](https://atelc.dinocaro.fr/).

## Privacy

PostFlow collects no personal data and contains no ads or analytics. Full policy: https://atel-c.github.io/PostFlow/

## Build

Requirements: Android Studio, JDK 17 or newer.

```bash
./gradlew assembleDebug        # debug APK
./gradlew bundleRelease        # signed .aab, if keystore.properties is configured
```

To sign release builds locally, create a `keystore.properties` file at the project root. It is ignored by git and must never be committed.

## Support

If this project helps you, you can support the channel at https://buymeacoffee.com/atel.c
