# Accessibility Service Checker

A simple Kotlin utility to check whether a specific Android Accessibility Service is enabled in the device's Accessibility Settings.

## Features

- Checks whether Accessibility is globally enabled.
- Checks whether a specific Accessibility Service is enabled.
- Returns `true` or `false`.
- Uses Android's `Settings.Secure` APIs.

## Usage

Pass a `Context` and the Accessibility Service class:

```kotlin
val enabled = isAccessibilityServiceEnabled(
    context,
    PowerAccessibilityService::class.java
)
```

## How It Works

1. Checks the global Accessibility setting.
2. Reads the list of enabled Accessibility Services.
3. Splits the service list using the `:` separator.
4. Checks whether the specified service exists in the list.
5. Returns `true` if the service is found, otherwise `false`.

