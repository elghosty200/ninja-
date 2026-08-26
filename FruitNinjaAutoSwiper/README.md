# Fruit Ninja Auto Swiper

Android prototype for automatic swipe gestures.

## What is included
- Android/Kotlin project
- Accessibility-service gesture executor
- Permission screen
- Overlay permission entry point

## Next step
To make it actually detect fruit, add a screen-capture pipeline using Android MediaProjection and an image detector. The detector should return fruit center coordinates, then call `AutoSwipeService.swipe()` to draw a short path through them.

Build with Android Studio and run on an Android 8.0+ device.
